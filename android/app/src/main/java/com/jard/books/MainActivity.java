package com.jard.books;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.ViewGroup;
import android.webkit.*;
import androidx.core.content.FileProvider;
import androidx.webkit.WebViewAssetLoader;
import java.io.File;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.util.Iterator;
import android.content.Context;
import android.net.*;

public class MainActivity extends Activity {
  WebView web;
  ValueCallback<Uri[]> pending;
  ValueCallback<Uri[]> camPending;
  Uri camUri;
  Uri[] collectUris(int res, Intent data) {
    java.util.LinkedHashSet<Uri> set = new java.util.LinkedHashSet<>();
    try {
      Uri[] std = WebChromeClient.FileChooserParams.parseResult(res, data);
      if (std != null) for (Uri u : std) if (u != null) set.add(u);
    } catch (Exception e) {}
    if (data != null) {
      try { if (data.getData() != null) set.add(data.getData()); } catch (Exception e) {}
      try { android.content.ClipData cd = data.getClipData(); if (cd != null) for (int k = 0; k < cd.getItemCount(); k++) { Uri u = cd.getItemAt(k).getUri(); if (u != null) set.add(u); } } catch (Exception e) {}
      try {
        Bundle ex = data.getExtras();
        if (ex != null) for (String key : ex.keySet()) {
          Object v = ex.get(key);
          if (v instanceof Uri) set.add((Uri) v);
          else if (v instanceof java.util.List) { for (Object o : (java.util.List) v) if (o instanceof Uri) set.add((Uri) o); }
          else if (v instanceof Object[]) { for (Object o : (Object[]) v) if (o instanceof Uri) set.add((Uri) o); }
        }
      } catch (Exception e) {}
    }
    return set.isEmpty() ? null : set.toArray(new Uri[0]);
  }
  String extFor(Uri u) {
    String m = null;
    try { m = getContentResolver().getType(u); } catch (Exception e) {}
    if (m == null) return ".jpg";
    if (m.equals("image/png")) return ".png";
    if (m.equals("image/webp")) return ".webp";
    if (m.equals("image/heic") || m.equals("image/heif")) return ".heic";
    if (m.equals("image/gif")) return ".gif";
    return ".jpg";
  }
  File copyToCache(Uri u) {
    try {
      File dir = new File(getCacheDir(), "gal"); dir.mkdirs();
      File f = new File(dir, "g" + System.currentTimeMillis() + "_" + Math.abs(u.hashCode()) + extFor(u));
      InputStream in = getContentResolver().openInputStream(u);
      if (in == null) return null;
      java.io.FileOutputStream o = new java.io.FileOutputStream(f);
      byte[] buf = new byte[16384]; int n; while ((n = in.read(buf)) > 0) o.write(buf, 0, n);
      o.close(); in.close();
      if (f.length() <= 0) { f.delete(); return null; }
      return f;
    } catch (Exception e) { jsLog("cam:copy-err " + e.getClass().getSimpleName()); return null; }
  }
  void deliverPicked(final ValueCallback<Uri[]> cb, final Uri[] picked) {
    jsLog("files:" + picked.length);
    new Thread(() -> {
      java.util.ArrayList<Uri> ok = new java.util.ArrayList<>();
      for (Uri u : picked) { try { File f = copyToCache(u); if (f != null) ok.add(FileProvider.getUriForFile(MainActivity.this, "com.jard.books.fp", f)); } catch (Exception e) {} }
      final Uri[] out = ok.isEmpty() ? null : ok.toArray(new Uri[0]);
      runOnUiThread(() -> { try { cb.onReceiveValue(out); } catch (Exception e) {} if (out == null) jsLog("cam:copy-failed " + picked.length + " picked, none readable"); });
    }).start();
  }
  String describe(Intent d) {
    if (d == null) return "(data=null)";
    StringBuilder sb = new StringBuilder("(data=" + d.getDataString() + ", clip=" + (d.getClipData() == null ? 0 : d.getClipData().getItemCount()));
    try { Bundle ex = d.getExtras(); if (ex != null) sb.append(", extras=").append(ex.keySet()); } catch (Exception e) {}
    return sb.append(")").toString();
  }
  File camFile;
  void jsLog(String m) { final String js = "window.__fcLog&&window.__fcLog(" + JSONObject.quote(m) + ")"; runOnUiThread(() -> web.evaluateJavascript(js, null)); }
  void openCam(ValueCallback<Uri[]> cb) {
    try {
      if (checkSelfPermission(android.Manifest.permission.CAMERA) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
        camPending = cb;
        requestPermissions(new String[]{android.Manifest.permission.CAMERA}, 90);
        android.widget.Toast.makeText(MainActivity.this, "اسمح بالكاميرا — هتفتح لوحدها بعد الإذن", android.widget.Toast.LENGTH_LONG).show();
        return;
      }
      File dir = new File(getCacheDir(), "cam"); dir.mkdirs();
      File f = new File(dir, "p" + System.currentTimeMillis() + ".jpg");
      camFile = f; getSharedPreferences("p", 0).edit().putString("cam", f.getAbsolutePath()).putString("kind", "cam").apply();
      camUri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".fp", f);
      Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
      i.putExtra(MediaStore.EXTRA_OUTPUT, camUri);
      i.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
      startActivityForResult(i, REQ); jsLog("open:camera");
    } catch (Exception e) { if (pending == cb) pending = null; cb.onReceiveValue(null); jsLog("cam:cannot-open " + e.getClass().getSimpleName() + " " + e.getMessage()); }
  }

  void openGal(ValueCallback<Uri[]> cb, WebChromeClient.FileChooserParams p) {
    try {
      camUri = null;
      getSharedPreferences("p", 0).edit().putString("kind", "gal").apply();
      Intent gi = new Intent(Intent.ACTION_OPEN_DOCUMENT);
      gi.addCategory(Intent.CATEGORY_OPENABLE); gi.setType("image/*");
      gi.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, p.getMode() == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE);
      gi.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
      try { startActivityForResult(gi, REQ); jsLog("open:gallery:document"); }
      catch (Exception e1) { startActivityForResult(p.createIntent(), REQ); jsLog("open:gallery:default"); }
    } catch (Exception e) { if (pending == cb) pending = null; cb.onReceiveValue(null); jsLog("gal:cannot-open " + e.getClass().getSimpleName() + " " + e.getMessage()); }
  }

  void deliverLate(final File f, final int tries) {
    web.postDelayed(() -> web.evaluateJavascript("typeof window.__nativePick", v -> {
      if (v != null && v.contains("function")) {
        try { java.io.FileInputStream in = new java.io.FileInputStream(f); ByteArrayOutputStream bo = new ByteArrayOutputStream(); byte[] buf = new byte[16384]; int n; while ((n = in.read(buf)) > 0) bo.write(buf, 0, n); in.close(); web.evaluateJavascript("window.__nativePick('" + Base64.encodeToString(bo.toByteArray(), Base64.NO_WRAP) + "')", null); getSharedPreferences("p", 0).edit().remove("cam").remove("kind").apply(); } catch (Exception e) { jsLog("cam:read-failed " + e.getMessage()); }
      } else if (tries > 0) deliverLate(f, tries - 1);
      else jsLog("cam:page-not-ready");
    }), 800);
  }
  static final int REQ = 77;

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    web = new WebView(this);
    setContentView(web, new ViewGroup.LayoutParams(-1, -1));
    if (Build.VERSION.SDK_INT >= 35) {
      web.setOnApplyWindowInsetsListener((v, ins) -> {
        android.graphics.Insets bars = ins.getInsets(android.view.WindowInsets.Type.systemBars() | android.view.WindowInsets.Type.displayCutout() | android.view.WindowInsets.Type.ime());
        v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
        return android.view.WindowInsets.CONSUMED;
      });
    }
    if (Build.VERSION.SDK_INT >= 33) {
      getOnBackInvokedDispatcher().registerOnBackInvokedCallback(android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT, () -> handleBack());
    }
    WebSettings s = web.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setAllowFileAccess(true);
    s.setAllowContentAccess(true);
    s.setAllowFileAccessFromFileURLs(false);
    s.setAllowUniversalAccessFromFileURLs(false);
    s.setMediaPlaybackRequiresUserGesture(false);
    final WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
      .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this)).build();
    web.setWebViewClient(new WebViewClient() {
      @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) { return loader.shouldInterceptRequest(r.getUrl()); }
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        Uri u = r.getUrl();
        if ("appassets.androidplatform.net".equals(u.getHost())) return false;
        String sc = u.getScheme() == null ? "" : u.getScheme().toLowerCase();
        if (sc.equals("http") || sc.equals("https") || sc.equals("mailto") || sc.equals("tel")) {
          try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception e) {}
        }
        return true;
      }
      @Override public boolean onRenderProcessGone(WebView v, RenderProcessGoneDetail d) {
        runOnUiThread(() -> {
          try { android.widget.Toast.makeText(MainActivity.this, "تمت إعادة تشغيل الشاشة. بياناتك محفوظة.", android.widget.Toast.LENGTH_LONG).show(); } catch (Exception e) {}
          try { ViewGroup pr = (ViewGroup) v.getParent(); if (pr != null) pr.removeView(v); v.destroy(); } catch (Exception e) {}
          recreate();
        });
        return true;
      }
    });
    web.setWebChromeClient(new WebChromeClient() {
      @Override public void onPermissionRequest(final android.webkit.PermissionRequest req) {
        runOnUiThread(() -> {
          try {
            boolean cam = false;
            for (String r : req.getResources()) if (android.webkit.PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(r)) cam = true;
            if (!cam) { req.deny(); return; }
            if (checkSelfPermission(android.Manifest.permission.CAMERA) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
              req.grant(new String[]{android.webkit.PermissionRequest.RESOURCE_VIDEO_CAPTURE});
            } else {
              if (camReq != null) { try { camReq.deny(); } catch (Exception e) {} }
              camReq = req;
              requestPermissions(new String[]{android.Manifest.permission.CAMERA}, 89);
            }
          } catch (Exception e) { try { req.deny(); } catch (Exception x) {} }
        });
      }
      @Override public boolean onJsConfirm(WebView v, String url, String msg, final JsResult r) {
        try { new android.app.AlertDialog.Builder(MainActivity.this).setMessage(msg)
          .setPositiveButton("موافق", (d, w) -> r.confirm()).setNegativeButton("إلغاء", (d, w) -> r.cancel())
          .setOnCancelListener(d -> r.cancel()).show(); } catch (Exception e) { r.cancel(); }
        return true;
      }
      @Override public boolean onJsAlert(WebView v, String url, String msg, final JsResult r) {
        try { new android.app.AlertDialog.Builder(MainActivity.this).setMessage(msg)
          .setPositiveButton("موافق", (d, w) -> r.confirm()).setOnCancelListener(d -> r.confirm()).show(); } catch (Exception e) { r.confirm(); }
        return true;
      }
      @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
        if (pending != null) { pending.onReceiveValue(null); }
        pending = cb;
        boolean imagesOnly = true;
        String[] at = p.getAcceptTypes();
        if (at == null || at.length == 0) imagesOnly = false;
        else for (String t : at) if (t == null || !t.startsWith("image/")) imagesOnly = false;
        try {
          if (imagesOnly) {
            final FileChooserParams fp = p; final ValueCallback<Uri[]> fcb = cb;
            new android.app.AlertDialog.Builder(MainActivity.this).setTitle("إضافة صورة")
              .setItems(new String[]{"كاميرا", "معرض الصور"}, (d, w) -> { if (w == 0) openCam(fcb); else openGal(fcb, fp); })
              .setOnCancelListener(d -> { if (pending == fcb) { pending = null; fcb.onReceiveValue(null); jsLog("chooser:cancel"); } })
              .show();
            jsLog("chooser:shown");
          } else {
            camUri = null;
            getSharedPreferences("p", 0).edit().putString("kind", "gal").apply();
            startActivityForResult(p.createIntent(), REQ); jsLog("open:file");
          }
        } catch (Exception e) { pending = null; cb.onReceiveValue(null); jsLog("cam:cannot-open " + e.getClass().getSimpleName() + " " + e.getMessage()); }
        return true;
      }
    });
    web.addJavascriptInterface(new Object() {
      @JavascriptInterface public String sigState() {
        try {
          android.content.pm.PackageInfo pi = getPackageManager().getPackageInfo(getPackageName(), android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES);
          android.content.pm.Signature[] sg = pi.signingInfo.getApkContentsSigners();
          java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
          for (android.content.pm.Signature x : sg) {
            byte[] d = md.digest(x.toByteArray()); StringBuilder sb = new StringBuilder();
            for (byte b : d) sb.append(String.format("%02x", b));
            if (sb.toString().equals("b3386352ed9a91d59a27a7c403ab7ffe606e79f0adad9a16445570c40068fa64")) return "ok";
          }
          return "other";
        } catch (Throwable e) { return "err"; }
      }
      @JavascriptInterface public String libNo() { return getPackageName().endsWith("2") ? "2" : "1"; }
      @JavascriptInterface public String save(String name, String mime, String b64) {
        try {
          byte[] data = Base64.decode(b64, Base64.DEFAULT);
          ContentValues cv = new ContentValues();
          cv.put(MediaStore.Downloads.DISPLAY_NAME, name);
          cv.put(MediaStore.Downloads.MIME_TYPE, mime);
          cv.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
          Uri u = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
          if (u == null) return "err:insert";
          OutputStream o = getContentResolver().openOutputStream(u);
          o.write(data); o.close();
          final String n = name;
          runOnUiThread(() -> android.widget.Toast.makeText(MainActivity.this, "تم الحفظ في مجلد التنزيلات: " + n, android.widget.Toast.LENGTH_LONG).show());
          return "ok";
        } catch (Exception e) { return "err:" + e.getMessage(); }
      }
      @JavascriptInterface public String netInfo() {
        JSONObject o = new JSONObject();
        try {
          ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
          Network n = cm.getActiveNetwork();
          NetworkCapabilities nc = n == null ? null : cm.getNetworkCapabilities(n);
          LinkProperties lp = n == null ? null : cm.getLinkProperties(n);
          String type = "لا توجد شبكة";
          if (nc != null) type = nc.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ? "Wi-Fi" : nc.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ? "بيانات الهاتف" : nc.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) ? "Ethernet" : "أخرى";
          o.put("type", type);
          o.put("validated", nc != null && nc.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED));
          o.put("vpn", nc != null && nc.hasTransport(NetworkCapabilities.TRANSPORT_VPN));
          o.put("metered", cm.isActiveNetworkMetered());
          int rb = cm.getRestrictBackgroundStatus();
          o.put("dataSaver", rb == ConnectivityManager.RESTRICT_BACKGROUND_STATUS_ENABLED ? "enabled" : rb == ConnectivityManager.RESTRICT_BACKGROUND_STATUS_WHITELISTED ? "allowed-for-app" : "off");
          boolean v6 = false; StringBuilder dns = new StringBuilder();
          if (lp != null) {
            o.put("privateDns", lp.isPrivateDnsActive());
            for (java.net.InetAddress d : lp.getDnsServers()) { if (dns.length() > 0) dns.append(", "); dns.append(d.getHostAddress()); }
            for (LinkAddress la : lp.getLinkAddresses()) { java.net.InetAddress a = la.getAddress(); if (a instanceof java.net.Inet6Address && !a.isLinkLocalAddress()) v6 = true; }
            o.put("proxy", lp.getHttpProxy() == null ? "" : lp.getHttpProxy().toString());
          }
          o.put("ipv6", v6); o.put("dns", dns.toString());
        } catch (Exception e) { try { o.put("type", "غير معروف: " + e.getMessage()); o.put("dataSaver", "؟"); o.put("dns", ""); } catch (Exception x) {} }
        return o.toString();
      }
      @JavascriptInterface public void httpStart(final int id, final String url, final String method, final String headers, final String body) {
        new Thread(() -> {
          JSONObject out = new JSONObject();
          try {
            URL u = new URL(url);
            String h = u.getHost();
            if (!u.getProtocol().equals("https") || !(h.equals("generativelanguage.googleapis.com") || h.equals("openlibrary.org") || h.equals("www.googleapis.com") || h.equals("www.google.com") || h.equals("api.groq.com") || h.equals("openrouter.ai") || h.equals("www.cloudflare.com")))
              throw new Exception("host not allowed");
            HttpURLConnection c = (HttpURLConnection) u.openConnection();
            c.setConnectTimeout(20000); c.setReadTimeout(80000);
            c.setRequestMethod(method);
            JSONObject hj = new JSONObject(headers);
            Iterator<String> it = hj.keys();
            while (it.hasNext()) { String k = it.next(); c.setRequestProperty(k, hj.getString(k)); }
            if (body != null && body.length() > 0 && !method.equals("GET")) {
              c.setDoOutput(true);
              OutputStream o = c.getOutputStream(); o.write(body.getBytes("UTF-8")); o.close();
            }
            int code = c.getResponseCode();
            InputStream in = code >= 400 ? c.getErrorStream() : c.getInputStream();
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            if (in != null) { byte[] buf = new byte[8192]; int n; while ((n = in.read(buf)) > 0) bo.write(buf, 0, n); in.close(); }
            out.put("status", code); out.put("body", bo.toString("UTF-8"));
          } catch (Exception e) {
            try { out.put("status", 0); out.put("err", e.getClass().getSimpleName() + ": " + String.valueOf(e.getMessage())); } catch (Exception x) {}
          }
          final String js = "window.__natDone(" + id + "," + out.toString().replace("\u2028", "\\u2028").replace("\u2029", "\\u2029") + ")";
          runOnUiThread(() -> web.evaluateJavascript(js, null));
        }).start();
      }
      @JavascriptInterface public void printDoc(final String name) {
        runOnUiThread(() -> {
          try {
            android.print.PrintManager pm = (android.print.PrintManager) getSystemService(Context.PRINT_SERVICE);
            pm.print(name, web.createPrintDocumentAdapter(name), new android.print.PrintAttributes.Builder().setMediaSize(android.print.PrintAttributes.MediaSize.ISO_A4).build());
          } catch (Exception e) { jsLog("print:" + e.getMessage()); }
        });
      }
    }, "AndroidApp");
    web.addJavascriptInterface(new SpeechBridge(), "AndroidSpeech");
    if (b == null || web.restoreState(b) == null) web.loadUrl("https://appassets.androidplatform.net/assets/index.html");
  }

  @Override protected void onActivityResult(int req, int res, Intent data) {
    if (req != REQ) { super.onActivityResult(req, res, data); return; }
    if (pending == null) {
      android.content.SharedPreferences sp = getSharedPreferences("p", 0);
      String path = sp.getString("cam", "");
      String kind = sp.getString("kind", "");
      sp.edit().remove("cam").remove("kind").apply();
      File f = path.isEmpty() ? null : new File(path);
      if (res == RESULT_OK && "cam".equals(kind) && f != null && f.length() > 0) { jsLog("late:camera"); deliverLate(f, 12); }
      else if (res == RESULT_OK) {
        final Uri[] picked = collectUris(res, data);
        if (picked != null && picked.length > 0) { jsLog("late:gallery");
          new Thread(() -> { for (Uri u : picked) { try { File g = copyToCache(u); if (g != null) deliverLate(g, 12); } catch (Exception e) {} } }).start();
        } else jsLog("cam:the phone restarted the app while choosing, so the photo was lost. Please choose it again");
      }
      else jsLog("cancel:late res=" + res);
      return;
    }
    final ValueCallback<Uri[]> cb = pending; pending = null;
    getSharedPreferences("p", 0).edit().remove("cam").remove("kind").apply();
    if (res == RESULT_OK && camUri != null) {
      camUri = null;
      if (camFile != null && camFile.length() > 0) { jsLog("files:1"); cb.onReceiveValue(new Uri[]{FileProvider.getUriForFile(MainActivity.this, "com.jard.books.fp", camFile)}); }
      else { jsLog("cam:empty-file (the camera app returned OK but wrote no photo)"); cb.onReceiveValue(null); }
      return;
    }
    camUri = null;
    if (res != RESULT_OK) { jsLog("cancel res=" + res); cb.onReceiveValue(null); return; }
    final Uri[] picked = collectUris(res, data);
    if (picked == null || picked.length == 0) { jsLog("cam:gallery-returned-no-uri " + describe(data)); cb.onReceiveValue(null); return; }
    deliverPicked(cb, picked);
  }

  @Override public void onBackPressed() { handleBack(); }
  void handleBack() {
    web.evaluateJavascript("(window.__back&&window.__back())?'1':'0'", v -> { if (!"\"1\"".equals(v)) finish(); });
  }

  @Override protected void onSaveInstanceState(Bundle o) { super.onSaveInstanceState(o); web.saveState(o); }
  @Override protected void onPause() { super.onPause(); web.onPause(); CookieManager.getInstance().flush(); }
  @Override protected void onResume() { super.onResume(); web.onResume(); }

  // ================= المكتبي الذكي: الصوت (تعرف + نطق) =================
  android.speech.SpeechRecognizer sr = null;
  android.speech.tts.TextToSpeech tts = null;
  volatile boolean ttsReady = false, ttsAr = false, srBusy = false, wantListen = false;
  String srLang = "ar-EG", pendingSpeak = null, pendingSpeakId = null;
  long lastRms = 0;

  JSONObject jev(String t) { JSONObject o = new JSONObject(); try { o.put("t", t); } catch (Exception e) {} return o; }
  void emit(String ch, JSONObject o) {
    final String js = "window." + ch + "&&window." + ch + "(" + o.toString().replace("\u2028", "\\u2028").replace("\u2029", "\\u2029") + ")";
    runOnUiThread(() -> { try { web.evaluateJavascript(js, null); } catch (Exception e) {} });
  }
  void srEmit(JSONObject o) { emit("__sr", o); }
  void ttsEmit(JSONObject o) { emit("__tts", o); }
  String srErrMsg(int c) {
    switch (c) {
      case 1: return "انقطعت الشبكة أثناء الاستماع";
      case 2: return "مشكلة في الشبكة";
      case 3: return "مشكلة في الميكروفون";
      case 4: return "خطأ من خدمة الصوت";
      case 5: return "خطأ من خدمة التعرف على الصوت";
      case 6: return "مفيش صوت مسموع";
      case 7: return "مالقيتش كلام مفهوم";
      case 8: return "استغرق وقتاً طويلاً";
      case 9: return "إذن الميكروفون مرفوض";
      case 12: return "خدمة التعرف لا تدعم العربية على هذا الجهاز";
      default: return "خطأ " + c;
    }
  }
  boolean hasAudio() {
    try { return checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) == android.content.pm.PackageManager.PERMISSION_GRANTED; } catch (Exception e) { return false; }
  }
  String firstText(Bundle b) {
    try {
      java.util.ArrayList<String> l = b.getStringArrayList(android.speech.SpeechRecognizer.RESULTS_RECOGNITION);
      if (l != null && !l.isEmpty()) {
        StringBuilder sb = new StringBuilder();
        int n = Math.min(3, l.size());
        for (int i = 0; i < n; i++) { if (i > 0) sb.append("|"); sb.append(l.get(i)); }
        return sb.toString();
      }
    } catch (Exception e) {}
    return "";
  }
  void ensureSR() {
    if (sr != null) return;
    sr = android.speech.SpeechRecognizer.createSpeechRecognizer(this);
    sr.setRecognitionListener(new android.speech.RecognitionListener() {
      public void onReadyForSpeech(Bundle p) { srEmit(jev("ready")); }
      public void onBeginningOfSpeech() { srEmit(jev("speech")); }
      public void onRmsChanged(float r) {
        long now = System.currentTimeMillis();
        if (now - lastRms < 130) return;
        lastRms = now;
        JSONObject o = jev("level");
        try { o.put("v", Math.round(r * 10) / 10.0); } catch (Exception e) {}
        srEmit(o);
      }
      public void onBufferReceived(byte[] b) {}
      public void onEndOfSpeech() { srEmit(jev("end")); }
      public void onError(int code) {
        srBusy = false;
        JSONObject o = jev("error");
        try { o.put("code", code); o.put("msg", srErrMsg(code)); } catch (Exception e) {}
        srEmit(o);
      }
      public void onResults(Bundle b) {
        srBusy = false;
        JSONObject o = jev("final");
        try { o.put("text", firstText(b)); } catch (Exception e) {}
        srEmit(o);
      }
      public void onPartialResults(Bundle b) {
        JSONObject o = jev("partial");
        try { o.put("text", firstText(b)); } catch (Exception e) {}
        srEmit(o);
      }
      public void onEvent(int t, Bundle b) {}
    });
  }
  void ensureTTS() {
    if (tts != null) return;
    tts = new android.speech.tts.TextToSpeech(this, new android.speech.tts.TextToSpeech.OnInitListener() {
      public void onInit(int st) {
        if (st != android.speech.tts.TextToSpeech.SUCCESS) {
          ttsReady = false;
          JSONObject o = jev("info");
          try { o.put("ready", false); o.put("ar", false); } catch (Exception e) {}
          ttsEmit(o);
          return;
        }
        int r = tts.setLanguage(new java.util.Locale("ar", "EG"));
        if (r == android.speech.tts.TextToSpeech.LANG_MISSING_DATA || r == android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED)
          r = tts.setLanguage(new java.util.Locale("ar"));
        ttsAr = !(r == android.speech.tts.TextToSpeech.LANG_MISSING_DATA || r == android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED);
        try { tts.setSpeechRate(0.98f); } catch (Exception e) {}
        try {
          tts.setOnUtteranceProgressListener(new android.speech.tts.UtteranceProgressListener() {
            public void onStart(String id) { JSONObject o = jev("start"); try { o.put("id", id); } catch (Exception e) {} ttsEmit(o); }
            public void onDone(String id) { JSONObject o = jev("done"); try { o.put("id", id); } catch (Exception e) {} ttsEmit(o); }
            public void onError(String id) { JSONObject o = jev("error"); try { o.put("id", id); } catch (Exception e) {} ttsEmit(o); }
            public void onError(String id, int code) { JSONObject o = jev("error"); try { o.put("id", id); o.put("code", code); } catch (Exception e) {} ttsEmit(o); }
          });
        } catch (Exception e) {}
        ttsReady = true;
        JSONObject o = jev("info");
        try { o.put("ready", true); o.put("ar", ttsAr); } catch (Exception e) {}
        ttsEmit(o);
        if (pendingSpeak != null) {
          final String tx = pendingSpeak, id = pendingSpeakId == null ? "k" : pendingSpeakId;
          pendingSpeak = null; pendingSpeakId = null;
          runOnUiThread(() -> { try { tts.speak(tx, android.speech.tts.TextToSpeech.QUEUE_FLUSH, null, id); } catch (Exception e) {} });
        }
      }
    });
  }
  class SpeechBridge {
    @JavascriptInterface public String info() {
      JSONObject o = new JSONObject();
      try {
        o.put("sr", android.speech.SpeechRecognizer.isRecognitionAvailable(MainActivity.this));
        o.put("tts", ttsReady);
        o.put("ar", ttsAr);
        o.put("mic", hasAudio());
      } catch (Exception e) {}
      return o.toString();
    }
    @JavascriptInterface public void ttsInit() { runOnUiThread(() -> ensureTTS()); }
    @JavascriptInterface public void ttsSpeak(final String text, final String id) {
      final String tx = text == null ? "" : text;
      final String uid = (id == null || id.isEmpty()) ? "k" : id;
      runOnUiThread(() -> {
        ensureTTS();
        try {
          if (!ttsReady) { pendingSpeak = tx; pendingSpeakId = uid; return; }
          tts.speak(tx, android.speech.tts.TextToSpeech.QUEUE_FLUSH, null, uid);
        } catch (Exception e) {
          JSONObject o = jev("error"); try { o.put("id", uid); o.put("why", String.valueOf(e.getMessage())); } catch (Exception x) {}
          ttsEmit(o);
        }
      });
    }
    @JavascriptInterface public void ttsStop() { runOnUiThread(() -> { try { if (tts != null) tts.stop(); } catch (Exception e) {} }); }
    @JavascriptInterface public void srStart(final String lang) {
      srLang = (lang == null || lang.isEmpty()) ? "ar-EG" : lang;
      runOnUiThread(() -> {
        if (!android.speech.SpeechRecognizer.isRecognitionAvailable(MainActivity.this)) {
          JSONObject o = jev("error");
          try { o.put("code", -2); o.put("msg", "خدمة التعرف على الصوت غير متاحة على هذا الجهاز"); } catch (Exception e) {}
          srEmit(o); return;
        }
        if (!hasAudio()) {
          wantListen = true;
          srEmit(jev("perm"));
          try { requestPermissions(new String[]{android.Manifest.permission.RECORD_AUDIO}, 88); } catch (Exception e) {}
          return;
        }
        try {
          ensureSR();
          if (srBusy) { try { sr.cancel(); } catch (Exception e) {} }
          android.content.Intent i = new android.content.Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE, srLang);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, srLang);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_PARTIAL_RESULTS, true);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_MAX_RESULTS, 3);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_CALLING_PACKAGE, getPackageName());
          i.putExtra(android.speech.RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L);
          i.putExtra(android.speech.RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 1200L);
          srBusy = true;
          sr.startListening(i);
          srEmit(jev("start"));
        } catch (Exception e) {
          srBusy = false;
          JSONObject o = jev("error");
          try { o.put("code", -1); o.put("msg", "تعذر تشغيل الميكروفون: " + e.getMessage()); } catch (Exception x) {}
          srEmit(o);
        }
      });
    }
    @JavascriptInterface public void srStop() { runOnUiThread(() -> { try { if (sr != null && srBusy) sr.stopListening(); } catch (Exception e) {} }); }
    @JavascriptInterface public void srCancel() { runOnUiThread(() -> { try { if (sr != null) sr.cancel(); srBusy = false; } catch (Exception e) {} }); }
    @JavascriptInterface public void keepOn(final boolean on) {
      runOnUiThread(() -> {
        try { if (on) getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); else getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); } catch (Exception e) {}
        try { web.setKeepScreenOn(on); } catch (Exception e) {}
      });
    }
    @JavascriptInterface public void immersive(final boolean on) {
      runOnUiThread(() -> {
        try {
          if (on) web.setSystemUiVisibility(android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | android.view.View.SYSTEM_UI_FLAG_FULLSCREEN | android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
          else web.setSystemUiVisibility(android.view.View.SYSTEM_UI_FLAG_VISIBLE);
        } catch (Exception e) {}
      });
    }
    @JavascriptInterface public void ttsSettings() {
      runOnUiThread(() -> {
        try { startActivity(new android.content.Intent("com.android.settings.TTS_SETTINGS")); }
        catch (Exception e) { try { startActivity(new android.content.Intent(android.speech.tts.TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)); } catch (Exception x) {} }
      });
    }
  }
  @Override public void onRequestPermissionsResult(int req, String[] perms, int[] grants) {
    super.onRequestPermissionsResult(req, perms, grants);
    if (req == 90) {
      boolean okc = grants.length > 0 && grants[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
      final ValueCallback<Uri[]> cb = camPending; camPending = null;
      if (cb != null) {
        if (okc) { openCam(cb); }
        else {
          if (pending == cb) pending = null;
          cb.onReceiveValue(null);
          jsLog("cam:permission-denied");
          android.widget.Toast.makeText(MainActivity.this, "إذن الكاميرا مرفوض — اسمح به من إعدادات التطبيق", android.widget.Toast.LENGTH_LONG).show();
        }
      }
      return;
    }
    if (req == 89) {
      boolean okc = grants.length > 0 && grants[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
      if (camReq != null) { try { if (okc) camReq.grant(new String[]{android.webkit.PermissionRequest.RESOURCE_VIDEO_CAPTURE}); else camReq.deny(); } catch (Exception e) {} camReq = null; }
      return;
    }
    if (req != 88) return;
    boolean ok = grants.length > 0 && grants[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
    if (ok && wantListen) { wantListen = false; try { new SpeechBridge().srStart(srLang); } catch (Exception e) {} }
    else {
      wantListen = false;
      JSONObject o = jev("error");
      try { o.put("code", 9); o.put("msg", "إذن الميكروفون مرفوض. اسمح به من إعدادات التطبيق."); } catch (Exception e) {}
      srEmit(o);
    }
  }
  private android.webkit.PermissionRequest camReq;
  @Override protected void onDestroy() {
    try { if (sr != null) { sr.cancel(); sr.destroy(); sr = null; } } catch (Exception e) {}
    try { if (tts != null) { tts.stop(); tts.shutdown(); tts = null; } } catch (Exception e) {}
    try { if (web != null) web.destroy(); } catch (Exception e) {}
    super.onDestroy();
  }

}

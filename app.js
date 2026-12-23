/* مفاتيح الإعداد: غيّر هذه القيم فقط */
const SITE={repo:"selim306306/fehras",contact:"https://github.com/selim306306/fehras/issues/new",wa:"",telegram:"https://t.me/fehras_library",facebook:"https://www.facebook.com/share/g/1bk5ootVKg/",wc:"https://chat.whatsapp.com/CDvVcy7HyfP2v8WoWveALY?s=cl&p=a&iam=2"};
const MOON='<svg class="e" viewBox="0 0 24 24" stroke-linecap="round" stroke-linejoin="round"><path d="M20 14A8 8 0 0110 4a8 8 0 1010 10z"/></svg>',SUN='<svg class="e" viewBox="0 0 24 24" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="4"/><path d="M12 2v3M12 19v3M2 12h3M19 12h3M5 5l2 2M17 17l2 2M19 5l-2 2M7 17l-2 2"/></svg>';
(function(){
 const LSg=k=>{try{return localStorage.getItem(k)}catch(e){return null}},LSs=(k,v)=>{try{localStorage.setItem(k,v)}catch(e){}};
 let t=LSg("th");if(t!=="dark"&&t!=="light"){try{t=matchMedia("(prefers-color-scheme:dark)").matches?"dark":"light"}catch(e){t="light"}}
 const r=document.documentElement;r.dataset.t=t;
 const tg=document.getElementById("tg");if(tg){tg.innerHTML=t==="dark"?SUN:MOON;tg.onclick=()=>{const n=r.dataset.t==="dark"?"light":"dark";r.dataset.t=n;LSs("th",n);tg.innerHTML=n==="dark"?SUN:MOON}}
 const io=new IntersectionObserver(es=>es.forEach(e=>{if(e.isIntersecting){e.target.classList.add("in");io.unobserve(e.target)}}),{threshold:.12});
 document.querySelectorAll(".rv").forEach(e=>io.observe(e));
 document.querySelectorAll("[data-n]").forEach(el=>{const to=+el.dataset.n;let done=0;new IntersectionObserver((es,o)=>{if(es[0].isIntersecting&&!done){done=1;const s=performance.now();(function f(n){const k=Math.min(1,(n-s)/1200);el.textContent=Math.round(to*(1-Math.pow(1-k,3)))+(el.dataset.s||"");if(k<1)requestAnimationFrame(f)})(s);o.disconnect()}}).observe(el)});
 /* مساعد الردود الآلية (يعمل بالكامل داخل الصفحة، بدون أي مفاتيح أو خوادم) */
 const norm=s=>s.toLowerCase().replace(/[\u064B-\u0652\u0640]/g,"").replace(/[أإآ]/g,"ا").replace(/ى/g,"ي").replace(/ة/g,"ه").replace(/[^\u0621-\u064Aa-z0-9 ]/g," ");
 const KB=[
 {k:"مجاني سعر بكام تكلفه فلوس اشتراك دفع ببلاش مدفوع",a:"مجاني للمدارس الحكومية — ورخصة مدفوعة للمدارس الخاصة والخليج. من غير إعلانات ولا حساب. كل بياناتك بتتحفظ على جهازك."},
 {k:"تحميل نزل تنزيل download apk رابط حمل",a:"من قسم «التحميل» فوق: فيه نسختين، <b>المكتبة ١</b> و<b>المكتبة ٢</b> لو عندك مكتبتين. <a href=\"index.html#download\">اذهب للتحميل</a>"},
 {k:"تثبيت تنصيب install ثبت مصادر غير معروفه ينفتح بيقولي",a:"بعد التحميل افتح الملف. لو أندرويد سأل، اسمح بالتثبيت من المتصفح أو من «الملفات» مرة واحدة. الخطوات بالتفصيل في قسم «طريقة التثبيت»."},
 {k:"ايفون ios apple اي فون",a:"النسخة الحالية للأندرويد فقط. على الأيفون ممكن تفتح نسخة المتصفح لو اتاحت، لكن مفيش تطبيق للأيفون دلوقتي."},
 {k:"مفتاح api ذكاء اصطناعي gemini جيميني groq جروك مفتاح ai",a:"الذكاء الاصطناعي اختياري ومجاني. خطوات الحصول على المفاتيح وأماكن لصقها في صفحة مخصصة: <a href=\"keys.html\">دليل مفاتيح الذكاء الاصطناعي</a>"},
 {k:"انترنت نت اوفلاين offline بدون",a:"البرنامج بيشتغل بدون إنترنت. الإنترنت مطلوب بس لجلب بيانات الكتاب بالتدمك وللذكاء الاصطناعي."},
 {k:"بيانات امان خصوصيه سيرفر سحابه الطلاب اسماء",a:"البيانات محلية على جهازك. مفيش حساب ولا سيرفر. ولو استخدمت الذكاء الاصطناعي، البرنامج بيبعت أقل معلومات لازمة ومن غير أسماء الطلاب."},
 {k:"نسخه احتياطيه باك اب backup استرجاع ضاع فقد حفظ",a:"من الإعدادات ← النسخ الاحتياطي: بتنزل ملف بكل بياناتك، وتقدر ترجعه في أي وقت أو على تليفون تاني. خد نسخة بشكل دوري."},
 {k:"باركود مسح scan كاميرا كارنيه",a:"البرنامج بيمسح باركود الكتب وكارنيهات الطلاب بالكاميرا، وفيه وضع الاستعارة والإرجاع المتتابع: كتاب ثم كارنيه = إعارة، وكتاب معار = إرجاع فوري."},
 {k:"اعاره ارجاع استعاره متاخر تاخير",a:"تسجيل الإعارة والإرجاع بالمسح أو بالبحث، مواعيد تلقائية حسب قواعدك، وقائمة المتأخر وتقرير شهري جاهز للطباعة."},
 {k:"طباعه تقرير سجل نماذج pdf",a:"فيه تقرير الإعارة الشهري وسجلات وكشوف حضور ودرجات وجدول حصص، كلها بتتطبع A4 أبيض وأسود مع ترويسة المدرسة وخانات التوقيع."},
 {k:"اكسل excel استيراد ملف كتب رفع",a:"تقدر تستورد كتبك من ملف Excel وتصدّرها كمان. الأعمدة المعروفة بتتعرف تلقائياً."},
 {k:"مكتبتين مكتبه 2 نسختين",a:"لو عندك مكتبتين، نزّل <b>المكتبة ٢</b> كتطبيق منفصل. كل واحدة ببياناتها المستقلة."},
 {k:"تحديث update نسخه اصدار جديد",a:"نزّل النسخة الجديدة وثبّتها فوق القديمة: بياناتك بتفضل زي ما هي. خد نسخة احتياطية قبل أي تحديث للاطمئنان."},
 {k:"مشكله خطا عطل بيعمل بلاغ دعم تواصل اكلم صاحب",a:"اكتب لنا مشكلتك بالتفصيل (اسم الموبايل ونسخة البرنامج وإيه اللي حصل) من الزرار تحت."},
 {k:"اهلا مرحبا السلام ازيك هاي",a:"أهلاً بيك! اسألني عن التحميل أو التثبيت أو مميزات البرنامج أو مفاتيح الذكاء الاصطناعي."}];
 const el=id=>document.getElementById(id),bm=el("bm");if(!bm)return;
 const add=(c,h)=>{const d=document.createElement("div");d.className="m "+c;d.innerHTML=h;bm.appendChild(d);bm.scrollTop=bm.scrollHeight};
 const SOC=()=>SITE.telegram||SITE.facebook||"";
 const contact=()=>SOC()?'<a target="_blank" rel="noopener" href="'+SOC()+'">تواصل مع صاحب البرنامج</a>':SITE.wa?'<a target="_blank" rel="noopener" href="https://wa.me/'+SITE.wa+'">راسلنا على واتساب</a>':'<a target="_blank" rel="noopener" href="'+SITE.contact+'">اكتب لنا مشكلتك أو سؤالك</a>';
 function ans(q){const w=norm(q).split(/\s+/).filter(x=>x.length>1);let best=null,bs=0;KB.forEach(e=>{const ks=norm(e.k).split(/\s+/);let s=0;w.forEach(x=>ks.forEach(k=>{if(k===x)s+=2;else if(x.length>3&&(k.includes(x)||x.includes(k))&&k.length>2)s+=1}));if(s>bs){bs=s;best=e}});
  return bs>=1?best.a:"مش متأكد إني فهمت سؤالك. جرّب تسأل عن: التحميل، التثبيت، السعر، الإنترنت، البيانات، المفاتيح. أو "+contact()+" وهنرد عليك."}
 const AIURL="https://fehras-ai.selim30630.workers.dev",AIK="fehras_ai_day";
 const aiLeft=()=>{try{const d=new Date().toISOString().slice(0,10),s=JSON.parse(localStorage.getItem(AIK)||"{}");return s.d===d?15-(s.n||0):15}catch(e){return 15}};
 const aiUse=()=>{try{const d=new Date().toISOString().slice(0,10),s=JSON.parse(localStorage.getItem(AIK)||"{}");localStorage.setItem(AIK,JSON.stringify({d:d,n:(s.d===d?s.n||0:0)+1}))}catch(e){}};
 const esc=t=>t.replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;").replace(/\n/g,"<br>");
 let busy=false;
 function ask(q,typed){q=q.trim();if(!q)return;add("u",q.replace(/</g,"&lt;"));
  const fb=()=>setTimeout(()=>add("b",ans(q)),350);
  if(!typed||busy||q.length>300||aiLeft()<=0||!window.fetch)return fb();
  busy=true;const w=document.createElement("div");w.className="m b";w.textContent="لحظة...";bm.appendChild(w);bm.scrollTop=bm.scrollHeight;
  const ctl=window.AbortController?new AbortController():null;let done=0,fin=()=>{if(done)return false;done=1;clearTimeout(tm);busy=false;return true},tm=setTimeout(()=>{ctl&&ctl.abort();if(fin()){w.remove();add("b",ans(q))}},12000);
  fetch(AIURL,{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify({q:q}),signal:ctl?ctl.signal:undefined})
   .then(r=>r.ok?r.json():Promise.reject()).then(j=>{if(!j||!j.a)throw 0;if(!fin())return;aiUse();w.innerHTML=esc(j.a)+'<div class="ainote">رد آلي بالذكاء الاصطناعي وقد يخطئ.</div>';bm.scrollTop=bm.scrollHeight})
   .catch(()=>{if(fin()){w.remove();add("b",ans(q))}})}
 add("b","أهلاً! أنا المساعد الذكي. اسألني أي حاجة عن البرنامج.");
 const qs=el("qs");["هل هو مجاني؟","إزاي أحمّله؟","إزاي أثبّته؟","مفاتيح الذكاء الاصطناعي","بياناتي في أمان؟"].forEach(t=>{const b=document.createElement("button");b.textContent=t;b.onclick=()=>ask(t);qs.appendChild(b)});
 el("botb").onclick=()=>el("botp").classList.toggle("open");
 el("bf").onsubmit=e=>{e.preventDefault();const i=el("bq");ask(i.value,true);i.value=""};
 el("bc").href=SOC()?SOC():SITE.wa?"https://wa.me/"+SITE.wa:SITE.contact;
})();

;(function(){document.addEventListener('click',function(e){var x=e.target.closest&&e.target.closest('#features .card, .steps.ins li');if(x&&!e.target.closest('a'))x.classList.toggle('open')})})();

;(function(){var el=function(i){return document.getElementById(i)};if(!el("cfm"))return;
var L=[["cwa",SITE.wa?"https://wa.me/"+SITE.wa:""],["ctg",SITE.telegram],["cwc",SITE.wc],["cfb2",SITE.facebook]];L.forEach(function(p){var e=el(p[0]);if(e&&p[1]){e.href=p[1];e.hidden=false}});
function msg(){var t=el("cft").value,m=el("cfm").value.trim();var x="فهرس - "+t+"\n\n"+(m||"(اكتب رسالتك هنا)");if(el("cfd").checked)x+="\n\n---\nالجهاز: "+navigator.userAgent+"\nالصفحة: "+location.href;return x}
function upd(){var t=el("cft").value,m=el("cfm").value.trim();el("cfg").href=SITE.contact+"?title="+encodeURIComponent("فهرس - "+t)+"&body="+encodeURIComponent(msg())}
["cft","cfm","cfd"].forEach(function(i){el(i).addEventListener("input",upd);el(i).addEventListener("change",upd)});upd();
function need(){if(!el("cfm").value.trim()){el("cfnote").textContent="اكتب رسالتك الأول.";el("cfm").focus();return false}return true}
el("cfc").onclick=function(){if(!need())return;var x=msg(),done=function(){el("cfnote").textContent="تم النسخ. الصقها وابعتها لصاحب البرنامج."},fail=function(){el("cfnote").textContent="النسخ مش شغال، انسخ النص من الخانة يدويا."};if(navigator.clipboard&&navigator.clipboard.writeText){navigator.clipboard.writeText(x).then(done,function(){fb(x,done,fail)})}else fb(x,done,fail)};
function fb(x,done,fail){var t=document.createElement("textarea");t.value=x;t.setAttribute("readonly","");t.style.position="fixed";t.style.top="0";t.style.right="0";t.style.left="auto";t.style.opacity="0";t.style.height="1px";t.style.border="0";document.body.appendChild(t);var ok=false;try{t.focus();t.select();if(t.setSelectionRange)t.setSelectionRange(0,t.value.length);ok=document.execCommand("copy")===true}catch(e){ok=false}t.remove();if(ok){done()}else{fail()}}
el("cfs").onclick=function(){if(!need())return;var x=msg();if(navigator.share){navigator.share({text:x}).catch(function(){})}else{el("cfc").click()}};
el("cfg").addEventListener("click",function(e){if(!need())e.preventDefault()});
})();

;(function(){try{if(!/^https?:$/.test(location.protocol)||!window.fetch)return;
var P=location.pathname,K='fehras_sig_'+P,U=[P,'style.css','app.js'];
function sig(u){return fetch(u,{method:'HEAD',cache:'no-store'}).then(function(r){return r.ok?(r.headers.get('etag')||r.headers.get('last-modified')||''):''})}
function sg(){try{return localStorage.getItem(K)}catch(e){return null}}
function ss(v){try{localStorage.setItem(K,v)}catch(e){}}
setTimeout(function(){Promise.all(U.map(sig)).then(function(s){if(s.some(function(x){return!x}))return;var n=s.join('|'),o=sg();
if(!o){ss(n);return}
if(o===n)return;
Promise.all(U.map(function(u){return fetch(u,{cache:'reload'})})).then(function(){ss(n);location.reload()}).catch(function(){})}).catch(function(){})},1200)}catch(e){}})();

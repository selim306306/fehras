/* مفاتيح الإعداد: غيّر هذه القيم فقط */
const SITE={repo:"selim306306/fehras",contact:"https://github.com/selim306306/fehras/issues/new",wa:"",telegram:"",facebook:""};
(function(){ const t=SITE.telegram,f=SITE.facebook; if(!t&&!f) return; const sec=document.getElementById("contact"); if(sec) sec.hidden=false; const n=document.getElementById("navc"); if(n) n.hidden=false; const a=document.getElementById("ctg"); if(a&&t){ a.href=t; a.hidden=false; } const b=document.getElementById("cfb"); if(b&&f){ b.href=f; b.hidden=false; } })();
const MOON='<svg class="e" viewBox="0 0 24 24" stroke-linecap="round" stroke-linejoin="round"><path d="M20 14A8 8 0 0110 4a8 8 0 1010 10z"/></svg>',SUN='<svg class="e" viewBox="0 0 24 24" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="4"/><path d="M12 2v3M12 19v3M2 12h3M19 12h3M5 5l2 2M17 17l2 2M19 5l-2 2M7 17l-2 2"/></svg>';
(function(){
 const r=document.documentElement,t=localStorage.getItem("th")||(matchMedia("(prefers-color-scheme:dark)").matches?"dark":"light");r.dataset.t=t;
 const tg=document.getElementById("tg");if(tg){tg.innerHTML=t==="dark"?SUN:MOON;tg.onclick=()=>{const n=r.dataset.t==="dark"?"light":"dark";r.dataset.t=n;localStorage.setItem("th",n);tg.innerHTML=n==="dark"?SUN:MOON}}
 const io=new IntersectionObserver(es=>es.forEach(e=>{if(e.isIntersecting){e.target.classList.add("in");io.unobserve(e.target)}}),{threshold:.12});
 document.querySelectorAll(".rv").forEach(e=>io.observe(e));
 document.querySelectorAll("[data-n]").forEach(el=>{const to=+el.dataset.n;let done=0;new IntersectionObserver((es,o)=>{if(es[0].isIntersecting&&!done){done=1;const s=performance.now();(function f(n){const k=Math.min(1,(n-s)/1200);el.textContent=Math.round(to*(1-Math.pow(1-k,3)))+(el.dataset.s||"");if(k<1)requestAnimationFrame(f)})(s);o.disconnect()}}).observe(el)});
 /* مساعد الردود الآلية (يعمل بالكامل داخل الصفحة، بدون أي مفاتيح أو خوادم) */
 const norm=s=>s.toLowerCase().replace(/[\u064B-\u0652\u0640]/g,"").replace(/[أإآ]/g,"ا").replace(/ى/g,"ي").replace(/ة/g,"ه").replace(/[^\u0621-\u064Aa-z0-9 ]/g," ");
 const KB=[
 {k:"مجاني سعر بكام تكلفه فلوس اشتراك دفع ببلاش مدفوع",a:"البرنامج مجاني بالكامل: من غير اشتراك ولا إعلانات ولا حساب. كل بياناتك بتتحفظ على جهازك."},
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
 function ask(q){q=q.trim();if(!q)return;add("u",q.replace(/</g,"&lt;"));setTimeout(()=>add("b",ans(q)),350)}
 add("b","أهلاً! أنا المساعد الآلي. اسألني أي حاجة عن البرنامج.");
 const qs=el("qs");["هل هو مجاني؟","إزاي أحمّله؟","إزاي أثبّته؟","مفاتيح الذكاء الاصطناعي","بياناتي في أمان؟"].forEach(t=>{const b=document.createElement("button");b.textContent=t;b.onclick=()=>ask(t);qs.appendChild(b)});
 el("botb").onclick=()=>el("botp").classList.toggle("open");
 el("bf").onsubmit=e=>{e.preventDefault();const i=el("bq");ask(i.value);i.value=""};
 el("bc").href=SOC()?SOC():SITE.wa?"https://wa.me/"+SITE.wa:SITE.contact;
})();

;(function(){document.addEventListener('click',function(e){var x=e.target.closest&&e.target.closest('#features .card, .steps.ins li');if(x&&!e.target.closest('a'))x.classList.toggle('open')})})();

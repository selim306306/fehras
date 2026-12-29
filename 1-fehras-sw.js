/* فهرس: عامل الخدمة. الصفحات دائماً من الشبكة أولاً (cache reload)، والنسخة المخزنة للعمل دون اتصال فقط. */
const BUILD='1.114.1';const CACHE='fehras-pwa-'+BUILD;   /* حدّثه مع كل إصدار */
const BASE=self.registration.scope;
const BIG=['3-3-fehras-pc.html','4-fehras-pc2.html'].map(p=>BASE+p);const SHELL=['index.html','style.css','app.js','5-fehras-m1.json','6-fehras-m2.json','2-brand-icon-192.png','2-fehras-icon-512.png','3-icon-maskable-192.png','3-icon-maskable-512.png','manifest.webmanifest'].map(p=>BASE+p);
const LAZY=['img62.json','img64.json'].map(p=>BASE+p);const NET_MS=4000;
async function killAll(){try{const ks=await caches.keys();await Promise.all(ks.map(k=>caches.delete(k)))}catch(e){}try{await self.registration.unregister()}catch(e){}
 try{const cs=await self.clients.matchAll({type:'window'});cs.forEach(c=>{try{c.navigate(c.url)}catch(e){}})}catch(e){}}
async function killCheck(){try{const r=await fetch(BASE+'version.json?k='+Date.now(),{cache:'no-store'});if(!r.ok)return false;const j=await r.json();if(j&&j.kill===true){await killAll();return true}}catch(e){}return false}
self.addEventListener('install',e=>{e.waitUntil(caches.open(CACHE).then(c=>Promise.all(SHELL.concat(BIG).map(u=>fetch(u,{cache:'reload'}).then(r=>{if(r&&r.ok)return c.put(u,r)}).catch(()=>{})))))});
self.addEventListener('activate',e=>{e.waitUntil((async()=>{if(await killCheck())return;const ks=await caches.keys();await Promise.all(ks.filter(k=>k!==CACHE).map(k=>caches.delete(k)))})())});
function withTimeout(p,ms){return new Promise((res,rej)=>{const t=setTimeout(()=>rej(new Error('timeout')),ms);p.then(v=>{clearTimeout(t);res(v)},e=>{clearTimeout(t);rej(e)})})}
self.addEventListener('fetch',e=>{const r=e.request;if(r.method!=='GET')return;const u=new URL(r.url);if(u.origin!==location.origin)return;
 const key=u.origin+u.pathname;const isShell=SHELL.includes(key)||BIG.includes(key);const isLazy=LAZY.includes(key);const isNav=r.mode==='navigate';
 if(!isShell&&!isLazy&&!isNav)return;
 if(u.pathname.indexOf(new URL(BASE).pathname)!==0)return;
 e.respondWith((async()=>{
  if(BIG.includes(key)){try{const c=await caches.open(CACHE);const m=await c.match(key,{ignoreSearch:true});if(m){fetch(key,{cache:'reload'}).then(r=>{if(r&&r.ok)c.put(key,r.clone())}).catch(()=>{});if(isNav){killCheck()}return m}}catch(x){}}
  try{const fr=fetch(isNav?r.url:key,{cache:'reload'});const resp=isNav?await fr:await withTimeout(fr,isLazy?60000:NET_MS);
   if(resp&&resp.ok&&(SHELL.includes(key)||BIG.includes(key)||isLazy)){const c=await caches.open(CACHE);c.put(key,resp.clone())}
   if(isNav){killCheck()}
   return resp}
  catch(err){let m=await caches.match(key,{ignoreSearch:true});if(!m&&isNav)m=await caches.match(BASE+'index.html',{ignoreSearch:true});if(m)return m;return fetch(r)}
 })())});

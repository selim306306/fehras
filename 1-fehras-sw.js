const V="fehras-pc-1";
const P=["/fehras/3-fehras-pc.html","/fehras/4-fehras-pc2.html"];
const A=P.concat(["/fehras/5-fehras-m1.json","/fehras/6-fehras-m2.json","/fehras/2-brand-icon-192.png","/fehras/2-fehras-icon-512.png"]);
self.addEventListener("install",e=>{e.waitUntil(caches.open(V).then(c=>c.addAll(A)).then(()=>self.skipWaiting()))});
self.addEventListener("activate",e=>{e.waitUntil(caches.keys().then(k=>Promise.all(k.filter(x=>x!==V).map(x=>caches.delete(x)))).then(()=>self.clients.claim()))});
self.addEventListener("fetch",e=>{const r=e.request,u=new URL(r.url);if(r.method!=="GET"||u.origin!==location.origin||!A.includes(u.pathname))return;
e.respondWith(fetch(r).then(x=>{if(x&&x.ok){const y=x.clone();caches.open(V).then(c=>c.put(u.pathname,y))}return x}).catch(()=>caches.match(u.pathname)))});

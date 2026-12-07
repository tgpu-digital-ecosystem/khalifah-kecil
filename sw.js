const CACHE="kk-v27-realworld-20261207";
const SHELL=["/","/index.html","/manifest.webmanifest","/kk-3d-characters.js?v=1","/vendor/three/three.module.js","/vendor/three/three.core.js","/vendor/three/RoomEnvironment.js","/tgpu-feedback.css?v=2","/tgpu-feedback.js?v=2","/khalifah-i18n.js?v=1","/kindness-missions.js?v=1","/realworld.css?v=1","/realworld-missions.js?v=1","/realworld-platform.js?v=1","/khalifah-kecil-logo.png"];
self.addEventListener("install",event=>{event.waitUntil(caches.open(CACHE).then(cache=>cache.addAll(SHELL)).then(()=>self.skipWaiting()))});
self.addEventListener("activate",event=>{event.waitUntil(caches.keys().then(keys=>Promise.all(keys.filter(key=>key!==CACHE).map(key=>caches.delete(key)))).then(()=>self.clients.claim()))});
self.addEventListener("fetch",event=>{
  if(event.request.method!=="GET")return;
  const url=new URL(event.request.url);
  if(url.origin!==self.location.origin)return;
  if(event.request.mode==="navigate"){
    event.respondWith(fetch(event.request).then(response=>{const copy=response.clone();caches.open(CACHE).then(cache=>cache.put("./index.html",copy));return response}).catch(()=>caches.match("./index.html")));
    return;
  }
  event.respondWith(caches.match(event.request).then(cached=>cached||fetch(event.request).then(response=>{if(response&&response.status===200){const copy=response.clone();caches.open(CACHE).then(cache=>cache.put(event.request,copy))}return response})));
});

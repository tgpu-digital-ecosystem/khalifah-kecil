const CACHE = "kk-v28-realworld-release";
const SHELL = ["/", "/index.html", "/manifest.webmanifest", "/apple-touch-icon.png",
  "/khalifah-icon-192.png", "/khalifah-icon-512.png", "/kk-3d-characters.js?v=1",
  "/vendor/three/three.module.js", "/vendor/three/three.core.js", "/vendor/three/RoomEnvironment.js",
  "/tgpu-feedback.css?v=2", "/tgpu-feedback.js?v=2", "/khalifah-i18n.js?v=1", "/kindness-missions.js?v=1",
  "/realworld.css?v=1", "/realworld-missions.js?v=1", "/realworld-platform.js?v=1", "/khalifah-kecil-logo.png"];
const OFFLINE_PAGE = "/index.html";
self.addEventListener("install", event => {
  event.waitUntil(caches.open(CACHE).then(cache => cache.addAll(SHELL)).then(() => self.skipWaiting()));
});
self.addEventListener("activate", event => {
  event.waitUntil(caches.keys().then(keys => Promise.all(keys.filter(key => key.startsWith("kk-v") && key !== CACHE)
    .map(key => caches.delete(key)))).then(() => self.clients.claim()));
});
self.addEventListener("fetch", event => {
  const request = event.request;
  const url = new URL(request.url);
  if (request.method !== "GET" || url.origin !== self.location.origin) return;
  const cacheKey = url.pathname + url.search;
  if (request.mode === "navigate" && ["/", OFFLINE_PAGE].includes(url.pathname)) {
    event.respondWith(fetch(request).catch(async () => (await (await caches.open(CACHE)).match(OFFLINE_PAGE)) ||
      new Response("Offline", { status: 503 })));
  } else if (SHELL.includes(cacheKey)) {
    event.respondWith(caches.open(CACHE).then(async cache => (await cache.match(cacheKey)) || fetch(request)));
  }
});

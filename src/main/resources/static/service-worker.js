
const CACHE_NAME = "fintrack-v1";

const FILES_TO_CACHE = [
    "/",
    "/index.html",
    "/login.html",
    "/register.html",
    "/dashboard.html",
    "/manifest.json",
    "/fintrack1.png",
    "/fintrack2.png"
];

self.addEventListener("install", event => {
    event.waitUntil(
        caches.open(CACHE_NAME)
            .then(cache => cache.addAll(FILES_TO_CACHE))
    );

    self.skipWaiting();
});

self.addEventListener("activate", event => {
    event.waitUntil(
        caches.keys().then(keys =>
            Promise.all(
                keys
                    .filter(key => key !== CACHE_NAME)
                    .map(key => caches.delete(key))
            )
        )
    );

    self.clients.claim();
});

self.addEventListener("fetch", event => {
    const url = new URL(event.request.url);

    // Do not cache API requests
    if (url.pathname.startsWith("/api/")) {
        return;
    }

    if (event.request.method !== "GET") {
        return;
    }

    event.respondWith(
        caches.match(event.request).then(cachedResponse => {
            return cachedResponse || fetch(event.request);
        })
    );
});

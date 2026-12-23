package com.example.netflix.routes

import com.example.netflix.App.*

/**
 * Very small "router" that mimics the Angular routing config.
 * You can expand this with a real router library (e.g. kotlin-routing)
 * or just use [window.location] checks inside your components.
 */
fun redirectIfNeeded() {
    val path = window.location.pathname
    when {
        path == "/" -> { /* show Home */ }
        path == "/login" -> { /* show Login */ }
        path == "/dashboard" -> { /* show Dashboard */ }
        else -> window.location.href = "/"   // fallback
    }
}

/** Call once on page load */
fun initRouting() {
    redirectIfNeeded()
    // You could also subscribe to `window.onpopstate` for back‑button handling.
}
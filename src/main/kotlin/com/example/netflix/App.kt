package com.example.netflix

import com.example.netflix.routes.initRouting

// This is the entry point that the generated HTML calls.
fun main() {
    // Initialise our tiny router (or whatever UI you want)
    initRouting()

    // Simple "Hello, Kotlin/JS!" written to the page body:
    val h1 = document.createElement("h1") as HTMLHeadingElement
    h1.textContent = "Netflix-Kotlin (Kotlin/JS)"
    document.body.appendChild(h1)

    // You could also render a full‑blown component tree here.
}
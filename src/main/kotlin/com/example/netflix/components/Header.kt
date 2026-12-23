package com.example.netflix.components

import com.example.netflix.routes.initRouting
import kotlin.js.Dynamic

// This function will be called from the HTML template (see below)
fun renderHeader(): Dynamic {
    // Example: a simple button that navigates to "/dashboard"
    val btn = document.createElement("button") as HTMLButtonElement
    btn.textContent = "Dashboard"
    btn.onclick = { _ -> initRouting(); return@onclick false }
    return btn
}
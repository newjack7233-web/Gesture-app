package com.example.foldpointer

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class PointerService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Hook gesture / pointer events here
    }

    override fun onInterrupt() {
        // Clean up if interrupted
    }

    fun tapAt(x: Float, y: Float) {
        val path = Path().apply { moveTo(x, y) }
        val stroke = GestureDescription.StrokeDescription(path, 0L, 50L)
        val request = GestureDescription.Builder()
            .addStroke(stroke)
            .build()
        dispatchGesture(request, null, null)
    }
}

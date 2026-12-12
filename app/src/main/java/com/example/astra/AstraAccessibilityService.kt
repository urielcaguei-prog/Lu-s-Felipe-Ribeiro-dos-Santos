package com.example.astra
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
class AstraAccessibilityService : AccessibilityService() {
 override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
 override fun onInterrupt() {}
}
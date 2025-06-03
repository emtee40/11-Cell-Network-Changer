package com.tre.a11cellnetworkchanger

import android.app.Activity
import android.os.Bundle

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        intent.setClassName("com.android.phone", "com.android.phone.settings.RadioInfo")
        startActivity(intent)
    }
}
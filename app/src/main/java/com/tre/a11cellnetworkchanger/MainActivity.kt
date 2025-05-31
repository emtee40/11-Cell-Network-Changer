package com.tre.a11cellnetworkchanger


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
                intent.setClassName("com.android.phone", "com.android.phone.settings.RadioInfo")
            startActivity(intent)
        }
    }
package com.example.myapplication

import android.app.Application
import com.example.myapplication.utils.SharedPreference

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        val sharedPreferences = SharedPreference()
        sharedPreferences.unit(this)
    }
}
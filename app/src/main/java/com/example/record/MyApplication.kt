package com.example.record

import android.app.Application
import android.util.Log
import androidx.room.Room



class MyApplication : Application() {
    private val TAG: String = "MyApplication"

    override fun onCreate() {
        super.onCreate()
        DBHandler.dbHandler.init(this)

    }
}
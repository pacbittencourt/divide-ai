package com.pacbittencourt.divideai

import android.app.Application
import com.pacbittencourt.divideai.di.initKoin
import org.koin.android.ext.koin.androidContext

class DivideAiApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@DivideAiApplication)
        }
    }
}
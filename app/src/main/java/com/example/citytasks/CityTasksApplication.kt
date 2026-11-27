package com.example.citytasks

import android.app.Application
import com.example.citytasks.data.AppContainer

class CityTasksApplication : Application() {
    lateinit var container: AppContainer
        private set
    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
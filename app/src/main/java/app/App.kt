package app

import android.app.Application
import di.appModule
import di.dataModule
import di.domainModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(listOf(appModule, dataModule, domainModule))
        }
    }
    companion object {
        const val MY_APPLICATION_PREFERENCES = "my_application_preferences"
        const val FAVORITE_COURSE_KEY = "favorite_course_key"
    }
}
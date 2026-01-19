package di

import android.content.Context
import android.content.SharedPreferences
import app.App
import com.example.data.impl.CourseRepositoryImpl
import com.example.data.impl.FavoriteCoursesRepositoryImpl
import com.example.data.network.NetworkClient
import com.example.data.network.RetrofitClient
import com.example.domain.api.CourseRepository
import com.example.domain.api.FavoriteCoursesRepository
import com.google.gson.Gson
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.named
import org.koin.dsl.module

const val APP_PREFERENCES = "APP_PREFERENCES"
const val FAVORITE_COURSE_KEY = "FAVORITE_COURSE_KEY"


val dataModule = module {

    single<SharedPreferences>(named(APP_PREFERENCES)) {
        androidContext().getSharedPreferences(App.MY_APPLICATION_PREFERENCES, Context.MODE_PRIVATE)
    }

    single<SharedPreferences>(named(FAVORITE_COURSE_KEY)) {
        androidContext().getSharedPreferences(App.FAVORITE_COURSE_KEY, Context.MODE_PRIVATE)
    }

    single<NetworkClient> {
        RetrofitClient(context = androidContext())
    }

    single<Gson> {
        Gson()
    }

    factory<CourseRepository> {
        CourseRepositoryImpl(networkClient = get())
    }

    single<FavoriteCoursesRepository> {
        FavoriteCoursesRepositoryImpl(
            sharedPreferences = get(named(FAVORITE_COURSE_KEY)),
            gson = get()
        )
    }

}
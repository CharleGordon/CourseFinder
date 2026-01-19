package di

import com.example.domain.api.CourseInteractor
import com.example.domain.api.FavoriteCoursesInteractor
import com.example.domain.impl.CourseInteractorImpl
import com.example.domain.impl.FavoriteCoursesInteractorImpl
import org.koin.dsl.module

val domainModule = module {

    factory<CourseInteractor> {
        CourseInteractorImpl(courseRepository = get())
    }

    factory<FavoriteCoursesInteractor> {
        FavoriteCoursesInteractorImpl(favoriteCoursesRepository = get())
    }

}
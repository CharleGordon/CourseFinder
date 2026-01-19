package com.example.domain.impl

import com.example.domain.api.FavoriteCoursesInteractor
import com.example.domain.api.FavoriteCoursesRepository
import com.example.domain.models.Course

class FavoriteCoursesInteractorImpl(
    private val favoriteCoursesRepository: FavoriteCoursesRepository
) : FavoriteCoursesInteractor {

    override suspend fun getFavoriteCourses(): List<Course> {
        return favoriteCoursesRepository.getFavoriteCourses()
    }

    override suspend fun setFavoriteCourseStatus(course: Course) : Boolean{
        val isCurrentFavorite = favoriteCoursesRepository.getFavoriteCourses().any { course.id == it.id }
        if (isCurrentFavorite) {
            favoriteCoursesRepository.removeFavoriteCourse(course.id)
            return false
        } else {
            favoriteCoursesRepository.saveFavoriteCourse(course)
            return true
        }
    }

    override suspend fun updateFavoriteCourseStatus(courses: List<Course>): List<Course> {
        val favoriteCourses = favoriteCoursesRepository.getFavoriteCourses().toMutableList()
        val favoriteCoursesIds = favoriteCourses.map { it.id }.toSet()
        courses.forEach { course ->
            val isFavoriteInShared = favoriteCoursesIds.contains(course.id)

            course.hasLike = isFavoriteInShared
        }
        return courses
    }


}
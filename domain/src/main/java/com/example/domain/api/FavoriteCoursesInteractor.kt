package com.example.domain.api

import com.example.domain.models.Course

interface FavoriteCoursesInteractor {
    suspend fun getFavoriteCourses(): List<Course>
    suspend fun setFavoriteCourseStatus(course: Course): Boolean
    suspend fun updateFavoriteCourseStatus(courses: List<Course>): List<Course>
}
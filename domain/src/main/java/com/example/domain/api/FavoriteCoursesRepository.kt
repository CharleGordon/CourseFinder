package com.example.domain.api

import com.example.domain.models.Course

interface FavoriteCoursesRepository {
    suspend fun getFavoriteCourses(): List<Course>
    suspend fun saveFavoriteCourse(course: Course)
    suspend fun removeFavoriteCourse(courseId: String)
}
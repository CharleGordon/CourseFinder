package com.example.domain.api

import com.example.domain.models.Course

interface CourseInteractor {
    suspend fun searchCourses(): List<Course>
}
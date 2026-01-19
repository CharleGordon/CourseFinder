package com.example.domain.api

import com.example.domain.models.Course

interface CourseRepository {
    suspend fun searchCourses(): List<Course>
}
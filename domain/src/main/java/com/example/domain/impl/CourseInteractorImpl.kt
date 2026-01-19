package com.example.domain.impl

import com.example.domain.api.CourseInteractor
import com.example.domain.api.CourseRepository
import com.example.domain.models.Course
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CourseInteractorImpl(private val courseRepository: CourseRepository) : CourseInteractor {

    override suspend fun searchCourses(): List<Course> {
        return withContext(Dispatchers.IO) {
            courseRepository.searchCourses()
        }
    }
}
package com.example.data.impl

import com.example.data.dto.SearchResponse
import com.example.data.network.NetworkClient
import com.example.domain.api.CourseRepository
import com.example.domain.models.Course

class CourseRepositoryImpl(private val networkClient: NetworkClient) : CourseRepository {

    override suspend fun searchCourses(): List<Course> {
        val response = networkClient.doRequest()
        if (response.isSuccessful) {
            return (response as SearchResponse).courses.map {
                Course(
                    it.id,
                    it.title,
                    it.text,
                    it.price,
                    it.rate,
                    it.startDate,
                    it.hasLike,
                    it.publishDate
                )
            }
        } else {
            return emptyList()
        }
    }
}
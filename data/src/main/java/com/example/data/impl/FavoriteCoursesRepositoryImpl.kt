package com.example.data.impl

import android.content.SharedPreferences
import com.example.domain.api.FavoriteCoursesRepository
import com.example.domain.models.Course
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FavoriteCoursesRepositoryImpl(
    private val sharedPreferences: SharedPreferences,
    private val gson: Gson
) : FavoriteCoursesRepository {

    private val favoritesKey = "favorite_courses"

    override suspend fun getFavoriteCourses(): List<Course> {
        val json = sharedPreferences.getString(favoritesKey, null)
        if (json.isNullOrEmpty()) {
            return emptyList()
        }
        val type = object : TypeToken<List<Course>>() {}.type
        return gson.fromJson(json, type)
    }

    override suspend fun saveFavoriteCourse(course: Course) {
        val currentFavorites = getFavoriteCourses().toMutableList()
        if (currentFavorites.none { it.id == course.id }) {
            course.hasLike = true
            currentFavorites.add(course)
            saveFavoriteCourses(currentFavorites)
        }
    }

    override suspend fun removeFavoriteCourse(courseId: String) {
        val currentFavorites = getFavoriteCourses().toMutableList()
        currentFavorites.removeAll { it.id == courseId }
        saveFavoriteCourses(currentFavorites)
    }

    private fun saveFavoriteCourses(favorites: List<Course>) {
        val json = gson.toJson(favorites)
        sharedPreferences.edit().putString(favoritesKey, json).apply()
    }

}
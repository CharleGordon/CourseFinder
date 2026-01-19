package com.example.domain.models

data class Course(
    val id: String,
    val title: String,
    val text: String,
    val price: String,
    val rate: Float,
    val startDate: String,
    var hasLike: Boolean = false,
    val publishDate: String
    )

package com.example.job_one.data

class PostRepository {
    suspend fun getPosts() = RetrofitInstance.api.getPost()
}
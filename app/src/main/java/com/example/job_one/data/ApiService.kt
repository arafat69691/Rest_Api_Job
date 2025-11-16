package com.example.job_one.data
import com.example.job_one.model.Post
import retrofit2.http.GET
interface ApiService {
    @GET("Posts")
    suspend fun getPost(): List<Post>
}
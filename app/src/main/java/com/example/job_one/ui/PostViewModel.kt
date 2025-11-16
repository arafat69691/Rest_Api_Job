package com.example.job_one.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.job_one.data.PostRepository
import com.example.job_one.model.Post
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {
    private val repository = PostRepository()

    val postsLiveData = MutableLiveData<List<Post>>()

    fun fetchPosts(){
        viewModelScope.launch {
            try {
                val result = repository.getPosts()
                postsLiveData.value = result
            }catch (e: Exception){
                postsLiveData.value = emptyList()
            }
        }
    }
}
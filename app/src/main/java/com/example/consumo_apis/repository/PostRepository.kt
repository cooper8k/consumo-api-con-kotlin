package com.example.consumo_apis.repository

import com.example.consumo_apis.data.model.Post
import com.example.consumo_apis.data.remote.RetrofitInstance

class PostRepository{
    suspend fun getPost(): List<Post>{
        return RetrofitInstance.api.getPosts()
    }
}
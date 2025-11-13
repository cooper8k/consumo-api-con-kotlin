package com.example.consumo_apis.data.remote

import com.example.consumo_apis.data.model.Post
import  retrofit2.http.GET
interface ApiService{
    @GET("/Posts")
    suspend fun getPosts(): List<Post>
}
package com.example.consumo_apis.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consumo_apis.data.model.Post
import com.example.consumo_apis.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel: ViewModel(){

    private val repository= PostRepository()
    //flujo mutable que obtiene los datos de los posts
    private val _posList= MutableStateFlow<List<Post>>(emptyList())
    // flujo publico solo lectura
    val postList: StateFlow<List<Post>> = _posList
    // se llama automaticamente al iniciar

    init {
        fetchPosts()
    }

    private fun fetchPosts(){
        viewModelScope.launch {
            try {
                _posList.value=repository.getPost()
            }catch (e: Exception){
                println("Error al obtener datos: ${e.localizedMessage}")
            }
        }
    }
}
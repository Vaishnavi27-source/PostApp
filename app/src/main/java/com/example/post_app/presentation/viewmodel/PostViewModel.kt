package com.example.post_app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.post_app.data.model.Post
import com.example.post_app.domain.repository.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(
    private val repository: PostRepository): ViewModel(){

        private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts : StateFlow<List<Post>> = _posts.asStateFlow()

    init {
        getPosts()
    }

    fun getPosts(){
        viewModelScope.launch {
            _posts.value = repository.getPosts()
        }
    }
    fun addPost(title:String, body: String){
        viewModelScope.launch {
            repository.addPost(Post(title = title, body = body))
            getPosts()
        }
    }
    fun updatePost(id: Int, title: String,body: String){
        viewModelScope.launch {
            repository.updatePost(id, Post(id,title,body))
            getPosts()
        }
    }
    fun deletePost(id: Int){
        viewModelScope.launch {
            repository.deletePost(id)
            getPosts()
        }
    }

    }
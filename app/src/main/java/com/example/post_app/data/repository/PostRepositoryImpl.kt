package com.example.post_app.data.repository

import com.example.post_app.data.model.Post
import com.example.post_app.data.remote.ApiService
import com.example.post_app.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val api: ApiService) : PostRepository{
    override suspend fun getPosts() = api.getPosts()
    override suspend fun addPost(post: Post) = api.addPost(post)
    override suspend fun updatePost(id: Int, post: Post) = api.updatePost(id,post)
    override suspend fun deletePost(id: Int) = api.deletePost(id)
    }
package com.example.post_app.domain.repository

import com.example.post_app.data.model.Post

interface PostRepository {
    suspend fun getPosts(): List<Post>
    suspend fun addPost(post: Post): Post
    suspend fun updatePost(id:Int, post: Post): Post
    suspend fun deletePost(id: Int)
}
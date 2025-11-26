package com.team.retrofit.data.repo

import com.team.retrofit.data.model.Post

interface PostsRepo {
    suspend fun getAllPosts(): List<Post>
    suspend fun getPostById(id: Int): Post?

    suspend fun createPost(post: Post): Post
    suspend fun updatePost(id: Int, post: Post): Post
    suspend fun deletePost(id: Int)
}
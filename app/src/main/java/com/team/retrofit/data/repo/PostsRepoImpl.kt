package com.team.retrofit.data.repo

import com.team.retrofit.data.apis.PostApis
import com.team.retrofit.data.model.Post

class PostsRepoImpl(
    private val apis: PostApis
): PostsRepo {

    override suspend fun getAllPosts(): List<Post> {
        return apis.getAllPosts()
    }

    override suspend fun getPostById(id: Int): Post? {
        return apis.getPostById(id)
    }

    override suspend fun createPost(post: Post): Post {
        return apis.createPost(post)
    }

    override suspend fun updatePost(
        id: Int,
        post: Post
    ): Post {
        return apis.updatePost(id, post)
    }}

    suspend fun deletePost(id: Int) {
        return apis.deletePost(id)
    }
}
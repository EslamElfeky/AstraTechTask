package com.example.atratechproject.features.post.domain.repository

import com.example.atratechproject.features.core.Result
import com.example.atratechproject.features.post.domain.entity.MessageEntity
import com.example.atratechproject.features.post.domain.entity.PostEntity

interface PostRepository {
    suspend fun getPosts(): Result<List<PostEntity>, Exception>
    suspend fun getPostById(id: Int): Result<PostEntity, Exception>
    suspend fun deletePost(id: Int): Result<MessageEntity, Exception>
    suspend fun createPost(post: PostEntity): Result<PostEntity, Exception>
    suspend fun updatePost(post: PostEntity): Result<PostEntity, Exception>
}
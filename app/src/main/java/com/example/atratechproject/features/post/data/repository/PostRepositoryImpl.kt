package com.example.atratechproject.features.post.data.repository

import com.example.atratechproject.features.core.Result
import com.example.atratechproject.features.core.RootError
import com.example.atratechproject.features.post.data.model.toMessageEntity
import com.example.atratechproject.features.post.data.model.toMultipart
import com.example.atratechproject.features.post.data.model.toPostEntity
import com.example.atratechproject.features.post.data.remote.PostApi
import com.example.atratechproject.features.post.domain.entity.MessageEntity
import com.example.atratechproject.features.post.domain.entity.PostEntity
import com.example.atratechproject.features.post.domain.repository.PostRepository
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val remoteDataSource: PostApi
) : PostRepository {

    override suspend fun getPosts(): Result<List<PostEntity>, RootError> {
        return try {
            val response = remoteDataSource.getAllPosts()

                Result.Success(response.map { it.toPostEntity() })


        } catch (e: Exception) {
            Result.Error(e)
        }

    }




    override suspend fun getPostById(id: Int): Result<PostEntity, RootError> {
        return try {
            val response =  remoteDataSource.getPostById(id)
                Result.Success(response.toPostEntity())

        } catch (e: Exception) {
            Result.Error(e)
        }

    }




    override suspend fun deletePost(id: Int): Result<MessageEntity, Exception> {
        return try {
            val response =   remoteDataSource.deletePost(id)
            Result.Success(response.toMessageEntity())

        } catch (e: Exception) {
            Result.Error(e)
        }

    }



    override suspend  fun createPost(post: PostEntity): Result<PostEntity, Exception> {
        val titleBody = post.title?.toRequestBody("text/plain".toMediaTypeOrNull())
        val contentBody = post.content?.toRequestBody("text/plain".toMediaTypeOrNull())
        val photo = post.photo?.toMultipart()
        val response =remoteDataSource.storePost(titleBody, contentBody, photo)
            return try {
                Result.Success(response.toPostEntity())
            } catch (e: Exception) {
                Result.Error(e)
            }


    }

    override suspend fun updatePost(post: PostEntity): Result<PostEntity, Exception> {
        val id = post.id
        val titleBody = post.title?.toRequestBody("text/plain".toMediaTypeOrNull())
        val contentBody = post.content?.toRequestBody("text/plain".toMediaTypeOrNull())
        val photo = post.photo?.toMultipart()
        val response = remoteDataSource.updatePost(id, titleBody, contentBody, photo)
           return try {
            Result.Success(response.toPostEntity())
        } catch (e: Exception) {
            Result.Error(e)
        }


    }
}
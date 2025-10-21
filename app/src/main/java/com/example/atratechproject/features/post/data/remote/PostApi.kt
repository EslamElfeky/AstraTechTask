package com.example.atratechproject.features.post.data.remote

import com.example.atratechproject.BuildConfig
import com.example.atratechproject.features.core.Result
import com.example.atratechproject.features.core.RootError
import com.example.atratechproject.features.post.data.model.MessageModel
import com.example.atratechproject.features.post.data.model.PostModel
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

interface PostApi {
    @GET(BuildConfig.ALL_POSTS_ENDPOINT)
    suspend fun getAllPosts(): List<PostModel>

    @GET("${BuildConfig.SHOE_POST_ENDPOINT}/{id}")
    suspend fun getPostById(@Path("id") id: Int): PostModel

    @Multipart
    @POST(BuildConfig.STORE_POST_ENDPOINT)
    suspend fun storePost(
        @Part("title") title: RequestBody?,
        @Part("content") content: RequestBody?,
        @Part photo: MultipartBody.Part?
    ):PostModel

    @Multipart
    @POST("${BuildConfig.UPDATE_POST_ENDPOINT}/{id}")
    suspend fun updatePost(
        @Path("id") id: Int,
        @Part("title") title: RequestBody?,
        @Part("content") content: RequestBody?,
        @Part photo: MultipartBody.Part?
    ): PostModel

    @POST("${BuildConfig.DELETE_POST_ENDPOINT}/{id}")
    suspend fun deletePost(@Path("id") id: Int): MessageModel//Result<MessageModel, Exception>
}
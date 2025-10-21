package com.example.atratechproject.features.post


import com.example.atratechproject.features.core.network.di.Annotations
import com.example.atratechproject.features.post.data.remote.PostApi
import com.example.atratechproject.features.post.data.repository.PostRepositoryImpl
import com.example.atratechproject.features.post.domain.repository.PostRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PostModule {
    @Provides
    @Singleton
    fun providePostApi(
        @Annotations.CoreNetwork retrofit: Retrofit
    ): PostApi = retrofit.create(PostApi::class.java)

    @Provides
    @Singleton
    fun providePostRepository(
        api: PostApi
    ): PostRepository = PostRepositoryImpl(api)

}
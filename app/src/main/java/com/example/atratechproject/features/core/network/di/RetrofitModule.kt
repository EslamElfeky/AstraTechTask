package com.example.atratechproject.features.core.network.di

import com.example.atratechproject.features.core.network.factory.NetworkAdapterFactory
import com.example.atratechproject.features.core.network.di.Annotations.CoreNetwork
import com.example.atratechproject.BuildConfig
import com.example.atratechproject.features.core.utils.Headers
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

import javax.inject.Singleton



@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {
    @Provides
    @Singleton
    fun provideHeaderInterceptor(): Interceptor =
        Interceptor { chain ->
            val newRequest =
                chain
                    .request()
                    .newBuilder()
                    .addHeader(Headers.Keys.ACCEPT, Headers.ACCEPT_VALUE)
                    .build()
            chain.proceed(newRequest)
        }

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        val logging = HttpLoggingInterceptor()
        logging.level = HttpLoggingInterceptor.Level.BODY
        return logging
    }



    @CoreNetwork
    @Provides
    @Singleton
    fun provideOKHttpClient(
        headerInterceptor: Interceptor,
        loggingInterceptor: HttpLoggingInterceptor,
    ): OkHttpClient =
        OkHttpClient
            .Builder()
            .applyCommonConfiguration(
                headersInterceptor = headerInterceptor,
                loggingInterceptor = loggingInterceptor,

            )
            .retryOnConnectionFailure(false)
            .build()

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder()
            .setLenient()
            .create()
    }

    @CoreNetwork
    @Provides
    @Singleton
    fun provideRetrofit(
        gson: Gson,
        apiCallAdapterFactory: NetworkAdapterFactory,
        @CoreNetwork okHttpClient: OkHttpClient
    ): Retrofit =
        Retrofit
            .Builder().addConverterFactory(GsonConverterFactory.create(gson))
            .applyCommonConfiguration(apiCallAdapterFactory)
            .client(okHttpClient)
            .baseUrl(BuildConfig.BASE_URL)
            .build()


}
package com.epn.tallerMoviles.data.remote.api// data/remote/api/JsonPlaceholderApi.kt
import com.epn.tallerMoviles.data.remote.dto.PostDto
import retrofit2.http.*

interface JsonPlaceholderApi {

    @GET("posts/{id}")
    suspend fun getPost(@Path("id") id: Int): PostDto

    @PUT("posts/{id}")
    suspend fun updatePost(
        @Path("id") id: Int,
        @Body post: PostDto
    ): PostDto
}
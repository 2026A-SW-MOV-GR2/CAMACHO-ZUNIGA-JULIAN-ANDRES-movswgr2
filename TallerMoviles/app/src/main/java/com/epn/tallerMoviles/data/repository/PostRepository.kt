package com.epn.tallerMoviles.data.repository
import com.epn.tallerMoviles.data.remote.RetrofitClient
import com.epn.tallerMoviles.data.remote.dto.PostDto
import com.epn.tallerMoviles.utils.Resource

class PostRepository {

    private val api = RetrofitClient.instance

    suspend fun getPost(id: Int): Resource<PostDto> {
        return try {
            val response = api.getPost(id)
            Resource.Success(response)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error desconocido")
        }
    }

    suspend fun updatePost(id: Int, post: PostDto): Resource<PostDto> {
        return try {
            val response = api.updatePost(id, post)
            Resource.Success(response)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error al actualizar")
        }
    }
}
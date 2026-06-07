package com.epn.tallerMoviles.ui.rest
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epn.tallerMoviles.data.remote.dto.PostDto
import com.epn.tallerMoviles.data.repository.PostRepository
import com.epn.tallerMoviles.utils.Resource
import kotlinx.coroutines.launch

class RestViewModel : ViewModel() {

    private val repository = PostRepository()

    // LiveData privado (mutable) y público (solo lectura)
    private val _postState = MutableLiveData<Resource<PostDto>>()
    val postState: LiveData<Resource<PostDto>> = _postState

    private val _updateState = MutableLiveData<Resource<PostDto>>()
    val updateState: LiveData<Resource<PostDto>> = _updateState

    fun getPost(id: Int) {
        _postState.value = Resource.Loading         // 1. Mostrar loading
        viewModelScope.launch {                     // 2. Lanzar coroutine
            _postState.value = repository.getPost(id) // 3. Resultado
        }
    }

    fun updatePost(id: Int, title: String, body: String) {
        val currentPost = (_postState.value as? Resource.Success)?.data ?: return
        val updatedPost = currentPost.copy(title = title, body = body)
        _updateState.value = Resource.Loading
        viewModelScope.launch {
            _updateState.value = repository.updatePost(id, updatedPost)
        }
    }
}
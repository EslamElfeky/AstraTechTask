package com.example.atratechproject.features.post.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atratechproject.features.core.event.UiEvent
import com.example.atratechproject.features.core.ui_text.UiText

import com.example.atratechproject.features.core.Result
import com.example.atratechproject.features.post.presentation.viewmodel.event.BlogEvent
import com.example.atratechproject.features.core.utils.useCaseOperation
import com.example.atratechproject.features.post.domain.entity.PostEntity
import com.example.atratechproject.features.post.domain.repository.PostRepository
import com.example.atratechproject.features.post.presentation.viewmodel.state.BlogState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class BlogViewModel @Inject constructor(
    private val repository: PostRepository
) : ViewModel() {
    private val _blogEvent = Channel<UiEvent>()
    val blogEvent = _blogEvent.receiveAsFlow()
    private val _blogState = MutableStateFlow(BlogState())
    val blogState: StateFlow<BlogState> = _blogState.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = BlogState()
    )

    init {
        useCaseOperation(
            scope = viewModelScope,
            useCase = {
                repository.getPosts()
            },
            onSuccess = { showBlogs ->
                _blogState.update { it.copy(showBlogs = showBlogs) }
            },
            onError = { error ->
                UiText.from(error.error.message)?.let { _blogEvent.send(UiEvent.ShowSnackBar(it)) }
            },
        )
    }

    fun onEvent(event: BlogEvent) {
        when (event) {
            is BlogEvent.Click.CreateBlog -> {
                createBlog()
            }

            is BlogEvent.Click.DeleteBlog -> {
                deleteBlog()
            }

            is BlogEvent.Click.ShowBlog -> {
                showBlog()
            }

            is BlogEvent.Click.UpdateBlog -> {
                updateBlog()
            }

            is BlogEvent.Input.BlogId -> {
                _blogState.update { it.copy(id = event.id) }
            }

            is BlogEvent.Input.CreateBlog.CreateBlogTitle -> {
                _blogState.update { it.copy(createBlog = it.createBlog.copy(title = event.title)) }
            }

            is BlogEvent.Input.CreateBlog.CreateBlogContent -> {
                _blogState.update { it.copy(createBlog = it.createBlog.copy(content = event.content)) }
            }

            is BlogEvent.Input.CreateBlog.CreateBlogPhoto -> {
                _blogState.update { it.copy(createBlog = it.createBlog.copy(photo = event.photo)) }
            }

            is BlogEvent.Input.UpdateBlog.UpdateBlogId -> {
                _blogState.update { it.copy(updateBlog = it.updateBlog.copy(id = event.id)) }
            }

            is BlogEvent.Input.UpdateBlog.UpdateBlogTitle -> {
                _blogState.update { it.copy(updateBlog = it.updateBlog.copy(title = event.title)) }
            }

            is BlogEvent.Input.UpdateBlog.UpdateBlogContent -> {
                _blogState.update { it.copy(updateBlog = it.updateBlog.copy(content = event.content)) }
            }

            is BlogEvent.Input.UpdateBlog.UpdateBlogPhoto -> {
                _blogState.update { it.copy(updateBlog = it.updateBlog.copy(photo = event.photo)) }
            }

        }
    }

    private fun createBlog() = useCaseOperation(
        scope = viewModelScope,
        useCase = {
            _blogState.update { it.copy(isLoading = true) }
            val createPostParams = blogState.value.createBlog
            val blogsParams = PostEntity(
                title = createPostParams.title,
                content = createPostParams.content,
                photo = createPostParams.photo
            )
            repository.createPost(blogsParams)
        },
        onSuccess = { blog ->

            UiText.from("Blog created successfully")?.let {
                _blogEvent.send(
                    UiEvent.CombinedEvents(
                        listOf(
                            UiEvent.ShowSnackBar(
                                it
                            ),
                            UiEvent.NavEvent.HomeScreen
                        )
                    )
                )
            }

            _blogState.update {
                it.copy(
                    showBlogs = it.showBlogs.plus(blog), isLoading = false
                )

            }
        },
        onError = {
            UiText.from(it.error.message)?.let { message -> _blogEvent.send(UiEvent.ShowSnackBar(message)) }
        }
    )

    private fun deleteBlog() = useCaseOperation(
        scope = viewModelScope,
        useCase = {
            val id = blogState.value.id
            repository.deletePost(id)
        },
        onSuccess = {
            val id = blogState.value.id

            _blogState.update { state ->
                state.copy(showBlogs = state.showBlogs.filterNot { blog ->
                    blog.id == id
                })
            }
            UiText.from(it.message)?.let { message ->
                _blogEvent.send(
                    UiEvent.CombinedEvents(
                        listOf(
                            UiEvent.ShowSnackBar(message),
                            UiEvent.NavEvent.HomeScreen,
                        )
                    )
                )
            }
        },
        onError = {
            UiText.from(it.error.message)?.let { message -> _blogEvent.send(UiEvent.ShowSnackBar(message)) }

        }
    )

    private fun showBlog() = useCaseOperation(
        scope = viewModelScope,
        useCase = {
            val id = blogState.value.id
            repository.getPostById(id)
        },
        onSuccess = { blog ->
            _blogState.update { it.copy(showBlog = blog) }
            _blogEvent.send(UiEvent.NavEvent.BlogDetailsScreen(blog.id))
        },
        onError = {
            UiText.from(it.error.message)?.let { message -> _blogEvent.send(UiEvent.ShowSnackBar(message)) }

        },
    )

    private fun updateBlog() = useCaseOperation(
        scope = viewModelScope,
        useCase = {
            _blogState.update { it.copy(isLoading = true) }
            val updateBlog = _blogState.value.updateBlog
            val id = updateBlog.id
            if (id == null) {
                return@useCaseOperation Result.Error(Exception("Blog id is null"))
            }
            val blogEntity =PostEntity(
                id = updateBlog.id,
                title = updateBlog.title,
                content = updateBlog.content,
                photo = updateBlog.photo,
            )
            repository.updatePost(blogEntity)
        },
        onSuccess = { blog ->
            UiText.from("success update blog")?.let {
                _blogEvent.send(
                    UiEvent.CombinedEvents(
                        listOf(
                            UiEvent.ShowSnackBar(
                                it
                            ),
                            UiEvent.NavEvent.HomeScreen

                        )
                    )
                )
            }
            _blogState.update {
                it.copy(
                    isLoading = false,
                    showBlogs = it.showBlogs.map { old ->
                        if (old.id == blog.id) blog else old
                    }
                )

            }

        },
        onError = {
            UiText.from(it.error.message)?.let { message -> _blogEvent.send(UiEvent.ShowSnackBar(message)) }
        }
    )

}
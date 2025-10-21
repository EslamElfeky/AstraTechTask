package com.example.atratechproject.features.post.presentation.viewmodel.state


import com.example.atratechproject.features.post.domain.entity.PostEntity

data class BlogState(
    val isLoading: Boolean = false,
    val createBlog: CreateBlog = CreateBlog(),
    val updateBlog: UpdateBlog = UpdateBlog(),
    val deleteBlog: DeleteBlog = DeleteBlog(),
    val id: Int = -1,
    val showBlog: PostEntity? = null,
    val showBlogs: List<PostEntity> = emptyList()
)

data class CreateBlog(
    val title: String = "",
    val content: String = "",
    val photo: String = "",
)

data class UpdateBlog(
    val id: Int? = null,
    val title: String? = null,
    val content: String? = null,
    val photo: String? = null,
)


data class DeleteBlog(
    val id: Int? = null
)
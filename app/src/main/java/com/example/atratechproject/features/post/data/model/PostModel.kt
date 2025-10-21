package com.example.atratechproject.features.post.data.model

import com.example.atratechproject.features.core.utils.TimeConverter.formatTimestamp
import com.example.atratechproject.features.post.domain.entity.PostEntity
import com.google.gson.annotations.SerializedName

data class PostModel(
    val id: Int,
    val title: String,
    val content: String,
    val photo: String,
    @SerializedName("created_at") val created: String,
    @SerializedName("updated_at") val updated: String
)

fun PostModel.toPostEntity(): PostEntity {
    return PostEntity(
        id = id,
        title = title,
        content = content,
        photo = photo,
        created = formatTimestamp(created),
        updated = formatTimestamp(updated)
    )
}
fun List <PostModel>.toListOfPostEntity(): List<PostEntity> = map { it.toPostEntity() }
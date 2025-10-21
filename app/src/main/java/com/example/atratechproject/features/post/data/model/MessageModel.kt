package com.example.atratechproject.features.post.data.model

import com.example.atratechproject.features.post.domain.entity.MessageEntity

data class MessageModel(
    val message: String
)
fun MessageModel.toMessageEntity() : MessageEntity{ return MessageEntity(message = message) }

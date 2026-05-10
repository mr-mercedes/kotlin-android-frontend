package pro.borovikov.messenger.data.vo

import kotlinx.serialization.Serializable

@Serializable
data class MessageVO(
    val id: Long,
    val senderId: Long,
    val recipientId: Long,
    val conversationId: Long,
    val body: String,
    val createdAt: String
)
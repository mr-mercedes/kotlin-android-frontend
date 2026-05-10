package pro.borovikov.messenger.data.vo

import kotlinx.serialization.Serializable

@Serializable
data class ConversationVO(
    val conversationId: Long,
    val secondPartyUsername: String,
    val messages: ArrayList<MessageVO>
)
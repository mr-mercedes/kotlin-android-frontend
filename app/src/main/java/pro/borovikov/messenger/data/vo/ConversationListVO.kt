package pro.borovikov.messenger.data.vo

import kotlinx.serialization.Serializable

@Serializable
data class ConversationListVO(
    val conversations: List<ConversationVO>
)
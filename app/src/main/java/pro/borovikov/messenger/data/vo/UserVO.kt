package pro.borovikov.messenger.data.vo

import kotlinx.serialization.Serializable

@Serializable
data class UserVO (
    val id: Long,
    val username: String?,
    val phoneNumber: String?,
    val status: String?,
    val createdAt: String?
)
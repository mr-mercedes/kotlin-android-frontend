package pro.borovikov.messenger.data.vo

import kotlinx.serialization.Serializable

@Serializable
data class UserListVO(
    val users: List<UserVO>
)
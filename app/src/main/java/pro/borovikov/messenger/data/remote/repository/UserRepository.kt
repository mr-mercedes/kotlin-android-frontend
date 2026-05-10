package pro.borovikov.messenger.data.remote.repository

import pro.borovikov.messenger.data.vo.UserListVO
import pro.borovikov.messenger.data.vo.UserVO
import retrofit2.Response

interface UserRepository {

    fun findById(id: Long): Response<UserVO>
    fun all(): Response<UserListVO>
    fun echoDetails(): Response<UserVO>
}
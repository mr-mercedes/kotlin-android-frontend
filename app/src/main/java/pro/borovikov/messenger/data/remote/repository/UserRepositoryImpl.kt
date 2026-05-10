package pro.borovikov.messenger.data.remote.repository

import android.content.Context
import android.database.Observable
import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.data.vo.UserListVO
import pro.borovikov.messenger.data.vo.UserVO
import pro.borovikov.messenger.service.MessengerApiService

class UserRepositoryImpl(ctx: Context) : UserRepository {

    private val preferences: AppPreferences = AppPreferences.create(ctx)
    private val service: MessengerApiService = MessengerApiService.getInstance()


    override fun findById(id: Long): Observable<UserVO> {
        return service.showUser(id, preferences.accessToken as String)
    }

    override fun all(): Observable<UserListVO> {
        return service.listUsers(preferences.accessToken as String)
    }

    override fun echoDetails(): Observable<UserVO> {
        return service.echoDetails(preferences.accessToken as String)
    }
}
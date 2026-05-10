package pro.borovikov.messenger.ui.login

import android.text.TextUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.data.remote.request.LoginRequestObject
import pro.borovikov.messenger.data.vo.UserVO
import pro.borovikov.messenger.service.MessengerApiService
import pro.borovikov.messenger.ui.auth.AuthInteractor

class LoginInteractorImpl : LoginInteractor {

    override lateinit var userDetails: UserVO
    override lateinit var accessToken: String
    override lateinit var submittedUsername: String
    override lateinit var submittedPassword: String
    private val service: MessengerApiService = MessengerApiService.getInstance()

    override fun login(
        username: String,
        password: String,
        listener: AuthInteractor.OnAuthFinishedListener
    ) {

        when {
            TextUtils.isEmpty(username) -> listener.onUsernameError()
            TextUtils.isEmpty(password) -> listener.onPasswordError()

            else -> {
                val requestObject = LoginRequestObject(
                    username,
                    password
                )

                CoroutineScope(Dispatchers.IO).launch {

                    try {
                        val res = service.login(requestObject)
                        withContext(Dispatchers.Main) {
                            if (res.isSuccessful) {
                                accessToken =
                                    res.headers()["Authorization"] ?: ""
                                listener.onAuthSuccess()
                            } else {
                                listener.onAuthError()
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            listener.onAuthError()
                        }
                        e.printStackTrace()
                    }
                }
            }
        }
    }

    override fun retrieveDetails(
        preferences: AppPreferences,
        listener: LoginInteractor.OnDetailsRetrievalFinishedListener
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val token = preferences.accessToken

                if (token.isNullOrBlank()) {
                    withContext(Dispatchers.Main) {
                        listener.onDetailsRetrievalError()
                    }
                    return@launch
                }

                val res = service.echoDetails(token)

                withContext(Dispatchers.Main) {
                    if (res.isSuccessful) {
                        val body = res.body()

                        if (body != null) {
                            userDetails = body
                            listener.onDetailsRetrievalSuccess()
                        } else {
                            listener.onDetailsRetrievalError()
                        }
                    } else {
                        listener.onDetailsRetrievalError()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    listener.onDetailsRetrievalError()
                }

                e.printStackTrace()
            }
        }
    }

    override fun persistAccessToken(preferences: AppPreferences) {
        preferences.storeAccessToken(accessToken)
    }

    override fun persistUserDetails(preferences: AppPreferences) {
        preferences.storeUserDetails(userDetails)
    }
}
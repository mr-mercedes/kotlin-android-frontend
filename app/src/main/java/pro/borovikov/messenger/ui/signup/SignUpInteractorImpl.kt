package pro.borovikov.messenger.ui.signup

import android.text.TextUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.data.remote.request.LoginRequestObject
import pro.borovikov.messenger.data.remote.request.UserRequestObject
import pro.borovikov.messenger.data.vo.UserVO
import pro.borovikov.messenger.service.MessengerApiService
import pro.borovikov.messenger.ui.auth.AuthInteractor

class SignUpInteractorImpl : SignUpInteractor {

    override lateinit var userDetails: UserVO
    override lateinit var accessToken: String
    override lateinit var submittedUsername: String
    override lateinit var submittedPassword: String
    private val service: MessengerApiService = MessengerApiService.getInstance()

    override fun signUp(
        username: String,
        phoneNumber: String,
        password: String,
        listener: SignUpInteractor.OnSignUpFinishedListener
    ) {
        submittedUsername = username
        submittedPassword = password
        val userRequestObject = UserRequestObject(username, password, phoneNumber)
        when {
            TextUtils.isEmpty(username) -> listener.onUsernameError()
            TextUtils.isEmpty(phoneNumber) -> listener.onPhoneNumberError()
            TextUtils.isEmpty(password) -> listener.onPasswordError()

            else -> {
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val res = service.createUser(userRequestObject)
                        withContext(Dispatchers.Main) {
                            if (res.isSuccessful) {
                                val body = res.body()
                                if (body != null) {
                                    userDetails = body
                                    listener.onSuccess()
                                }
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            listener.onError()
                        }
                        e.printStackTrace()
                    }
                }
            }

        }
    }

    override fun getAuthorization(listener: AuthInteractor.OnAuthFinishedListener) {
        val userRequestObject = LoginRequestObject(submittedUsername, submittedPassword)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val res = service.login(userRequestObject)
                withContext(Dispatchers.Main) {
                    if (res.isSuccessful) {
                        accessToken = res.headers()["Authorization"] as String
                        listener.onAuthSuccess()
                    }
                }
            } catch (e: Exception) {
                listener.onAuthError()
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
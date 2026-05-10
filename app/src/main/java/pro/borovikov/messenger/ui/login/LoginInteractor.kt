package pro.borovikov.messenger.ui.login

import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.ui.auth.AuthInteractor

interface LoginInteractor : AuthInteractor {
    interface OnDetailsRetrievalFinishedListener {
        fun onDetailsRetrievalSuccess()
        fun onDetailsRetrievalError()
    }

    fun login(
        username: String, password: String,
        listener: AuthInteractor.OnAuthFinishedListener
    )

    fun retrieveDetails(
        preferences: AppPreferences,
        listener: OnDetailsRetrievalFinishedListener
    )
}
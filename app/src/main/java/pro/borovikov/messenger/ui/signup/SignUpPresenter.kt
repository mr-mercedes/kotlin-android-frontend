package pro.borovikov.messenger.ui.signup

import pro.borovikov.messenger.data.local.AppPreferences

interface SignUpPresenter {
    var preferences: AppPreferences
    fun executeSignUp(username: String, phoneNumber: String, password: String)
}
package pro.borovikov.messenger.ui.login

import pro.borovikov.messenger.ui.BaseView
import pro.borovikov.messenger.ui.auth.AuthView

interface LoginView : BaseView, AuthView {

    fun showProgress()
    fun hiedProgress()
    fun setUsernameError()
    fun setPasswordError()
    fun navigateToSignUp()
    fun navigateToHome()
}
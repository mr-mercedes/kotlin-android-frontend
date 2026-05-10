package pro.borovikov.messenger.ui.signup

import pro.borovikov.messenger.ui.BaseView
import pro.borovikov.messenger.ui.auth.AuthView

interface SignUpView: BaseView, AuthView {

    fun showProgress()
    fun showSignUpError()
    fun hideProgress()
    fun setUsernameError()
    fun setPhoneNumberError()
    fun setPasswordError()
    fun navigateToHome()
}
package pro.borovikov.messenger.ui.login

import pro.borovikov.messenger.data.local.AppPreferences
import pro.borovikov.messenger.ui.auth.AuthInteractor

class LoginPresenterImpl(private val view: LoginView) :
    LoginPresenter, AuthInteractor.OnAuthFinishedListener,
    LoginInteractor.OnDetailsRetrievalFinishedListener {

    private val interactor: LoginInteractor = LoginInteractorImpl()
    private val preferences: AppPreferences =
        AppPreferences.create(view.getContext())

    override fun executeLogin(username: String, password: String) {
        view.showProgress()
        interactor.login(username, password, this)
    }

    override fun onAuthSuccess() {
        interactor.persistAccessToken(preferences)
        interactor.retrieveDetails(preferences, this)
    }

    override fun onAuthError() {
        view.showAuthError()
        view.hiedProgress()
    }

    override fun onUsernameError() {
        view.hiedProgress()
        view.setUsernameError()
    }

    override fun onPasswordError() {
        view.hiedProgress()
        view.setPasswordError()
    }

    override fun onDetailsRetrievalSuccess() {
        interactor.persistUserDetails(preferences)
        view.hiedProgress()
        view.navigateToHome()
    }

    override fun onDetailsRetrievalError() {
        interactor.retrieveDetails(preferences, this)
    }
}
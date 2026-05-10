package pro.borovikov.messenger.service

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody
import pro.borovikov.messenger.data.remote.request.LoginRequestObject
import pro.borovikov.messenger.data.remote.request.MessageRequestObject
import pro.borovikov.messenger.data.remote.request.StatusUpdateRequestObject
import pro.borovikov.messenger.data.remote.request.UserRequestObject
import pro.borovikov.messenger.data.vo.ConversationListVO
import pro.borovikov.messenger.data.vo.ConversationVO
import pro.borovikov.messenger.data.vo.MessageVO
import pro.borovikov.messenger.data.vo.UserListVO
import pro.borovikov.messenger.data.vo.UserVO
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface MessengerApiService {

    @POST("login")
    @Headers("Content-Type: application/json")
    fun login(@Body user: LoginRequestObject): Response<ResponseBody>

    @POST("users/registrations")
    fun createUser(@Body user: UserRequestObject): Response<UserVO>

    @GET("users")
    fun listUsers(@Header("Authorization") authorization: String): Response<UserListVO>

    @PUT("users")
    fun updateUserStatus(
        @Body request: StatusUpdateRequestObject,
        @Header("Authorization") authorization: String
    ): Response<UserVO>

    @GET("users/{userId}")
    fun showUser(
        @Path("userId") userId: Long,
        @Header("Authorization") authorization: String
    ): Response<UserVO>

    @GET("users/details")
    fun echoDetails(@Header("Authorization") authorization: String): Response<UserVO>

    @POST("messages")
    fun createMessage(
        @Body messageRequestObject: MessageRequestObject,
        @Header("Authorization") authorization: String
    ): Response<MessageVO>

    @GET("conversations")
    fun listConversations(@Header("Authorization") authorization: String): Response<ConversationListVO>

    @GET("conversations/{conversationId}")
    fun showConversation(
        @Path("conversationId") conversationId: Long,
        @Header("Authorization") authorization: String
    ): Response<ConversationVO>

    companion object Factory {

        private const val BASE_URL = "http://10.0.2.2:8080/"

        private val json = Json {
            ignoreUnknownKeys = true
        }
        private var service: MessengerApiService? = null
        fun getInstance(): MessengerApiService {
            if (service == null) {
                val retrofit = Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(
                        json.asConverterFactory("application/json".toMediaType())
                    )
                    .build()
                service = retrofit.create(MessengerApiService::class.java)
            }
            return service!!
        }
    }
}
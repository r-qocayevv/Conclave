package com.revan.conclave.data

import android.util.Log
import com.revan.conclave.data.dto.ReceiveMessageDTO
import com.revan.conclave.data.dto.UserInfoDTO
import com.revan.conclave.data.dto.UserListDTO
import com.revan.conclave.domain.model.SendMessageModel
import com.revan.conclave.domain.model.Status
import com.revan.conclave.domain.model.UserConnectionStatus
import com.revan.conclave.util.JsonParser
import io.socket.client.Socket
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SocketHandler @Inject constructor(
    private val socketService: Socket
) {

    val scope = CoroutineScope(Job() + Dispatchers.IO)

    init {
        socketService.connect()
        observeSocket(scope)
    }

    private val _userList: MutableSharedFlow<UserListDTO?> = MutableSharedFlow()
    val userList = _userList.asSharedFlow()

    private val _receivedMessage: MutableSharedFlow<ReceiveMessageDTO> = MutableSharedFlow()
    val receivedMessage = _receivedMessage.asSharedFlow()

    private val _userConnectionStatus: MutableSharedFlow<UserConnectionStatus> = MutableSharedFlow()
    val userConnectionStatus = _userConnectionStatus.asSharedFlow()

    fun registerUser(userId: String) {
        socketService.emit("register_user", userId)
    }

    fun sendMessage(message: SendMessageModel) {
        val messageData = JSONObject()

        messageData.put("senderId", message.senderId)
        messageData.put("receiverId", message.receiverId)
        messageData.put("message", message.message)

        Log.d("SOCKET_EVENT", "SEND MESSAGE -> $messageData")

        socketService.emit("send_message", messageData)
    }

    fun enterChat(senderID: String) {
        socketService.emit("enter_chat", senderID)
    }

    fun observeSocket(
        scope: CoroutineScope
    ) {
        socketService.on(Socket.EVENT_CONNECT) {
            Log.d("SOCKET_EVENT", "SOCKET CONNECT")
        }

        socketService.on(Socket.EVENT_CONNECT_ERROR) {
            Log.e("SOCKET_EVENT", "CONNECT ERROR: ${it.getOrNull(0)}")
        }

        socketService.on("user_list") { args ->
            val dataJson = args.firstOrNull()?.toString() ?: return@on
            val userList: UserListDTO? = JsonParser.parseFromJson(dataJson)
            Log.d("SOCKET_EVENT", "USER LIST → $userList")
            scope.launch {
                _userList.emit(userList)
            }
        }

        socketService.on("receive_message") { args ->
            val dataJson = args.firstOrNull()?.toString() ?: return@on
            val receiveMessage: ReceiveMessageDTO? = JsonParser.parseFromJson(dataJson)
            Log.d("SOCKET_EVENT", "RECEIVE MESSAGE → $receiveMessage")
            receiveMessage?.let {
                scope.launch {
                    _receivedMessage.emit(it)
                }
            }
        }

        socketService.on("user_online") { args ->
            val dataJson = args.firstOrNull()?.toString() ?: return@on
            val onlineUser: UserInfoDTO? = JsonParser.parseFromJson(dataJson)
            Log.d("SOCKET_EVENT", "ONLINE USER → $onlineUser")
            onlineUser?.let { safeOnlineUser ->
                scope.launch {
                    _userConnectionStatus.emit(
                        value = UserConnectionStatus(safeOnlineUser.userId, Status.ONLINE)
                    )
                }
            }
        }

        socketService.on("user_offline") { args ->
            val dataJson = args.firstOrNull()?.toString() ?: return@on
            val offlineUser: UserInfoDTO? = JsonParser.parseFromJson(dataJson)
            Log.d("SOCKET_EVENT", "OFFLINE USER → $offlineUser")
            offlineUser?.let { safeOfflineUser ->
                scope.launch {
                    _userConnectionStatus.emit(
                        value = UserConnectionStatus(safeOfflineUser.userId, Status.OFFLINE)
                    )
                }
            }
        }

    }

}
package com.revan.conclave.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revan.conclave.data.SocketHandler
import com.revan.conclave.domain.model.Status
import com.revan.conclave.navigation.NavigationCommand
import com.revan.conclave.navigation.Navigator
import com.revan.conclave.util.Constants.MY_USER_ID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private var navigator: Navigator, private val socketHandler: SocketHandler
) : ViewModel() {

    init {
        registerUser()
        enterChat()
    }

    private fun enterChat() {
        viewModelScope.launch {
            socketHandler.enterChat(MY_USER_ID)
            socketHandler.receivedMessage.collectLatest { receivedMessage ->
                _state.update {
                    it.copy(
                        messages = it.messages + receivedMessage
                    )
                }
            }
        }
    }

    private var _state: MutableStateFlow<HomeState> = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()


    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnSearchStringChange -> {
                updateSearchString(event.newValue)
                getSearchedUser()
            }

            is HomeEvent.OnNavigate -> {
                viewModelScope.launch {
                    navigator.sendNavigation(NavigationCommand.OnNavigate(event.route))
                }
            }
        }
    }

    private fun getSearchedUser() {
        val searchString = _state.value.searchString.trim()

        val searchedUserList = if (!searchString.isBlank()) {
            _state.value.userList.filter { it.username.contains(searchString, ignoreCase = true) }
        } else {
            _state.value.userList
        }

        _state.update {
            it.copy(
                searchedUserList = searchedUserList
            )
        }
    }

    fun registerUser() {

        socketHandler.registerUser(MY_USER_ID)
        getUserList()
        getOnlineUserList()

    }

    private fun getMyOwnProfileInfo() {

        val myOwnProfileInfo = _state.value.userList.find { it.id == MY_USER_ID }
        myOwnProfileInfo?.let { myProfileInfo ->
            _state.value.userList.remove(element = myProfileInfo)
            _state.update {
                it.copy(
                    myOwnProfileInfo = myProfileInfo
                )
            }
        }
    }

    private fun getOnlineUserList() {
        viewModelScope.launch {
            socketHandler.userConnectionStatus.collectLatest { userConnectionStatus ->
                val findUser = _state.value.userList.find { it.id == userConnectionStatus.userId }
                findUser?.let { safeUser ->
                    _state.update {
                        it.copy(
                            onlineUserList = when (userConnectionStatus.status) {
                                Status.ONLINE -> {
                                    if (!it.onlineUserList.contains(safeUser)) {
                                        it.onlineUserList + safeUser
                                    } else {
                                        it.onlineUserList
                                    }

                                }

                                Status.OFFLINE -> {
                                    it.onlineUserList - safeUser
                                }
                            }

                        )
                    }
                }
            }
        }
    }

    private fun getUserList() {
        viewModelScope.launch {
            socketHandler.userList.collectLatest { userList ->
                userList?.let { safeUserList ->
                    _state.update {
                        it.copy(
                            userList = safeUserList
                        )
                    }
                }
                getMyOwnProfileInfo()
                getSearchedUser()
            }
        }

    }

    private fun updateSearchString(newString: String) {
        _state.update {
            it.copy(
                searchString = newString.trim()
            )
        }
    }

}
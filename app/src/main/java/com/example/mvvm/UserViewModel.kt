package com.example.mvvm

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


data class UserUiState(
    val name: String = "",
    val age: String = "",
    val loading: Boolean = false,
    val error: String = ""
)

class UserViewModel(private val repository: UserRepository): ViewModel() {
    private val _uiState = mutableStateOf(UserUiState())
    val uiState: State<UserUiState> = _uiState

    fun loadUser(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(loading = true, error = "")

            val fetchedUser = repository.fetchUser(id)

            if (fetchedUser.age < 18) {
                _uiState.value = _uiState.value.copy(
                    error = "User is under 18, cannot access the app!",
                    loading = false
                )
            } else {
                if (fetchedUser.name.isNotEmpty() && fetchedUser.age.toString().isNotEmpty()) {
                    repository.saveUser(fetchedUser)
                    _uiState.value =  _uiState.value.copy(
                        name = fetchedUser.name,
                        age = fetchedUser.age.toString(),
                        loading = false,
                        error = ""
                    )
                }
            }
        }
    }
}
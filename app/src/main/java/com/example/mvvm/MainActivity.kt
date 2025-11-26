package com.example.mvvm


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVMTheme {
                val repository = UserRepository(this)
                val userViewModel = UserViewModel(repository)

                UserInfoScreen(userViewModel)
            }
        }
    }
}

@Composable
fun UserInfoScreen(
    viewModel: UserViewModel
) {

    val uiState by viewModel.uiState

    Column(Modifier.padding(20.dp)) {


        OutlinedTextField(
            value = uiState.name,
            onValueChange = { },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = uiState.age,
            onValueChange = { },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(Modifier.height(16.dp))

        Box(modifier = Modifier,
            contentAlignment = Alignment.Center
        ) {

            if (!uiState.loading) {
                Button(
                    onClick = {
                        viewModel.loadUser(1)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Load User")
                }
            }


            Spacer(Modifier.height(16.dp))

            if (uiState.loading) Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(modifier = Modifier.wrapContentHeight())
            }
        }

        if (uiState.error.isNotEmpty()) Text("Error: ${uiState.error}", color = Color.Red)
    }
}

data class User(val name: String, val age: Int)


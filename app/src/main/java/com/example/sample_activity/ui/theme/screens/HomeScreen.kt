package com.example.sample_activity.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.sample_activity.dataclasses.Result
import com.example.sample_activity.viewmodel.MainViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel,
    onUserItemClicked: (String, String) -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.getAllUsers(users = 10)
    }
    val allUserFlow by viewModel.allUserSharedFlow.collectAsState(initial = emptyList())


    LazyColumn(modifier = modifier.fillMaxSize()) {
        allUserFlow?.let { users ->
            items(users) { user ->
                UserItem(user, onUserItemClicked)
            }
        }
    }
}

@Composable
fun UserItem(user: Result, onUserItemClicked: (String, String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clickable {
                onUserItemClicked(user.nat, user.email)
            }
    ) {
        AsyncImage(
            model = user.picture.thumbnail,
            contentDescription = "${user.name.first} ${user.name.last}",
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = "${user.name.first} ${user.name.last}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(text = user.email, style = MaterialTheme.typography.bodySmall)
        }
    }
}
package com.example.post_app.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.post_app.data.model.Post
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.post_app.presentation.viewmodel.PostViewModel

@Composable
fun PostListScreen(viewModel: PostViewModel = hiltViewModel()){

    val posts by
    viewModel.posts.collectAsState()

    Column(modifier = Modifier.padding(16.dp)){
        Text("Posts", style =
            MaterialTheme.typography.headlineMedium)

        Button(onClick = {viewModel.addPost("New Post", "Body Content")}) {
            Text("Add Post")
        }

        LazyColumn {
            items(posts) { post ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 8.dp)){
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(post.title, style= MaterialTheme.typography.titleMedium)
                        Text(post.body)
                        Row{
                            TextButton(onClick = {viewModel.updatePost(post.id!!,
                                "Updated Title", "Updated Body")}) {
                                Text("Edit")
                            }

                            TextButton(onClick = {viewModel.deletePost(post.id!!)}) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}
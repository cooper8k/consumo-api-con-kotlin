package com.example.consumo_apis.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.consumo_apis.viewmodel.PostViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostScreen(viewModel: PostViewModel){
    // observamos el flujo de datos del view model
    val posts = viewModel.postList.collectAsState().value

    // scaffold con topbar
    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("Listado de post") }
            )
        }
    ) {innerPadding  ->
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)// esto garantida el uso de edge to edge
        ){
            // listado de publicaciones
            LazyColumn (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)// espacio interior de contenido
            ){
                items(posts) {
                    post ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "titulo: ${post.title}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier =  Modifier.height(4.dp))
                            Text(
                                text = post.body,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

    }
}
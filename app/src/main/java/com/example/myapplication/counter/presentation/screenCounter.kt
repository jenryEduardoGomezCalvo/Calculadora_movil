package com.example.myapplication.counter.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun CounterScreen(viewModel : CounterViewModel = viewModel()){
    val count = viewModel.count.collectAsStateWithLifecycle()
    Column(modifier = Modifier
        .fillMaxSize()) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
        ) { Text(text = "${count.value}") }
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
            .weight(1f)
                .fillMaxSize()
        ) {
            Button(
                onClick = {viewModel.increment()}
            ) {
                Text(text = "presioname")
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterScreenPreview(){
    CounterScreen()
}
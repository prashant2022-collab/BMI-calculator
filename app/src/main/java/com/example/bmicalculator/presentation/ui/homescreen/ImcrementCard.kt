package com.example.bmicalculator.presentation.ui.homescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IncrementCard(label: String, value: Int, onDecrement: () -> Unit, onIncrement: () -> Unit,modifier : Modifier) {
    Card(
        modifier = Modifier
            .height(150.dp)
            .width(160.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1D1E33)),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, color = Color.Gray,fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(text = "${value} ", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = onDecrement, contentPadding = PaddingValues(0.dp)) {
                    Text(text = "-")
                }
                Button(onClick = onIncrement, contentPadding = PaddingValues(0.dp)) {
                    Text(text = "+")
                }
            }
        }
    }
}
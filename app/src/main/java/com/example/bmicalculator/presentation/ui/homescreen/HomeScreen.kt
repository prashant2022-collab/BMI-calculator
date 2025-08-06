package com.example.bmicalculator.presentation.ui.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmicalculator.presentation.viewmodel.Gender
import com.example.bmicalculator.presentation.viewmodel.HomeViewModel



@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onCalculateClick: (height: Float, weight: Int, age: Int, isMale: Boolean) -> Unit = { _, _, _, _ -> }
) {
    val selectedGender by viewModel.selectedGender.observeAsState(initial = Gender.MALE)
    val isMale = selectedGender == Gender.MALE
    val height by viewModel.height.observeAsState(initial = 5.5f)
    val weight by viewModel.weight.observeAsState(initial = 60)
    val age by viewModel.age.observeAsState(initial = 25)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0E21))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(25.dp)
    ) {
        Spacer(modifier = Modifier.height(80.dp))

        // Gender selection
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            GenderCard("MALE", Icons.Filled.Male, isSelected = isMale) {
                viewModel.selectGender(Gender.MALE)
            }
            GenderCard("FEMALE", Icons.Filled.Female, isSelected = !isMale) {
                viewModel.selectGender(Gender.FEMALE)
            }
        }

        // Height
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1D1E33)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "HEIGHT", color = Color.Gray, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(
                    text = "${height} Ft",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Slider(
                    value = height,
                    onValueChange = { viewModel.setHeight(it) },
                    valueRange = 4f..6.5f,
                    steps = 25,
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFFEB1555),
                        activeTrackColor = Color(0xFFEB1555)
                    )
                )
            }
        }

        // Weight and Age
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IncrementCard(
                label = "WEIGHT(KG)",
                value = weight,
                onDecrement = { viewModel.decrementWeight() },
                onIncrement = { viewModel.incrementWeight() },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            IncrementCard(
                label = "AGE(Y)",
                value = age,
                onDecrement = { viewModel.decrementAge() },
                onIncrement = { viewModel.incrementAge() },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Calculate Button
        Button(
            onClick = {
                val bmi = weight / ((height / 100f) * (height / 100f)) // cm to m
                onCalculateClick(height, weight, age, isMale)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEB1555))
        ) {
            Text(text = "CALCULATE", fontSize = 20.sp)
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}

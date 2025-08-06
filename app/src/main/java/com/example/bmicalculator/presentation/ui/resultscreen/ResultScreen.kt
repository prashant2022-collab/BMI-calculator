package com.example.bmicalculator.presentation.ui.resultscreen


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun ResultScreen(
    bmi: Float,
    navController: NavController
) {
    val bmiCategory = when {
        bmi < 18.5 -> "Underweight"
        bmi < 25 -> "Normal"
        bmi < 30 -> "Overweight"
        else -> "Obese"
    }

    val bmiDescription = when (bmiCategory) {
        "Underweight" -> "You are underweight. Try to eat more."
        "Normal" -> "Completely Normal. Good Job!"
        "Overweight" -> "You are slightly overweight. Watch your diet."
        "Obese" -> "You are obese. Try to exercise more."
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0E21))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {




        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "YOUR RESULT",
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(500.dp)
                .background(Color(0xFF1D1E33))
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = bmiCategory,
                color = Color(0xFF0CF073), // green
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = String.format("%.1f", bmi),
                color = Color.White,
                fontSize = 80.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = bmiDescription,
                color = Color.White,
                fontSize = 18.sp,
                lineHeight = 24.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEB1555)
            )
        ) {
            Text(
                text = "RE-CALCULATE",
                fontSize = 18.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ResultScreenPreview() {
    ResultScreen(22.5f, NavController(LocalContext.current))
}
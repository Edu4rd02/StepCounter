package com.example.stepcounter.presentation

//import androidx.navigation.NavHostController
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.currentBackStackEntryAsState
//import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.input.pointer.pointerInput

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.Text
import com.example.stepcounter.presentation.theme.StepCounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StepCounterTheme {
                WearFitnessApp()
            }
        }
    }
}



@Composable
fun WearFitnessApp(){
    var currentScreen by remember { mutableIntStateOf(0) }
    var steps by remember { mutableIntStateOf(30) }
    var stepsGoal by remember { mutableIntStateOf(10000) }
    var calories by remember { mutableIntStateOf(25) }
    var caloriesGoal by remember { mutableIntStateOf(800) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectHorizontalDragGestures { change, dragAmount ->
                    change.consume()
                    if (dragAmount > 25) {
                        if (currentScreen > 0) currentScreen--
                    } else if (dragAmount < -25) {
                        if (currentScreen < 2) currentScreen++
                    }
                }
            }
    ) {
        when(currentScreen) {
            0 -> DailyProgressScreen(
                steps = steps,
                calories = calories,
                stepsGoal = stepsGoal,
                caloriesGoal = caloriesGoal,
                onAddStep = {
                    steps++
                    calories++
                }
            )
            1 -> HeartRateScreen()
            2 -> ModifyGoalScreen(
                stepsGoal = stepsGoal,
                caloriesGoal = caloriesGoal,
                onAddStepsGoal = { stepsGoal += 50 },
                onSubtractStepsGoal = { stepsGoal -= 50 },
                onAddCaloriesGoal = { caloriesGoal += 10 },
                onSubtractCaloriesGoal = { caloriesGoal -= 10 }
            )
        }
    }
}
@Composable
fun DailyProgressScreen(
    steps:Int,
    calories: Int,
    stepsGoal: Int,
    caloriesGoal: Int,
    onAddStep: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Daily Progress",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Steps",
            color = Color.Green,
            style = MaterialTheme.typography.titleLarge)
        Text(
            text = "$steps / $stepsGoal",
            color = Color.White,
            style = MaterialTheme.typography.labelMedium

        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Calories",
            color = Color.Red,
            style = MaterialTheme.typography.titleLarge)
        Text(
            text = "$calories / $caloriesGoal",
            color = Color.White,
            style = MaterialTheme.typography.labelMedium

        )
        Spacer(modifier = Modifier.height(10.dp))
        Button( onClick =  onAddStep ){
            Text("Add Step")
        }
    }
}

@Composable
fun HeartRateScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Heart Rate",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "78 BPM ♥️",
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun ModifyGoalScreen(
    stepsGoal: Int,
    caloriesGoal: Int,
    onAddStepsGoal: () -> Unit,
    onAddCaloriesGoal: () -> Unit,
    onSubtractStepsGoal: () -> Unit,
    onSubtractCaloriesGoal: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Modify Goal",
            style = MaterialTheme.typography.titleLarge
            )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text= "Steps",
            style = MaterialTheme.typography.titleMedium
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onSubtractStepsGoal,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Red
                )
            ) {
                Text(
                    text = "-",
                    style = MaterialTheme.typography.displayMedium
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "$stepsGoal",
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.width(12.dp))
            Button(
                onClick = onAddStepsGoal,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Green
                )
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.displayMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Calories",
            style = MaterialTheme.typography.titleMedium
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onSubtractCaloriesGoal,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Red
                )
            ) {
                Text(
                    text = "-",
                    style = MaterialTheme.typography.displayMedium
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "$caloriesGoal",
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.width(12.dp))
            Button(
                onClick = onAddCaloriesGoal,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Green
                )
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.displayMedium
                )
            }
        }
    }
}
package com.example.flightscanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightscanner.ui.theme.FlightScannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FlightScannerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FlightScreen()
                }
            }
        }
    }
}

@Composable
fun FlightScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Flight Info Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Flight Information",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Flight Number: SK 4271",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Departure Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Departure",
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = "Airport: EDI",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Time: 08:30",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Arrival Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Arrival",
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = "Airport: LHR",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Time: 10:45",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
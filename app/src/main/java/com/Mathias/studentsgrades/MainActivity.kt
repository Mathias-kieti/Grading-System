package com.Mathias.studentsgrades

// Android lifecycle import
import android.os.Bundle

// Base activity class for Compose apps
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// Layout & UI components
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.text.KeyboardOptions

// App theme
import com.Mathias.studentsgrades.ui.theme.StudentsGradesTheme

/**
 * Main entry point of the app
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            StudentsGradesTheme {
                MultiSubjectGradeCalculator()
            }
        }
    }
}

/**
 * This composable represents the whole grading screen
 */
@Composable
fun MultiSubjectGradeCalculator() {

    // 🔹 State variables (NO spaces in variable names)
    var mobileAppProgramming by remember { mutableStateOf("") }
    var researchMethodology by remember { mutableStateOf("") }
    var compilerConstruction by remember { mutableStateOf("") }
    var simulationAndModelling by remember { mutableStateOf("") }

    // State for calculated results
    var average by remember { mutableStateOf<Double?>(null) }
    var finalGrade by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Student Grade Calculator",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🔹 Subject inputs (labels CAN have spaces)
            SubjectInput(
                "Mobile Application Programming",
                mobileAppProgramming
            ) { mobileAppProgramming = it }

            SubjectInput("compilerConstruction", compilerConstruction) { compilerConstruction = it }
            SubjectInput("researchMethodology", researchMethodology) { researchMethodology = it }

            SubjectInput(
                "Simulation and Modelling",
                simulationAndModelling
            ) { simulationAndModelling = it }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {

                // Convert input safely
                val m = mobileAppProgramming.toIntOrNull()
                val c = compilerConstruction.toIntOrNull()
                val r = researchMethodology.toIntOrNull()
                val sim = simulationAndModelling.toIntOrNull()

                // Validate inputs
                if (m != null && c != null && r != null && sim != null &&
                    m in 0..100 && c in 0..100 && r in 0..100 && sim in 0..100
                ) {

                    // Calculate average
                    average = (m + c + r + sim) / 4.0

                    // Assign grade
                    finalGrade = when {
                        average!! >= 70 -> "A"
                        average!! >= 60 -> "B"
                        average!! >= 50 -> "C"
                        average!! >= 40 -> "D"
                        else -> "Fail, Prepare for a Supp"
                    }
                } else {
                    average = null
                    finalGrade = "Invalid input"
                }

            }) {
                Text("Calculate Average & Grade")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Show results
            average?.let {
                Text(
                    text = "Average: %.2f".format(it),
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "Final Grade: $finalGrade",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            if (finalGrade == "Invalid input") {
                Text(
                    text = finalGrade,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

/**
 * Reusable subject input field
 */
@Composable
fun SubjectInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    )
}

/**
 * Preview (Design view only)
 */
@Preview(showBackground = true)
@Composable
fun PreviewMultiSubjectGradeCalculator() {
    StudentsGradesTheme {
        MultiSubjectGradeCalculator()
    }
}

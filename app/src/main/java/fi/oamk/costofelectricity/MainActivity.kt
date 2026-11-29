package fi.oamk.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import fi.oamk.costofelectricity.ui.theme.CostOfElectricityTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {

    // Allows the use of experimental Material3 components, such as the customized Slider
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CostOfElectricityTheme {

                // Main theme color used throughout the application
                val bluePurple = Color(0xFF6650A4)

                Column(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(16.dp)
                ) {

                    // These variables store user input and remember their values when the UI updates
                    // Electricity consumption entered by the user (kWh)
                    var consumption by remember {
                        mutableStateOf("")
                    }

                    // Electricity price per kWh, controlled by the Slider
                    var price by remember {
                        mutableStateOf(0.25f)
                    }

                    // Stores whether the reduced VAT checkbox is selected
                    var reducedVat by remember {
                        mutableStateOf(false)
                    }

                    // Current VAT percentage (24% by default)
                    var vatPercentage by remember {
                        mutableStateOf(24f)
                    }

                    // Convert the consumption text into a number
                    // If the input is empty or invalid, use 0 instead
                    var consumptionValue = consumption.toFloatOrNull() ?: 0f

                    // Round the electricity price to two decimal places
                    val roundedPrice = (price * 100).roundToInt() / 100f

                    // Calculate the electricity cost before VAT
                    val electricityCost = consumptionValue * roundedPrice

                    // Calculate the VAT amount based on the selected VAT percentage
                    val vatAmount = electricityCost * (vatPercentage / 100)

                    // Add VAT to get the final electricity cost
                    val totalCost = electricityCost + vatAmount

                    Text(
                        text = "Cost of electricity",
                        fontSize = 24.sp,
                        color = Color.Black
                    )

                    // Text field where the user enters electricity consumption
                    OutlinedTextField(
                        label = { Text("Consumption in kWh") },
                        value = consumption,
                        onValueChange = { consumption = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = bluePurple,
                            unfocusedBorderColor = bluePurple,
                            focusedLabelColor = bluePurple,
                            unfocusedLabelColor = bluePurple,
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black
                        )
                    )

                    // Display the current electricity price per kWh
                    Text(
                        text = "Price/€/kWh ${String.format("%.2f", roundedPrice)}",
                        color = Color.Black
                    )

                    // Slider allows the user to adjust the electricity price between 0 and 1 €/kWh
                    Slider(
                        value = price,
                        onValueChange = { price = it },
                        valueRange = 0f..1f,
                        colors = SliderDefaults.colors(
                            thumbColor = bluePurple,
                            activeTrackColor = bluePurple,
                            inactiveTrackColor = Color.LightGray
                        ),

                        // Customize the moving part of the Slider into a round purple thumb
                        thumb = {
                            SliderDefaults.Thumb(
                                interactionSource = remember {
                                    androidx.compose.foundation.interaction.MutableInteractionSource()
                                },
                                thumbSize = DpSize(20.dp, 20.dp),
                                colors = SliderDefaults.colors(
                                    thumbColor = bluePurple
                                )
                            )
                        },

                        // Customize the Slider track to make the line thinner
                        track = { sliderState ->
                            SliderDefaults.Track(
                                sliderState = sliderState,
                                modifier = Modifier.height(3.dp),
                                colors = SliderDefaults.colors(
                                    thumbColor = bluePurple,
                                    activeTrackColor = bluePurple,
                                    inactiveTrackColor = Color.LightGray
                                )
                            )
                        }
                    )

                    // Checkbox lets the user choose the reduced VAT rate of 10%
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = reducedVat,
                            onCheckedChange = {
                                reducedVat = it

                                // Update the VAT percentage depending on checkbox selection
                                if (reducedVat) {
                                    vatPercentage = 10f
                                } else {
                                    vatPercentage = 24f
                                }
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = bluePurple,
                                checkmarkColor = Color.White
                            )
                        )

                        Text(
                            text = "VAT 10%",
                            color = Color.Black
                        )
                    }

                    // Surface displays the final electricity cost rounded to nearest int in a colored box
                    Surface(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(16.dp),
                        shadowElevation = 4.dp,
                        color = bluePurple
                    ) {
                        Text(
                            text = "${totalCost.roundToInt()} €",
                            modifier = Modifier.padding(16.dp),
                            fontSize = 20.sp,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

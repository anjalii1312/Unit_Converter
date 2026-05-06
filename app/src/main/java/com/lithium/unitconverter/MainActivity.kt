package com.lithium.unitconverter

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.lithium.unitconverter.ui.theme.UnitConverterTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Surface(modifier = Modifier.fillMaxSize(),
                    color = Color(0xfff3fff6)
                 ) {
                    UnitConverter()
                }
            }
        }
    }
}


@Composable
fun UnitConverter() {

    var inputValue by remember { mutableStateOf("") }//input value
    var outputValue by remember { mutableStateOf("") }
    var inputUnit by remember { mutableStateOf("Meters") }//default unit
    var outputUnit by remember { mutableStateOf("Meters") }
    var iExpanded by remember { mutableStateOf(false) }//input dropdown menu to be true/false
    var oExpanded by remember { mutableStateOf(false) }//output dropdown menu
    val conversionFactor = remember { mutableStateOf(1.00) }
    val oconversionFactor = remember { mutableStateOf(1.00) }
    
    
    fun convertUnits(){
        //u can put functions inside a composable
        val inputValueDouble = inputValue.toDoubleOrNull() ?: 0.0  //?: elvis operator
        val result = (((inputValueDouble * conversionFactor.value*100.0) / oconversionFactor.value)).roundToInt()/100.0
        //val result = (inputValueDouble * conversionFactor.value / oconversionFactor.value)
        //val roundedResult = (result * 100).roundToInt() / 100.0
        outputValue = result.toString()
    }


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        //Here all the UI elements will be stacked below each other
        Text("Unit Converter",color = Color(0xff214229), style = MaterialTheme.typography.headlineSmall , modifier = Modifier.padding(10.dp))
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = inputValue,
            onValueChange ={
                inputValue = it
                convertUnits()
                //'it' value is of type string in OutlinedTextField
                //bcos of this we are able to see the text in the textbox
                //what should happen when value of outlined text field change
                },
            //label takes a composable
            label = {Text("Enter value")})
        Spacer(modifier = Modifier.height(16.dp))
        Row{
            //input box
            Box{
                    //input Button
                    Button(onClick = {iExpanded = true},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4D7A58),
                            contentColor = Color.White
                        )){
                    Text(inputUnit)
                    Icon(Icons.Default.ArrowDropDown,
                        contentDescription = "Arrow Down")
                    }
                //unless the dropdown menu is closed u cannot enter in the text field u are blocking it
                    DropdownMenu(expanded = iExpanded , onDismissRequest = { iExpanded = false}) {
                        DropdownMenuItem(text ={Text("Centimeters")},
                            onClick = {
                                iExpanded = false
                                inputUnit = "Centimeters"
                                conversionFactor.value = 0.01
                                convertUnits()
                            })
                        DropdownMenuItem(text ={Text("Meters")}, onClick = {
                            iExpanded = false
                            inputUnit = "Meters"
                            conversionFactor.value = 1.0
                            convertUnits()

                        })
                        DropdownMenuItem(text ={Text("Feet")}, onClick = {
                            iExpanded = false
                            inputUnit = "Feet"
                            conversionFactor.value = 0.3048
                            convertUnits()
                        })
                        DropdownMenuItem(text ={Text("Milimeters")}, onClick = {
                            iExpanded = false
                            inputUnit = "Milimeters"
                            conversionFactor.value = 0.001
                            convertUnits()
                        })
                }
            }
            Spacer(modifier = Modifier.width(30.dp))
            //output box
            Box {
                //output button
                Button(onClick = { oExpanded = true},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4D7A58),
                        contentColor = Color.White
                    )
                    ) {
                    Text(outputUnit)
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = "Arrow Down"
                    )
                }
                DropdownMenu(expanded = oExpanded, onDismissRequest = {oExpanded = false}) {
                    DropdownMenuItem(text = { Text("Centimeters") }, onClick = {
                        oExpanded = false
                        outputUnit = "Centimeters"
                        oconversionFactor.value = 0.01
                        convertUnits()

                    })
                    DropdownMenuItem(text = { Text("Meters") }, onClick = {
                        oExpanded = false
                        outputUnit = "Meters"
                        oconversionFactor.value = 1.00
                        convertUnits()
                    })
                    DropdownMenuItem(text = { Text("Feet") }, onClick = {
                        oExpanded = false
                        outputUnit = "Feet"
                        oconversionFactor.value = 0.3048
                        convertUnits()
                    })
                    DropdownMenuItem(text = { Text("Milimeters") }, onClick = {
                        oExpanded = false
                        outputUnit ="Milimeters"
                        oconversionFactor.value = 0.001
                        convertUnits()
                    })
                }
            }
            //here all the ui elements will be stacked next to each other
        }
        Spacer(modifier = Modifier.height(16.dp))
        //Result text
        Text("Result: ${outputValue} ${outputUnit}",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xff214229)
            )
    }
}




@Preview(showBackground = true)
@Composable
fun UnitConverterPreview(){
    UnitConverterTheme() {
        UnitConverter()
    }
}

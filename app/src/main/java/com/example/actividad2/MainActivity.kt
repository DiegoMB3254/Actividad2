package com.example.actividad2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.material3.ExperimentalMaterial3Api

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ImcScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImcScreen() {

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var nombre by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var estatura by remember { mutableStateOf("") }

    var imcResultado by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CalculadoraIMC") }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            BotonCalcularImc {
                val pesoDouble = peso.toDoubleOrNull()
                val estaturaDouble = estatura.toDoubleOrNull()

                if (pesoDouble != null && estaturaDouble != null && estaturaDouble > 0) {

                    val imc = pesoDouble / (estaturaDouble * estaturaDouble)
                    imcResultado = String.format("%.2f", imc)

                    categoria = when {
                        imc < 18.5 -> "Bajo peso"
                        imc < 25 -> "Normal"
                        imc < 30 -> "Sobrepeso"
                        else -> "Obesidad"
                    }

                    scope.launch {
                        snackbarHostState.showSnackbar("Cálculo realizado correctamente")
                    }

                } else {
                    scope.launch {
                        snackbarHostState.showSnackbar("Ingrese datos válidos")
                    }
                }
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            FormularioImc(
                nombre,
                peso,
                estatura,
                { nombre = it },
                { peso = it },
                { estatura = it }
            )

            Spacer(modifier = Modifier.height(24.dp))

            ResultadoImc(nombre, imcResultado, categoria)
        }
    }
}

@Composable
fun FormularioImc(
    nombre: String,
    peso: String,
    estatura: String,
    onNombreChange: (String) -> Unit,
    onPesoChange: (String) -> Unit,
    onEstaturaChange: (String) -> Unit
) {
    Column {

        OutlinedTextField(
            value = nombre,
            onValueChange = onNombreChange,
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = onPesoChange,
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = estatura,
            onValueChange = onEstaturaChange,
            label = { Text("Estatura (m)") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ResultadoImc(
    nombre: String,
    imc: String,
    categoria: String
) {
    Column {
        Text("Actividad: Aplicación \"Calculadora de IMC\"")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Nombre: $nombre")
        Text("IMC: $imc")
        Text("Categoría: $categoria")
    }
}

@Composable
fun BotonCalcularImc(
    onClick: () -> Unit
) {
    FloatingActionButton(onClick = onClick) {
        Text("Calcular")
    }
}
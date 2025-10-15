package edu.ulsa.anagrama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.ulsa.anagrama.ui.theme.AnagramaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AnagramaTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AnagramCheckerUI()
                }
            }
        }
    }
}

@Composable
fun AnagramCheckerUI() {
    var palabra1 by remember { mutableStateOf("") }
    var palabra2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Verificador de Anagramas", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = palabra1,
            onValueChange = { palabra1 = it },
            label = { Text("Primera palabra") },
            singleLine = true
        )

        OutlinedTextField(
            value = palabra2,
            onValueChange = { palabra2 = it },
            label = { Text("Segunda palabra") },
            singleLine = true
        )

        Button(onClick = {
            resultado = "Aqui debe decir si es anagrama o no"
        }) {
            Text("Verificar")
        }

        resultado?.let {
            Text(text = it, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

fun sonAnagramas(palabra1: String, palabra2: String): Boolean {
    return palabra1.lowercase().toCharArray().sorted() ==
            palabra2.lowercase().toCharArray().sorted()
}

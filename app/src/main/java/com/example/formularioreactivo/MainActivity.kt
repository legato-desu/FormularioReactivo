package com.example.formularioreactivo

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FormularioPantalla()
                }
            }
        }
    }
}

@Composable
fun FormularioPantalla() {
    val contexto = LocalContext.current

    // 1. Estados reactivos para los campos de texto
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    // 2. Expresiones Regulares (Regex) para validación
    val regexCorreo = Patterns.EMAIL_ADDRESS.toRegex()
    val regexTelefono = "^\\+?[0-9]{10,13}$".toRegex() // Permite + opcional y entre 10 y 13 dígitos
    val regexContrasena = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$".toRegex() // Mínimo 8 caracteres, 1 letra y 1 número

    // 3. Estados de validación reactiva (se calculan automáticamente al cambiar el texto)
    val esCorreoValido = correo.isEmpty() || regexCorreo.matches(correo)
    val esTelefonoValido = telefono.isEmpty() || regexTelefono.matches(telefono)
    val esContrasenaValida = contrasena.isEmpty() || regexContrasena.matches(contrasena)

    // El botón se activa solo si todos los campos están llenos y son válidos
    val esFormularioValido = correo.isNotEmpty() && telefono.isNotEmpty() && contrasena.isNotEmpty() &&
            regexCorreo.matches(correo) && regexTelefono.matches(telefono) && regexContrasena.matches(contrasena)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Formulario Reactivo",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Campo de Correo Electrónico
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo Electrónico") },
            isError = !esCorreoValido,
            supportingText = {
                if (!esCorreoValido) {
                    Text("Formato de correo inválido", color = MaterialTheme.colorScheme.error)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de Teléfono
        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono") },
            isError = !esTelefonoValido,
            supportingText = {
                if (!esTelefonoValido) {
                    Text("Debe tener entre 10 y 13 números", color = MaterialTheme.colorScheme.error)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de Contraseña
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            isError = !esContrasenaValida,
            supportingText = {
                if (!esContrasenaValida) {
                    Text("Mínimo 8 caracteres, letras y números", color = MaterialTheme.colorScheme.error)
                }
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Botón de Envío (Reactivo al estado general del formulario)
        Button(
            onClick = {
                Toast.makeText(contexto, "¡Formulario enviado con éxito!", Toast.LENGTH_LONG).show()
            },
            enabled = esFormularioValido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
        }
    }
}

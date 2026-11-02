package udg.cuvalles.app.myregistro

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Registro(navController: NavController) {
    var id by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro de producto") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFD3D3D3)
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("ID", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = id,
                    onValueChange = { id = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFE0E0E0),
                        focusedContainerColor = Color(0xFFE0E0E0),
                        unfocusedBorderColor = Color.Transparent
                    )
                )

                Text("Nombre", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFE0E0E0),
                        focusedContainerColor = Color(0xFFE0E0E0),
                        unfocusedBorderColor = Color.Transparent
                    )
                )

                Text("Precio", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFE0E0E0),
                        focusedContainerColor = Color(0xFFE0E0E0),
                        unfocusedBorderColor = Color.Transparent
                    )
                )
            }

            Button(
                onClick = {
                    if (id.isNotBlank() && nombre.isNotBlank() && precio.isNotBlank()) {
                        Toast.makeText(context, "Guardado: $nombre", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    } else {
                        Toast.makeText(context, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD3D3D3))
            ) {
                Text("Registrar", color = Color.Black)
            }
        }
    }
}
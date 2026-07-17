package com.example.practicaherramientas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaherramientas.theme.MiBibliotecaTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // El tema personalizado que maneja automáticamente Claro/Oscuro
            MiBibliotecaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaBiblioteca()
                }
            }
        }
    }
}

@Composable
fun PantallaBiblioteca() {
    // Estado que guarda la lista de libros dinámicamente
    var listaLibros by remember { mutableStateOf(listOf<Libro>()) }

    // Estados para controlar lo que el usuario escribe en el formulario
    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Registro de Libros",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // --- FORMULARIO DE INGRESO ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = autor,
                    onValueChange = { autor = it },
                    label = { Text("Autor") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = anio,
                        onValueChange = { anio = it },
                        label = { Text("Año") },
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = genero,
                        onValueChange = { genero = it },
                        label = { Text("Género") },
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = isbn,
                    onValueChange = { isbn = it },
                    label = { Text("ISBN") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        // Validación simple: que no estén vacíos los campos principales
                        if (titulo.isNotBlank() && autor.isNotBlank()) {
                            val nuevoLibro = Libro(
                                titulo = titulo,
                                autor = autor,
                                anio = anio,
                                genero = genero,
                                isbn = isbn
                            )
                            // Agregamos el nuevo libro a la lista
                            listaLibros = listaLibros + nuevoLibro

                            // Limpiamos los campos del formulario
                            titulo = ""
                            autor = ""
                            anio = ""
                            genero = ""
                            isbn = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Registrar Libro")
                }
            }
        }

        Text(
            text = "Libros Registrados",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.secondary
        )

        // --- LISTA DE LIBROS (LazyColumn) ---
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listaLibros, key = { it.id }) { libro ->
                ItemLibro(
                    libro = libro,
                    onEliminarClick = {
                        // Filtramos la lista para quitar el libro seleccionado
                        listaLibros = listaLibros.filter { it.id != libro.id }
                    }
                )
            }
        }
    }
}

@Composable
fun ItemLibro(libro: Libro, onEliminarClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 1. Título destacado arriba
            Text(
                text = libro.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // 2. LazyRow con los demás datos del libro
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item { EtiquetaDato(prefijo = "Autor", valor = libro.autor) }
                item { EtiquetaDato(prefijo = "Año", valor = libro.anio) }
                item { EtiquetaDato(prefijo = "Género", valor = libro.genero) }
                item { EtiquetaDato(prefijo = "ISBN", valor = libro.isbn) }
            }

            // 3. Botón de eliminación en la parte inferior del ítem
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                TextButton(
                    onClick = onEliminarClick,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Eliminar")
                }
            }
        }
    }
}

@Composable
fun EtiquetaDato(prefijo: String, valor: String) {
    // Un pequeño contenedor estético para cada dato dentro del LazyRow
    Box(
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$prefijo: $valor",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
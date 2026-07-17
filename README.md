📚 Aplicación Android de Registro de Libros
Una aplicación móvil moderna desarrollada en Android utilizando Kotlin y Jetpack Compose para la gestión y registro de libros en una biblioteca personal o pública.

🚀 Requisitos Funcionales Implementados
Formulario de Registro: Permite ingresar de forma ágil el Título, Autor, Año de publicación, Género e ISBN del libro.

- Visualización Optimizada (Lazy Components):

- Se utiliza un LazyColumn para desplegar la lista vertical de los libros registrados.

- Cada tarjeta de libro incluye el título destacado en la parte superior y un LazyRow para organizar horizontalmente los metadatos (autor, año, género, ISBN) de manera responsiva.

- Gestión de la Lista: Cada ítem cuenta con un botón "Eliminar" funcional que remueve el libro seleccionado actualizando la interfaz al instante.

- Soporte de Tema (Material Design): Implementación completa de un tema personalizado adaptativo que soporta automáticamente el Modo Claro (Light Theme) y el Modo Oscuro (Dark Theme) del sistema operativo.

🗂️ Estructura del Proyecto
El código fuente está organizado de manera limpia y modular en los siguientes componentes clave dentro del paquete principal:

* 📄 Libro.kt: Contiene la clase de datos (data class) que define el modelo del objeto Libro con un identificador único (UUID) para asegurar una eliminación precisa.

* 📄 Theme.kt: Define la extensión del tema de Material Design (MiBibliotecaTheme) especificando las paletas de colores exclusivas para el modo claro (tonos basados en Material Builder) y oscuro.

* 📄 MainActivity.kt: Es el motor principal de la interfaz de usuario. Contiene las funciones compositivas (@Composable) para el formulario de entrada de datos, el manejo de estados mutables (remember { mutableStateOf }), la lógica de filtrado para eliminar elementos y las vistas de listas dinámicas.
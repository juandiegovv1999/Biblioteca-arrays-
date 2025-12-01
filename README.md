# 📚 Sistema de Préstamos de Biblioteca (Java)

Aplicación de consola desarrollada en Java que permite gestionar libros y usuarios dentro de una biblioteca pequeña.  
El sistema permite registrar libros y miembros, prestar y devolver libros, y consultar información relevante mediante un menú interactivo.

Para el almacenamiento interno, el proyecto utiliza **arreglos (arrays) en lugar de colecciones**.  
Esto se hizo con el propósito de reforzar el uso de estructuras básicas de Java, control de índices, validaciones manuales y manejo explícito de límites, lo cual forma parte esencial de la formación en fundamentos de programación.

Este proyecto fue desarrollado para practicar Programación Orientada a Objetos (POO), manejo de excepciones, encapsulación y diseño básico de sistemas siguiendo buenas prácticas de Java.

---

## 🚀 Características Principales

- Registrar libros con título, autor y estado (disponible o prestado).
- Registrar usuarios de la biblioteca.
- Prestar libros a un usuario con validaciones completas.
- Devolver libros prestados.
- Consultar información detallada de libros y usuarios.
- Manejo de errores mediante excepciones personalizadas y validaciones internas.
- Límite máximo de libros por usuario.
- Límite de capacidad para la biblioteca.
- Implementación controlada usando **arreglos (arrays)**.

---

## 🛠 Tecnologías Utilizadas

- **Java 17+**
- Programación Orientada a Objetos (POO)
- Manejo de excepciones (checked y unchecked)
- Excepciones personalizadas
- Arreglos (arrays) como estructura principal de almacenamiento
- Entrada por consola con `Scanner`

---

## 📁 Estructura del Proyecto

/src
├── Biblioteca.java
├── Libro.java
├── Usuario.java
├── ElementoNoEncontrado.java
└── Main.java

---

## 🧠 Diseño del Sistema (POO)

El proyecto está organizado bajo principios básicos de Programación Orientada a Objetos.  
Cada clase cumple una función específica dentro de la lógica de la biblioteca.

### 📘 Clase `Libro`
Representa un libro dentro de la biblioteca.

Atributos principales:
- `titulo`
- `autor`
- `estado` (disponible o prestado)

Responsabilidades:
- Almacenar la información del libro
- Indicar si está disponible o no
- Cambiar su estado cuando se presta o devuelve

---

### 👤 Clase `Usuario`
Representa a un miembro de la biblioteca.

Atributos principales:
- `id`
- `nombre`
- `libros[]` (arreglo interno con los libros prestados)
- `cantidadLibros`
- `MAXIMO_LIBROS_USUARIO` (límite por usuario)

Responsabilidades:
- Gestionar los libros prestados por el usuario
- Verificar si puede prestar más libros
- Registrar y devolver libros correctamente

---

### 🏛 Clase `Biblioteca`
Es el núcleo del sistema y coordina todas las operaciones.

Atributos principales:
- `nombre`
- `librosBiblioteca[]`
- `usuarios[]`
- `LIMITE_LIBROS`
- `LIMITE_USUARIOS`
- Contadores internos de libros y usuarios

Responsabilidades:
- Registrar libros y usuarios dentro de la biblioteca
- Buscar libros y usuarios
- Ejecutar operaciones de préstamo y devolución
- Validar reglas del negocio
- Lanzar excepciones personalizadas ante errores

---

### ⚠️ Excepción `ElementoNoEncontrado`
Excepción personalizada utilizada cuando:

- El libro buscado no existe
- El usuario buscado no está registrado

---

### 🖥 Clase `Main`
Implementa el menú interactivo que permite al usuario final operar la biblioteca desde la consola.

---

## ⚠️ Manejo de Excepciones y Reglas de Negocio

El sistema implementa validaciones estrictas y un manejo de excepciones seguro para evitar estados inválidos:

### ✔ Validación de parámetros
- Títulos, autores e IDs no pueden ser nulos o vacíos.
- No se permite registrar entidades sin información válida.
- No se puede prestar ni devolver libros sin especificar correctamente los datos.

### ✔ Excepción personalizada: `ElementoNoEncontrado`
Usada cuando no se encuentra un libro o usuario solicitado.

### ✔ Reglas principales
- Un libro solo puede prestarse si está disponible.
- Un usuario no puede superar su límite máximo de libros.
- Un libro solo puede devolverse si está prestado.
- No se permite operar con usuarios o libros inexistentes.

---

## ⚙️ Cómo Compilar y Ejecutar

### 📌 Compilar:

```bash
javac src/*.java

### 📌 Ejecutar:

java -cp src Main

### 🔮 Mejoras Futuras

- Reemplazar arreglos por ArrayList u otras colecciones.

- Agregar un campo de identificación único por libro.

- Persistencia de datos en archivos o base de datos.

- Implementar historial de préstamos por usuario.

- Crear una interfaz gráfica (Swing o JavaFX).

- Refactorizar el menú hacia una clase independiente.

- Migrar el proyecto a una API REST con Spring Boot.

### ✨ Autor

Proyecto desarrollado por Juan Diego Villamizar Vera
Como práctica de Programación Orientada a Objetos y manejo de excepciones en Java.

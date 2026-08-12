# BibliotecaPOOFinal

Proyecto final de Programación Orientada a Objetos desarrollado con Java,
Maven, Swing, arquitectura MVC y MySQL.

Autor: José David Hernández Aranzales

## Requisitos

- Apache NetBeans 30.
- JDK 26.
- MySQL Server 8.0 o superior.
- Maven, incluido en NetBeans.

El proyecto utiliza el conector oficial MySQL Connector/J mediante Maven, por
lo que NetBeans descarga la dependencia automáticamente.

## Preparación de la base de datos

1. Abrir MySQL Workbench.
2. Abrir `database/biblioteca_poo.sql`.
3. Ejecutar el script completo.
4. Abrir `src/main/resources/database.properties`.
5. Escribir el usuario y contraseña reales de MySQL.

Configuración incluida:

```properties
db.url=jdbc:mysql://localhost:3306/biblioteca_poo?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Mexico_City
db.user=root
db.password=
```

Si `root` tiene contraseña, debe escribirse después de `db.password=`.

## Cómo abrir y ejecutar

1. Descomprimir `BibliotecaPOOFinal.zip`.
2. Abrir Apache NetBeans 30.
3. Seleccionar **File > Open Project**.
4. Elegir la carpeta `BibliotecaPOOFinal`.
5. Esperar a que Maven descargue MySQL Connector/J.
6. Verificar JDK 26 en **Tools > Java Platforms**.
7. Ejecutar el proyecto con **Run Project**.
8. Presionar **Probar conexión** en la ventana.

La clase principal ya está configurada como `pkg_main.Main`.

## Funciones

### Materiales

- Registrar libros y revistas.
- Consultar el catálogo completo.
- Seleccionar un registro desde la tabla.
- Actualizar sus datos.
- Eliminar materiales sin historial de préstamos.

### Usuarios

- Registrar usuarios.
- Consultar usuarios.
- Actualizar sus datos.
- Eliminar usuarios sin historial de préstamos.

### Préstamos

- Registrar préstamos por ID de usuario y material.
- Descontar automáticamente una existencia.
- Calcular la fecha límite según el tipo de material.
- Registrar devoluciones y recuperar la existencia.
- Consultar el historial completo.
- Analizar errores en un registro visible.

## Datos iniciales

Usuarios: IDs `1`, `2` y `3`.

Materiales: IDs `101` a `105`.

El libro con ID `102` tiene una existencia, por lo que sirve para demostrar
`SinExistenciasException`:

1. Prestar el material 102 al usuario 1.
2. Intentar prestarlo al usuario 2.
3. El segundo préstamo será rechazado mediante `throw`.

Para demostrar una devolución inválida:

1. Escribir usuario 3 y material 102.
2. Presionar **Registrar devolución** sin que esa combinación tenga un préstamo.
3. Se generará `PrestamoNoEncontradoException`.

## Estructura

```text
src/main/java/
├── pkg_main/
│   └── Main.java
├── pkg_controlador/
│   └── BibliotecaControlador.java
├── pkg_modelo/
│   ├── MaterialBiblioteca.java
│   ├── Libro.java
│   ├── Revista.java
│   ├── Usuario.java
│   ├── Prestamo.java
│   ├── ReglasPrestamo.java
│   └── BibliotecaServicio.java
├── pkg_vista/
│   ├── BibliotecaVista.java
│   └── BibliotecaVista.form
├── pkg_dao/
│   ├── MaterialDAO.java
│   ├── UsuarioDAO.java
│   └── PrestamoDAO.java
├── pkg_conexion/
│   └── ConexionBD.java
└── pkg_excepciones/
    ├── ValidacionException.java
    ├── SinExistenciasException.java
    ├── PrestamoDuplicadoException.java
    ├── PrestamoNoEncontradoException.java
    ├── EntidadNoEncontradaException.java
    └── OperacionNoPermitidaException.java
```

## Evidencias solicitadas

La explicación de cada requisito se encuentra en
`documentacion/EXPLICACION_POO.md`.

Los casos que deben probarse se encuentran en
`documentacion/CASOS_PRUEBA.md`.

La configuración y evidencia de GitHub se explica en
`documentacion/GUIA_GITHUB.md`.

# Explicación de los requisitos de POO

## Abstracción

`MaterialBiblioteca` es una clase abstracta. Reúne los datos comunes de todo
material: ID, título, autor, año, existencias, código y detalle. No se crean
objetos directamente de esta clase; se crean libros o revistas.

Define tres métodos abstractos:

- `getTipo()`
- `getDiasPrestamo()`
- `getNombreDetalle()`

## Herencia

`Libro` y `Revista` utilizan `extends MaterialBiblioteca`. Ambas clases heredan
atributos y métodos comunes, pero conservan características particulares.

## Polimorfismo

El controlador maneja una lista de referencias `MaterialBiblioteca`. Al llamar
`getTipo()` o `getDiasPrestamo()`, Java decide qué implementación ejecutar:

- Libro: 14 días de préstamo.
- Revista: 7 días de préstamo.

La fecha límite se calcula en `PrestamoDAO` sin preguntar manualmente si el
objeto es libro o revista:

```java
fecha.plusDays(material.getDiasPrestamo())
```

## Encapsulamiento

Los atributos de las entidades son privados. El acceso se realiza mediante
métodos `get` y `set`, lo que protege el estado interno de los objetos.

## MVC

- **Modelo:** entidades, reglas de negocio, servicio y DAO.
- **Vista:** `BibliotecaVista`, construida con Swing y JFrame.
- **Controlador:** recibe los eventos de los botones, llama al modelo y
  actualiza la vista.
- **Main:** crea los objetos y conecta las capas.

## CRUD con MySQL

`MaterialDAO` y `UsuarioDAO` contienen las cuatro operaciones:

| Operación | SQL |
|---|---|
| Registrar | `INSERT` |
| Consultar | `SELECT` |
| Actualizar | `UPDATE` |
| Eliminar | `DELETE` |

Todos los valores del usuario se envían mediante `PreparedStatement`.

`PrestamoDAO` utiliza transacciones para que el préstamo y el cambio de
existencias se confirmen juntos. Si algo falla, ejecuta `rollback()`.

## Excepciones

`ReglasPrestamo` utiliza `throw` para producir errores de negocio:

```java
if (!material.estaDisponible()) {
    throw new SinExistenciasException(
        "No hay existencias disponibles"
    );
}
```

Los métodos declaran las excepciones mediante `throws`. El controlador las
captura mediante bloques `try-catch`. Los bloques `finally` recargan las tablas
aunque la operación termine correctamente o con error.

Excepciones personalizadas:

- `SinExistenciasException`
- `PrestamoDuplicadoException`
- `PrestamoNoEncontradoException`
- `ValidacionException`
- `EntidadNoEncontradaException`
- `OperacionNoPermitidaException`

## Regla para eliminaciones

Un usuario o material con historial de préstamos no puede eliminarse. Esta
regla mantiene la integridad de la información y produce
`OperacionNoPermitidaException`.

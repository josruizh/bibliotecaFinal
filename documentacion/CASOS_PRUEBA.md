# Casos de prueba

Ejecutar primero `database/biblioteca_poo.sql` y comprobar que el indicador de
la ventana muestre **Base de datos: conectada**.

| Número | Prueba | Datos | Resultado esperado |
|---:|---|---|---|
| 1 | Registrar libro | Datos válidos y código nuevo | Aparece en la tabla y recibe ID. |
| 2 | Consultar materiales | Abrir pestaña Materiales | Se muestran libros y revistas. |
| 3 | Actualizar material | Seleccionar fila, modificar título | El cambio permanece en MySQL. |
| 4 | Eliminar material | Crear uno nuevo sin préstamos y eliminarlo | Se elimina correctamente. |
| 5 | Registrar usuario | Correo nuevo y teléfono válido | Aparece en la tabla. |
| 6 | Actualizar usuario | Seleccionar y cambiar teléfono | El cambio permanece en MySQL. |
| 7 | Eliminar usuario | Usuario sin préstamos | Se elimina correctamente. |
| 8 | Préstamo válido | Usuario 1, material 102 | Se crea préstamo y existencias bajan a 0. |
| 9 | Sin existencias | Usuario 2, material 102 después del caso 8 | Se captura `SinExistenciasException`. |
| 10 | Préstamo duplicado | Prestar dos veces el mismo material al mismo usuario | Se captura `PrestamoDuplicadoException`. |
| 11 | Devolución válida | Misma combinación de un préstamo activo | Estado DEVUELTO y existencia aumenta. |
| 12 | Devolución inválida | Usuario y material sin préstamo activo | Se captura `PrestamoNoEncontradoException`. |
| 13 | Entrada inválida | Letras en los IDs | Se captura `NumberFormatException`. |
| 14 | Correo repetido | Registrar un correo existente | Se captura el error SQL de integridad. |
| 15 | Eliminar con historial | Material o usuario que ya tuvo préstamo | Se captura `OperacionNoPermitidaException`. |

## Verificación directa en MySQL

```sql
USE biblioteca_poo;

SELECT * FROM material ORDER BY id_material;
SELECT * FROM usuario ORDER BY id_usuario;
SELECT * FROM prestamo ORDER BY id_prestamo DESC;
```

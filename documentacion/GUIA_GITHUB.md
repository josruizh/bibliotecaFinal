# Guía para GitHub y evidencia de commits

## Crear el repositorio

Desde la terminal abierta en la carpeta del proyecto:

```bash
git init
git add .
git commit -m "Crear estructura Maven y arquitectura MVC"
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

## Commits sugeridos

Cada commit debe representar trabajo real. Un historial claro podría ser:

```text
Crear entidades y aplicar encapsulamiento
Agregar herencia y polimorfismo de materiales
Configurar conexión JDBC con MySQL
Implementar CRUD de materiales
Implementar CRUD de usuarios
Agregar préstamos, devoluciones y excepciones
Construir interfaz Swing y controlador MVC
Agregar documentación y casos de prueba
```

## Evidencia colaborativa

La actividad solicita equipos de tres a cinco integrantes y commits de cada
persona. Si el profesor autorizó realizar el proyecto individualmente, conviene
guardar esa autorización y mostrar el historial propio. Si no existe esa
autorización, deben agregarse colaboradores reales; no deben fabricarse nombres,
cuentas ni commits.

## Capturas recomendadas

1. Página principal del repositorio con el nombre del proyecto.
2. Sección **Insights > Contributors**.
3. Historial de commits con autor, mensaje y fecha.
4. Una captura de los cambios realizados en cada commit importante.
5. Aplicación ejecutándose y conectada a MySQL.

Para consultar el historial local:

```bash
git log --oneline --decorate --all
```

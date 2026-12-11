# Walkthrough - Implementación de Etapas 5 a 10 de Librix

Se ha completado la implementación de todas las etapas requeridas para la aplicación **Librix**:

## Resumen de Cambios Realizados

### 1. Etapa 5: Registro de Libros (CREATE)
- **[AgregarFragment.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/AgregarFragment.kt)**: Validación de campos obligatorios (ISBN, Título, Autor, Género, Descripción) y verificación de duplicados de ISBN mediante `BibliotecaDbHelper`. Inserción en SQLite y navegación automática al catálogo.

### 2. Etapa 6: Visualización de Libros (READ)
- **[Libro.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/Libro.kt)**: Estructura de datos del libro.
- **[BibliotecaDBHelper.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/BibliotecaDBHelper.kt)**: Consultas SQLite para lectura (`obtenerLibros`, `obtenerLibroPorIsbn`).
- **[LibroAdapter.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/LibroAdapter.kt)** y **[LibrosFragment.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/LibrosFragment.kt)**: Adaptador para `RecyclerView` que muestra los libros en tarjetas (`item_libro.xml`).

### 3. Etapa 7: Edición de Libros (UPDATE)
- **[EditarFragment.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/EditarFragment.kt)**: Carga los datos del libro seleccionado a partir del ISBN, deshabilita la edición del ISBN (clave primaria) y actualiza los cambios en la base de datos.

### 4. Etapa 8: Eliminación de Libros (DELETE)
- **[LibrosFragment.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/LibrosFragment.kt)**: Integración del botón de eliminar en cada tarjeta de libro, con ejecución inmediata de `eliminarLibro` y actualización dinámica de la lista en pantalla.

### 5. Etapa 9: Búsqueda y Ordenamiento A-Z / Z-A
- **[LibrosFragment.kt](file:///C:/Users/devani/Documents/Librix/app/src/main/java/com/example/librix/LibrosFragment.kt)**:
  - **Búsqueda en tiempo real**: `TextWatcher` en el campo de búsqueda (`etBuscar`) para filtrar por título o autor.
  - **Ordenamiento alfabético**: Botón `btnOrdenAZ` que alterna dinámicamente entre orden ascendente (A-Z) y descendente (Z-A).

---

## Puntos de Prueba y Errores Comunes (Etapa 10)

1. **Campos vacíos al registrar/actualizar**: Asegurarse de rellenar todos los campos antes de guardar.
2. **Duplicidad de ISBN**: El sistema previene registrar dos libros con el mismo ISBN.
3. **Persistencia SQLite**: Al cerrar y reabrir la app, los datos persisten en `biblioteca.db`.
4. **Actualización de UI**: Después de eliminar o editar un libro, el adaptador refresca automáticamente el RecyclerView.

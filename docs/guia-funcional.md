# Guia funcional

Esta guia describe el comportamiento visible de la app y las reglas de negocio actuales.

## Contexto del laboratorio

Este laboratorio implementa el catalogo usando Hilt para inyeccion de dependencias. La funcionalidad visible para el usuario se mantiene simple, pero internamente los ViewModels reciben sus repositorios desde el contenedor de Hilt en lugar de crearlos manualmente.

Piezas principales del laboratorio:

- `TechStoreApplication` con `@HiltAndroidApp`.
- `MainActivity` con `@AndroidEntryPoint`.
- `ProductViewModel` y `CategoryViewModel` con `@HiltViewModel`.
- `AppModule` con bindings para los repositorios.
- `AppNavHost` usando `hiltViewModel()`.

## Pantalla principal

La app inicia en `HomeScreen`, que muestra la marca TechStore Catalog y dos accesos principales:

- Productos
- Categorias

Cada acceso navega al modulo correspondiente.

## Gestion de productos

La pantalla de productos permite:

- Ver el listado actual.
- Buscar por nombre o descripcion.
- Filtrar por categoria con chips horizontales.
- Crear un producto desde el boton flotante.
- Editar un producto desde su tarjeta.
- Eliminar un producto desde su tarjeta.

### Busqueda y filtros

La busqueda se aplica contra:

- `Product.nombre`
- `Product.descripcion`

El filtro por categoria se aplica mediante `Product.categoriaId`. Si no hay categoria seleccionada, se muestran todos los productos que coincidan con la busqueda.

### Crear producto

Campos del formulario:

- Nombre
- Precio
- Descripcion
- URL de imagen
- Categoria

Validaciones:

- El nombre es obligatorio.
- El precio debe ser numerico y mayor a 0.
- La categoria es obligatoria.

Si la creacion es exitosa:

- Se genera un ID con prefijo `prod_`.
- Se agrega el producto a la lista en memoria.
- Se muestra un mensaje de confirmacion.
- La app vuelve a la pantalla anterior.

### Editar producto

Usa las mismas validaciones que la creacion. El ID original se conserva y se reemplazan los datos del producto en `FakeDataSource.products`.

### Eliminar producto

La eliminacion requiere una pantalla de confirmacion. Si se confirma, el producto se remueve de la lista en memoria y se actualiza el listado.

## Gestion de categorias

La pantalla de categorias permite:

- Ver el listado actual.
- Ver cuantos productos pertenecen a cada categoria.
- Crear una categoria desde el boton flotante.
- Editar una categoria desde su tarjeta.
- Eliminar una categoria desde su tarjeta.

### Crear categoria

Campos del formulario:

- Nombre
- Descripcion
- Icono

Validaciones:

- El nombre es obligatorio.
- Si el icono queda vacio, se usa `category` como valor por defecto.

Si la creacion es exitosa:

- Se genera un ID con prefijo `cat_`.
- Se agrega la categoria a la lista en memoria.
- Se muestra un mensaje de confirmacion.
- La app vuelve a la pantalla anterior.

### Editar categoria

Usa las mismas validaciones que la creacion. El ID original se conserva y se reemplazan los datos de la categoria en `FakeDataSource.categories`.

### Eliminar categoria

La eliminacion requiere una pantalla de confirmacion, pero el repositorio aplica una regla extra:

- Si la categoria tiene productos asociados, no se elimina.
- Si no tiene productos asociados, se remueve de la lista en memoria.

El mensaje de error actual para categorias con productos asociados es:

```text
No se puede eliminar: la categoría tiene productos asociados.
```

## Datos iniciales

La app inicia con:

- 5 categorias: Laptops, Monitores, Perifericos, Audio y Almacenamiento.
- 10 productos tecnologicos de ejemplo.

Los datos estan definidos en:

```text
app/src/main/java/com/techstore/catalog/data/datasource/FakeDataSource.kt
```

## Persistencia

Los datos no se guardan en disco. Cualquier producto o categoria creada, editada o eliminada se mantiene solo mientras la app siga ejecutandose en memoria.

## Permisos

El manifest declara permiso de internet:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Este permiso permite cargar imagenes remotas de productos mediante las URLs usadas por la app.

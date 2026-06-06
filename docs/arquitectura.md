# Arquitectura y organizacion

Este documento resume como esta organizada la aplicacion y que responsabilidad tiene cada capa.

## Vision general

La app sigue una organizacion simple por capas:

```text
MainActivity
    └── AppNavHost
        ├── Screens Compose
        │   └── Components Compose
        ├── ProductViewModel / CategoryViewModel
        ├── ProductRepository / CategoryRepository
        └── FakeDataSource
```

No hay base de datos, API externa ni framework de inyeccion de dependencias. Los repositorios se crean manualmente y leen/escriben sobre listas mutables en memoria.

## Entrada de la app

`MainActivity` configura:

- `enableEdgeToEdge()`.
- `TechStoreCatalogTheme(darkTheme = true)`.
- `NavController` con `rememberNavController()`.
- Instancias de `CategoryRepositoryImpl` y `ProductRepositoryImpl`.
- `CategoryViewModel` y `ProductViewModel` mediante `ViewModelProvider.Factory`.
- `AppNavHost`, que conecta navegacion y estado.

## Navegacion

La navegacion vive en `ui/navigation/AppNavHost.kt`.

Rutas principales:

- `home`: pantalla inicial.
- `products`: listado, busqueda y filtro de productos.
- `create_product`: formulario de creacion de producto.
- `edit_product/{productId}`: formulario de edicion de producto.
- `delete_product/{productId}`: confirmacion de eliminacion de producto.
- `categories`: listado de categorias.
- `create_category`: formulario de creacion de categoria.
- `edit_category/{categoryId}`: formulario de edicion de categoria.
- `delete_category/{categoryId}`: confirmacion de eliminacion de categoria.

Los IDs viajan como argumentos de ruta. Las pantallas de edicion y eliminacion consultan el elemento actual desde el ViewModel antes de renderizar.

## Capa de datos

### Modelos

`Product` contiene:

- `id`
- `nombre`
- `precio`
- `descripcion`
- `imagenUrl`
- `categoriaId`

`Category` contiene:

- `id`
- `nombre`
- `descripcion`
- `icono`

### Fuente de datos

`FakeDataSource` expone dos listas mutables:

- `categories`
- `products`

Incluye datos iniciales de ejemplo para laptops, monitores, perifericos, audio y almacenamiento.

### Repositorios

`ProductRepository` define operaciones para:

- Obtener todos los productos.
- Buscar por ID.
- Filtrar por categoria.
- Buscar por texto y categoria.
- Crear, actualizar y eliminar.

`ProductRepositoryImpl` aplica esas operaciones directamente sobre `FakeDataSource.products`.

`CategoryRepository` define operaciones para:

- Obtener todas las categorias.
- Buscar por ID.
- Crear, actualizar y eliminar.
- Validar si una categoria tiene productos asociados.

`CategoryRepositoryImpl` impide eliminar una categoria cuando `FakeDataSource.products` contiene productos con ese `categoriaId`.

## Capa de estado

Los ViewModels exponen estado mediante `StateFlow`.

### ProductViewModel

Mantiene:

- `uiState`: estado de la lista de productos.
- `searchQuery`: texto de busqueda actual.
- `selectedCategoryId`: filtro de categoria actual.
- `snackbarMessage`: mensajes temporales para la UI.

Reglas principales:

- La busqueda compara contra `nombre` y `descripcion`, ignorando mayusculas/minusculas.
- El filtro de categoria se puede combinar con la busqueda.
- Para crear o editar, el nombre no puede estar vacio.
- El precio debe convertirse a `Double` y ser mayor a 0.
- El producto debe tener una categoria seleccionada.
- Los IDs nuevos usan el prefijo `prod_` mas un `UUID`.

### CategoryViewModel

Mantiene:

- `uiState`: estado de la lista de categorias.
- `snackbarMessage`: mensajes temporales para la UI.

Reglas principales:

- Para crear o editar, el nombre no puede estar vacio.
- Si el icono queda vacio, se usa `category`.
- Los IDs nuevos usan el prefijo `cat_` mas un `UUID`.
- Al eliminar, se propaga el error del repositorio si la categoria tiene productos asociados.

## Capa de UI

La UI esta organizada en:

- `ui/screens`: pantallas completas conectadas a navegacion.
- `ui/components`: componentes reutilizables.
- `ui/theme`: tema, colores y tipografia.
- `ui/navigation`: rutas y host de navegacion.

Pantallas relevantes:

- `HomeScreen`: hero de TechStore y accesos a productos/categorias.
- `ProductsScreen`: busqueda, chips de filtro, listado y FAB de creacion.
- `CategoriesScreen`: listado, conteo de productos por categoria y FAB de creacion.
- `CreateProductScreen` / `EditProductScreen`: formularios de producto.
- `DeleteProductScreen`: confirmacion de eliminacion.
- `CreateCategoryScreen` / `EditCategoryScreen`: formularios de categoria.
- `DeleteCategoryScreen`: confirmacion de eliminacion.

Componentes reutilizables:

- `AppTopBar`
- `AppButton`
- `OutlinedAppButton`
- `LoadingView`
- `EmptyState`
- `ErrorView`
- `AppSearchBar`
- `ProductCard`
- `CategoryCard`
- `ProductFormContent`
- `CategoryFormContent`

## Consideraciones para evolucionar

- Reemplazar `FakeDataSource` por Room si se necesita persistencia local.
- Agregar una API remota si el catalogo debe sincronizarse con servidor.
- Introducir Hilt/Koin si la creacion manual de dependencias empieza a crecer.
- Agregar pruebas de ViewModels y repositorios para cubrir validaciones y reglas de eliminacion.
- Mover conteos derivados, como productos por categoria, desde UI hacia ViewModel o caso de uso si crece la logica.

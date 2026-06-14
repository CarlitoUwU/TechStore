# Arquitectura y organizacion

Este documento resume como esta organizada la aplicacion y que responsabilidad tiene cada capa.

## Vision general

La app sigue una organizacion por capas y usa Hilt para resolver las dependencias entre componentes:

```text
TechStoreApplication (@HiltAndroidApp)
    └── MainActivity (@AndroidEntryPoint)
        └── AppNavHost
            ├── Screens Compose
            │   └── Components Compose
            ├── ProductViewModel / CategoryViewModel (@HiltViewModel)
            ├── ProductRepository / CategoryRepository
            ├── ProductRepositoryImpl / CategoryRepositoryImpl
            └── FakeDataSource
```

No hay base de datos ni API externa. Los repositorios leen y escriben sobre listas mutables en memoria, pero son entregados a los ViewModels mediante Hilt.

## Entrada de la app

`TechStoreApplication` extiende `Application` y esta anotada con `@HiltAndroidApp`. Esta clase inicializa el contenedor de dependencias de Hilt para toda la app.

`AndroidManifest.xml` registra esa clase con:

```xml
android:name=".TechStoreApplication"
```

`MainActivity` esta anotada con `@AndroidEntryPoint` y configura:

- `enableEdgeToEdge()`.
- `TechStoreCatalogTheme(darkTheme = true)`.
- `NavController` con `rememberNavController()`.
- `AppNavHost`, que conecta navegacion, pantallas y ViewModels.

La actividad ya no crea repositorios ni factories manuales. Esa responsabilidad queda en Hilt.

## Inyeccion de dependencias con Hilt

El modulo principal esta en:

```text
app/src/main/java/com/techstore/catalog/di/AppModule.kt
```

`AppModule` usa:

- `@Module` para declarar un modulo de dependencias.
- `@InstallIn(SingletonComponent::class)` para instalarlo a nivel de aplicacion.
- `@Binds` para vincular interfaces con implementaciones.
- `@Singleton` para compartir las instancias de repositorios.

Bindings actuales:

- `ProductRepository` -> `ProductRepositoryImpl`
- `CategoryRepository` -> `CategoryRepositoryImpl`

Los ViewModels se construyen asi:

- `ProductViewModel @Inject constructor(private val repository: ProductRepository)`
- `CategoryViewModel @Inject constructor(private val repository: CategoryRepository)`

Ambos estan anotados con `@HiltViewModel`, por lo que Hilt sabe como crearlos y entregarles sus repositorios.

En Compose, `AppNavHost` obtiene los ViewModels con:

```kotlin
val productViewModel: ProductViewModel = hiltViewModel()
val categoryViewModel: CategoryViewModel = hiltViewModel()
```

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
- Mantener Hilt como punto central para agregar nuevas dependencias, casos de uso o fuentes de datos.
- Agregar pruebas de ViewModels y repositorios para cubrir validaciones y reglas de eliminacion.
- Mover conteos derivados, como productos por categoria, desde UI hacia ViewModel o caso de uso si crece la logica.

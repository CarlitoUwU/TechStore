# TechStore Catalog

Aplicacion Android para gestionar un catalogo de productos tecnologicos. Este laboratorio esta construido con Kotlin, Jetpack Compose, Material 3, Navigation Compose e inyeccion de dependencias con Hilt.

El objetivo principal del laboratorio es aplicar una arquitectura por capas usando ViewModels, repositorios e inyeccion de dependencias, evitando crear dependencias manualmente dentro de `MainActivity`.

## Enfoque del laboratorio

- Integracion de Hilt en una app Android con Jetpack Compose.
- Configuracion de `@HiltAndroidApp` en la clase `Application`.
- Uso de `@AndroidEntryPoint` en `MainActivity`.
- Uso de `@HiltViewModel` e `@Inject` para construir ViewModels.
- Definicion de bindings con `@Module`, `@InstallIn` y `@Binds`.
- Obtencion de ViewModels desde Compose con `hiltViewModel()`.
- Separacion entre UI, estado, repositorios y fuente de datos.

## Que permite hacer

- Ver una pantalla principal con accesos a productos y categorias.
- Listar productos con busqueda por nombre o descripcion.
- Filtrar productos por categoria.
- Crear, editar y eliminar productos.
- Listar categorias con conteo de productos asociados.
- Crear, editar y eliminar categorias.
- Bloquear la eliminacion de categorias que todavia tienen productos asociados.

## Stack tecnico

- Kotlin 2.1.0
- Android Gradle Plugin 8.13.2
- Gradle 8.13
- compileSdk 36
- minSdk 26
- Jetpack Compose con Material 3
- Navigation Compose
- Lifecycle ViewModel + StateFlow
- Hilt 2.56
- Hilt Navigation Compose 1.2.0
- KSP 2.1.0-1.0.29
- Coil Compose para carga de imagenes por URL
- JUnit, AndroidX Test y Espresso configurados para pruebas base

## Estructura del proyecto

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/techstore/catalog/
│       │   │   ├── MainActivity.kt
│       │   │   ├── TechStoreApplication.kt
│       │   │   ├── data/
│       │   │   ├── di/
│       │   │   ├── ui/
│       │   │   └── viewmodel/
│       │   └── res/
│       ├── test/
│       └── androidTest/
├── docs/
├── gradle/libs.versions.toml
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Hilt en el proyecto

La inyeccion de dependencias se configura con estas piezas:

- `TechStoreApplication`: clase `Application` anotada con `@HiltAndroidApp`.
- `AndroidManifest.xml`: registra `.TechStoreApplication` en `android:name`.
- `MainActivity`: anotada con `@AndroidEntryPoint`.
- `AppModule`: modulo de Hilt que vincula interfaces con implementaciones.
- `ProductViewModel` y `CategoryViewModel`: anotados con `@HiltViewModel` y reciben repositorios por constructor.
- `AppNavHost`: obtiene los ViewModels con `hiltViewModel()`.

Los bindings principales estan en:

```text
app/src/main/java/com/techstore/catalog/di/AppModule.kt
```

Alli se conectan:

- `ProductRepository` con `ProductRepositoryImpl`.
- `CategoryRepository` con `CategoryRepositoryImpl`.

## Como ejecutar

1. Abre el proyecto en Android Studio.
2. Espera a que Gradle sincronice las dependencias.
3. Selecciona un emulador o dispositivo fisico con Android 8.0 o superior.
4. Ejecuta el modulo `app`.

Tambien puedes compilar desde terminal:

```powershell
.\gradlew.bat assembleDebug
```

Para ejecutar pruebas unitarias:

```powershell
.\gradlew.bat test
```

Para ejecutar pruebas instrumentadas en un dispositivo/emulador:

```powershell
.\gradlew.bat connectedAndroidTest
```

## Documentacion

- [Arquitectura y organizacion](docs/arquitectura.md)
- [Guia funcional](docs/guia-funcional.md)

## Notas actuales

- La app no usa base de datos ni API remota; los datos viven en `FakeDataSource`.
- Los cambios se mantienen solo mientras el proceso de la app este vivo.
- La inyeccion de dependencias se realiza con Hilt.
- El tema se inicializa en modo oscuro desde `MainActivity`.

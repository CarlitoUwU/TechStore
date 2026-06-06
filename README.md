# TechStore Catalog

Aplicacion Android para gestionar un catalogo de productos tecnologicos. El proyecto esta construido con Kotlin, Jetpack Compose, Material 3 y Navigation Compose, usando una fuente de datos en memoria para simular operaciones CRUD de productos y categorias.

## Que permite hacer

- Ver una pantalla principal con accesos a productos y categorias.
- Listar productos con busqueda por nombre o descripcion.
- Filtrar productos por categoria.
- Crear, editar y eliminar productos.
- Listar categorias con conteo de productos asociados.
- Crear, editar y eliminar categorias.
- Bloquear la eliminacion de categorias que todavia tienen productos asociados.

## Stack tecnico

- Kotlin 1.9.23
- Android Gradle Plugin 8.4.0
- compileSdk 36
- minSdk 26
- Jetpack Compose con Material 3
- Navigation Compose
- Lifecycle ViewModel + StateFlow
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
│       │   │   ├── data/
│       │   │   ├── ui/
│       │   │   └── viewmodel/
│       │   └── res/
│       ├── test/
│       └── androidTest/
├── docs/
├── gradle/libs.versions.toml
├── build.gradle.kts
└── settings.gradle.kts
```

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
- La inyeccion de dependencias se hace manualmente en `MainActivity`, usando factories para crear los ViewModels.
- El tema se inicializa en modo oscuro desde `MainActivity`.

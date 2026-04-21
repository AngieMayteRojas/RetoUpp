# RetoUpp

**RetoUpp** es una aplicación móvil para Android desarrollada como un juego educativo e interactivo para dar a conocer, de forma divertida, la **Universidad Politécnica de Puebla (UPP)**. A través de mini-juegos, el usuario explora información sobre costos, laboratorios, clubes y beneficios de la universidad.

## Descripción general

La aplicación presenta un mapa del campus en el que el usuario, representado por un avatar (*Juanchito* o *Juanchita*), se mueve entre distintas zonas. Cada zona es un mini-juego con un objetivo de aprendizaje distinto sobre la UPP.

## Características principales

- Selección de avatar con animaciones y audio.
- Mapa interactivo del campus con movimiento por toque.
- Cuatro mini-juegos educativos:
  - **Costos:** preguntas sobre las cuotas y pagos de la universidad.
  - **Laboratorios:** identificación de los laboratorios y carreras de la UPP.
  - **Clubs:** mini-juego de saltos estilo *runner* para aprender sobre los clubes.
  - **Beneficios:** sopa de letras con los beneficios que ofrece la universidad (becas, intercambios, IMSS, incubadora, CIEES).
- Sistema de puntaje y vidas (corazones) en los mini-juegos.
- Pantallas de victoria y derrota con video y animaciones.
- Sección **Social** con accesos directos a las redes sociales y correo de la UPP.
- Efectos de sonido y música en las distintas actividades.

## Tecnologías utilizadas

- **Lenguaje:** Java
- **Plataforma:** Android
- **Build system:** Gradle (Kotlin DSL)
- **SDK mínimo:** Android 7.0 (API 24)
- **SDK objetivo:** Android 15 (API 36)
- **Compatibilidad Java:** 11
- **Librerías principales:**
  - `androidx.appcompat`
  - `com.google.android.material`
  - `androidx.activity`
  - `androidx.constraintlayout`
  - `androidx.cardview`

## Estructura del proyecto

```
RetoUpp/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/example/retoupp/   # Actividades y lógica del juego
│           └── res/                        # Recursos (layouts, imágenes, audio, fuentes)
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/
```

### Actividades principales

| Actividad | Descripción |
|-----------|-------------|
| `MainActivity` | Pantalla de inicio con botón para comenzar. |
| `ElegirAvatarActivity` | Selección del avatar (Juanchito / Juanchita). |
| `MapaActivity` | Mapa del campus donde el avatar se mueve entre zonas. |
| `CostosActivity` | Mini-juego de preguntas sobre costos universitarios. |
| `LaboratoriosActivity` | Mini-juego para ubicar los laboratorios. |
| `ClubsActivity` | Mini-juego tipo *runner* con obstáculos. |
| `BeneficiosActivity` | Sopa de letras con los beneficios de la UPP. |
| `SocialActivity` | Accesos a redes sociales y correo de la UPP. |
| `VictoriaActivity*` / `DerriotaActivity*` | Pantallas de resultado tras cada mini-juego. |

## Cómo compilar y ejecutar

Requisitos:

- **Android Studio** (versión reciente, compatible con AGP del proyecto).
- **JDK 11** o superior.
- Un emulador o dispositivo Android con **API 24** o superior.

Pasos:

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/AngieMayteRojas/RetoUpp.git
   ```
2. Abrir el proyecto en Android Studio.
3. Esperar a que Gradle sincronice las dependencias.
4. Ejecutar la app en un emulador o dispositivo físico con el botón **Run**.

También es posible compilar desde la línea de comandos:

```bash
./gradlew assembleDebug
```

El APK generado se ubicará en `app/build/outputs/apk/debug/`.

## Autoría

Proyecto desarrollado por estudiantes de la **Universidad Politécnica de Puebla (UPP)** como reto académico.

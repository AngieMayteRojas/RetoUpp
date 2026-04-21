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

## Flujo general paso a paso (con ejemplos de código)

Esta sección explica, de forma muy general, cómo está construida la app y cómo se conectan sus pantallas, acompañado de pequeños fragmentos de código del proyecto.

### 1. Pantalla de inicio

Al abrir la app, `MainActivity` muestra un botón "Siguiente" que parpadea y lleva a la selección de avatar.

```java
// MainActivity.java
siguiente.setOnClickListener(v -> {
    Intent intent = new Intent(MainActivity.this, ElegirAvatarActivity.class);
    startActivity(intent);
});
```

### 2. Elegir avatar

En `ElegirAvatarActivity` el usuario elige entre *Juanchito* y *Juanchita*. El avatar seleccionado se pasa como `extra` en el `Intent` hacia el mapa.

```java
// ElegirAvatarActivity.java
cardJuanchito.setOnClickListener(v -> {
    avatarSeleccionado = "juanchito";
    reproducirAudio(R.raw.juanchito);
});

btnContinuar.setOnClickListener(v -> {
    Intent intent = new Intent(this, MapaActivity.class);
    intent.putExtra("avatar", avatarSeleccionado);
    startActivity(intent);
});
```

### 3. Mapa del campus

`MapaActivity` recibe el avatar, lo dibuja y permite moverlo tocando la pantalla. Al llegar a una zona (costos, laboratorios, clubs, beneficios) se abre el mini-juego correspondiente.

```java
// MapaActivity.java
avatarSel = getIntent().getStringExtra("avatar");
if (avatarSel == null) avatarSel = "juanchito";

findViewById(R.id.mapaLayout).setOnTouchListener((v, event) -> {
    if (event.getAction() == MotionEvent.ACTION_DOWN) {
        destinoX = event.getX() - avatar.getWidth() / 2;
        destinoY = event.getY() - avatar.getHeight() / 2;
        moverAvatar();
    }
    return true;
});

private void detectarZona() {
    if (estaDentro(zonaCostos))        abrir(CostosActivity.class);
    else if (estaDentro(zonaLaboratorios)) abrir(LaboratoriosActivity.class);
    else if (estaDentro(zonaClubs))    abrir(ClubsActivity.class);
    else if (estaDentro(zonaBeneficios)) abrir(BeneficiosActivity.class);
}
```

### 4. Mini-juegos (puntos y vidas)

Cada mini-juego sigue el mismo patrón: lleva un contador de **puntos** y **vidas**; si las vidas llegan a 0 va a una pantalla de derrota, y si se alcanza el puntaje objetivo va a una pantalla de victoria.

```java
// CostosActivity.java (simplificado)
private void verificar(String respuesta, String correcta) {
    if (respuesta.equals(correcta)) {
        puntos += 70;
        sonidoCorrecto.start();
    } else {
        vidas--;
        sonidoIncorrecto.start();
    }
    actualizarUI();

    if (vidas <= 0)      irADerrota();
    else if (puntos >= 250) irAVictoria();
    else new Handler().postDelayed(this::mostrarPregunta, 700);
}
```

En el caso de **Beneficios** el juego es una sopa de letras (`BeneficiosActivity`), y en **Clubs** es un mini *runner* donde el avatar salta obstáculos (`ClubsActivity`).

### 5. Sección social

`SocialActivity` abre las redes sociales y el correo de la universidad con un `Intent` de tipo `ACTION_VIEW`.

```java
// SocialActivity.java
btnFacebook.setOnClickListener(v ->
    abrir("https://www.facebook.com/share/1DhnQgE4DN/"));

private void abrir(String url) {
    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
    startActivity(i);
}
```

### 6. Registro de pantallas

Todas las pantallas (`Activity`) deben estar declaradas en `AndroidManifest.xml`. La única exportada es `MainActivity`, que es el punto de entrada de la app:

```xml
<!-- AndroidManifest.xml -->
<activity android:name=".MainActivity" android:exported="true">
    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>
</activity>
```

## Autoría

Proyecto desarrollado por estudiantes de la **Universidad Politécnica de Puebla (UPP)** como reto académico.

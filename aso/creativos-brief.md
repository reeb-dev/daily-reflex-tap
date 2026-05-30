# Brief gráficos Play Store (manual — tú capturas)

## Icono 512×512

- Fondo verde suave `#6B9E7A` o rojo coral `#B85C5C` split (no verde fuerte)
- Texto mínimo: “TAP” o icono dedo
- Sin texto ilegible pequeño
- Exportar PNG 512×512

**Generado (agentes ux + tienda):** `aso/icon-512.png` — rojo/verde split, dedo en círculo TAP, sin texto micro.

**Splash (obligatorio, todos los agentes):** misma imagen → `android/.../drawable-nodpi/splash_logo.png` (padding ~58 %). Reglas: `ux/guia-splash.md` + `plantillas/splash-icono-ux.md`.

**Play Console:** sube `aso/icon-512.png` (512×512 PNG).

**Launcher Android:** Android Studio → **Image Asset** → Launcher Icons → importar `icon-512.png`.

## Feature graphic 1024×500

- Izquierda: pantalla roja “WAIT”
- Derecha: pantalla verde “TAP!” + “234ms”
- Título: **Daily Reflex Tap**
- Subtítulo: **Beat your reflex**

## Screenshots (4–8 recomendados)

Captura en emulador Pixel 6 o tu móvil (mismo aspect ratio):

| # | Pantalla | Texto overlay opcional |
|---|----------|----------------------|
| 1 | Menú + “Test ads” oculto en release | “Tap when green” |
| 2 | Rojo esperando | “Wait…” |
| 3 | Verde TAP | “React in ms” |
| 4 | Resultado con ms | “Beat your record” |
| 5 | NEW BEST / emoji | “New personal best” |
| 6 | Share / streak en menú | “7-day streak” |

**Cómo capturar:** Android Studio → Logcat aside → **View → Tool Windows → Logcat** no; usar **Camera icon** en emulador o `Cmd+S` screenshot.

Guardar en carpeta `aso/screenshots/` (opcional, no subir a git si pesan mucho).

## Orden en Play Console

1. Icono  
2. Feature graphic  
3. Screenshots en orden 1→6  

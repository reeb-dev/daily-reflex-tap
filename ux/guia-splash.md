# Splash — guía UX (Daily Reflex Tap)

> **Todos los agentes:** leer también `plantillas/splash-icono-ux.md`. La imagen de marca es **`aso/icon-512.png`** (generada); el splash Compose debe usarla vía **`splash_logo.png`** (derivada con padding ~58 %).

## Problema que se corrigió

- Icono de marketing completo en splash del sistema → **recorte circular** (dedo cortado).
- Fondo negro `#121212` → no coincidía con loop rojo/verde del juego.
- Flash blanco al pasar al menú (tema claro).

## Solución (dos capas)

| Capa | Qué muestra | Duración |
|------|-------------|----------|
| **Sistema** (Android 12+) | Gradiente rojo→verde + icono vector simple (círculo marca) | Hasta que Compose esté listo |
| **Compose** `BrandedSplashScreen` | Mismo gradiente + logo con padding + título + tagline | ~0,9 s |

## Reglas UX

1. **Zona segura:** logo PNG con ~58 % escala centrada (`splash_logo.png`).
2. **Colores:** `#B85C5C` (wait) → `#6B9E7A` (tap suave), igual que `GameThemeColors` Classic.
3. **Texto:** título legible ≥26sp, tagline 16sp, blanco sobre gradiente.
4. **Sin registro** en splash; menú en &lt;2 s total.
5. **Tema app:** oscuro por defecto tras splash (sin flash blanco).

## Archivos

| Archivo | Origen |
|---------|--------|
| `aso/icon-512.png` | **Imagen generada** (Play + fuente) |
| `drawable-nodpi/splash_logo.png` | Derivada de `icon-512.png` con padding UX |
| `drawable/splash_background.xml` | Gradiente marca |
| `drawable/splash_icon_vector.xml` | Icono sistema (máscara circular, no arte completo) |
| `ui/BrandedSplashScreen.kt` | Muestra `splash_logo` + título + tagline |

**Regenerar splash_logo:** escalar icono al 58 % centrado en canvas cuadrado transparente 432×432 (ver `plantillas/splash-icono-ux.md`).

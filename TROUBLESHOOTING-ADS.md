# Por qué no ves anuncios — Daily Reflex Tap

## Dónde SÍ aparecen (diseño actual)

| Anuncio | Cuándo | ¿Automático? |
|---------|--------|--------------|
| **Banner** | Solo en **Menú** (abajo) | Sí, si hay inventario |
| **Interstitial** | Rondas **3, 6, 9…** al pulsar **Play again** | Sí, si cargó |
| **Rewarded** | Solo si pulsas **"Watch ad"** | **No** automático |

Si jugaste 9 rondas sin volver al menú → **no viste el banner**.  
Si no pulsaste **Play again** en 3/6/9 o el anuncio no cargó → **no viste interstitial**.

## Unidades nuevas en AdMob

Pueden tardar **1–24 h** en tener inventario. Código **3** = no fill (normal al principio).

## Cómo probar bien

1. **Rebuild** tras actualizar código.
2. **Móvil real** + Wi‑datos (no solo emulador).
3. Abre app → mira **menú** (banner abajo).
4. Juega → en ronda 3 pulsa **Play again** (debería interstitial o esperar 5 s).
5. En resultado pulsa **Watch ad** (rewarded).

## Logcat (Android Studio)

Filtro: `AdsManager` o `MenuBannerAd`

- `Interstitial loaded` / `Rewarded loaded` → OK  
- `load failed [3]` → sin anuncios disponibles aún (espera o prueba más tarde)  
- `Interstitial showed` → se mostró  

## Cambios recientes en código

- Consentimiento UMP corregido (antes podía no cargar ads).
- Reintentos si falla la carga (5 veces).
- Interstitial **espera hasta 5 s** si aún no cargó en ronda 3/6/9.
- Cooldown interstitial **30 s** (antes 90 s).
- Banner adaptativo + altura fija 60dp.
- Botón rewarded se actualiza cuando el anuncio carga.

## Modo TEST automático (Run ▶ debug)

Desde 2026-05-21, **Run debug** usa siempre los **IDs oficiales de prueba de Google** (no tus IDs de producción). Debes ver anuncios de demo con etiqueta “Test Ad”.

- En menú verás: **“Test ads ON (Google demo)”**
- Logcat: `>>> MODO TEST ADS`
- **Release / AAB** sigue usando tus IDs de `local.properties`

Tests unitarios: `./gradlew :app:testDebugUnitTest` (verifica IDs test en `AdMobGoogleTestIdsTest.kt`).

## Si sigue sin anuncios en debug

1. Rebuild + desinstala la app del móvil + reinstala  
2. Internet activo  
3. Logcat `AdsManager` — si `load failed` con otro código, pega el log

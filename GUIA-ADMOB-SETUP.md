# Guía AdMob — Daily Reflex Tap

App Android: **`com.dailyreflex.tap`**  
Monetización ya integrada en código; solo faltan **tus IDs de producción**.

---

## Parte 1 — Cuenta y app en AdMob

### Paso 1: Entrar a AdMob

1. Abre [https://admob.google.com/](https://admob.google.com/)
2. Inicia sesión con la **misma cuenta de Google** que usarás en Play Console (recomendado).

### Paso 2: Crear la app

1. Menú **Apps** (o Inicio → **Añadir app**).
2. **¿La app ya está publicada?** → **No** (si aún no está en Play).
3. Plataforma: **Android**.
4. Nombre visible: `Daily Reflex Tap` (o el que quieras en AdMob).
5. **Package name (obligatorio):**  
   ```text
   com.dailyreflex.tap
   ```
   Debe coincidir **exactamente** con `applicationId` del proyecto Android.
6. Confirmar / **Añadir app**.

### Paso 3: Copiar el App ID

1. Entra en la app que acabas de crear.
2. **Configuración de la app** (o App settings).
3. Busca **ID de aplicación** / **App ID**.
4. Formato: `ca-app-pub-1234567890123456~9876543210`  
   (tiene un **`~`** en el medio, no una `/`).

Guárdalo como **ID #1 — App ID**.

---

## Parte 2 — Crear las 3 unidades de anuncio

En AdMob: tu app → **Unidades de anuncio** → **Añadir unidad de anuncio** → **AdMob**.

Crea **exactamente estas 3** (no hace falta más para v1):

| Orden | Tipo en AdMob | Nombre sugerido | Dónde se muestra en la app |
|-------|---------------|-----------------|----------------------------|
| 1 | **Banner** | `daily_reflex_banner_menu` | Parte inferior del **menú** |
| 2 | **Interstitial** | `daily_reflex_interstitial_rounds` | Pantalla completa cada **3 rondas** al pulsar Play again |
| 3 | **Rewarded** | `daily_reflex_rewarded_bonus` | El usuario elige: ronda rápida o reintentar tras “too early” |

### Por cada unidad

1. Elige el **formato** (Banner / Interstitial / Rewarded).
2. Pon el **nombre** (solo para ti en la consola).
3. Crear → copia el **ID de la unidad** / **Ad unit ID**.  
   Formato: `ca-app-pub-1234567890123456/1234567890`  
   (usa **`/`**, no `~`).

Anota:

| # | Tipo | Tu ID (pegar aquí cuando lo tengas) |
|---|------|-------------------------------------|
| 2 | Banner | `ca-app-pub-.../...` |
| 3 | Interstitial | `ca-app-pub-.../...` |
| 4 | Rewarded | `ca-app-pub-.../...` |

---

## Parte 3 — Qué NO crear (ahorra tiempo)

| Formato | ¿Crear? |
|---------|---------|
| App open | No (v1 desactivado) |
| Native advanced | No |
| Rewarded interstitial | No |
| Banner en gameplay | No (solo menú) |

---

## Parte 4 — Pasarme los 4 IDs

Cuando los tengas, pega en el chat **este bloque completo** (con tus valores reales):

```properties
admob.app.id=PEGA_AQUI_APP_ID
admob.banner.id=PEGA_AQUI_BANNER
admob.interstitial.id=PEGA_AQUI_INTERSTITIAL
admob.rewarded.id=PEGA_AQUI_REWARDED
```

O dime: *"implementa admob"* y pega las 4 líneas.

Yo los escribo en `android/local.properties` y quedan activos al recompilar.

---

## Parte 5 — Dónde van en el proyecto (ya hecho)

| ID | Archivo que lo usa |
|----|-------------------|
| App ID | `AndroidManifest.xml` → `APPLICATION_ID` |
| Banner | `AdUnitIds.kt` → menú (`AdBanner.kt`) |
| Interstitial | `AdsManager.kt` → cada 3 rondas |
| Rewarded | `AdsManager.kt` → botones “Watch ad” |

Lectura desde `android/local.properties` (no se sube a Git).

---

## Parte 6 — Probar antes de Play

### Con IDs de prueba Google (ahora)

Si aún no tienes cuenta AdMob aprobada, el proyecto ya usa IDs test de Google y puedes jugar en emulador.

### Con tus IDs reales

1. Pega los 4 IDs en `local.properties`.
2. Android Studio → **Build → Rebuild Project**.
3. Instala en dispositivo real (los anuncios reales a veces no cargan bien en emulador).
4. Menú: banner abajo.
5. Juega 3 rondas → Play again → interstitial (si cargó).
6. Resultado → “Watch ad” → rewarded.

---

## Parte 7 — Play Console (al publicar)

1. AdMob vinculado a la misma cuenta Google que Play.
2. Política de privacidad mencionando AdMob / Google ads.
3. Clasificación de contenido: anuncios **Sí**.
4. Opcional: [app-ads.txt](https://support.google.com/admob/answer/9363762) cuando tengas dominio web.

---

## Resumen — checklist

- [ ] Cuenta AdMob activa
- [ ] App Android `com.dailyreflex.tap` creada
- [ ] App ID copiado (`~`)
- [ ] Unidad **Banner** creada
- [ ] Unidad **Interstitial** creada
- [ ] Unidad **Rewarded** creada
- [ ] 4 IDs pegados en chat o `local.properties`
- [ ] Rebuild + prueba en móvil real

---

## IDs configurados (2026-05-21)

| Unidad | Nombre AdMob | ID |
|--------|--------------|-----|
| App | Daily Reflex Tap | `ca-app-pub-9783550633423906~3152995728` |
| Banner | daily_reflex_banner_menu | `.../7934549116` |
| Interstitial | daily_reflex_interstitial_rounds | `.../4995045063` |
| Rewarded | daily_reflex_rewarded_bonus | `.../8537641199` |

---

## Plantilla para copiar

```text
=== DAILY REFLEX TAP — ADMOB ===
App ID:
Banner:
Interstitial:
Rewarded:
```

Cuando me lo envíes, implemento los IDs en el proyecto automáticamente.

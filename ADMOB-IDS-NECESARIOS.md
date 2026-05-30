# IDs de AdMob que necesitas pasar

Crea la app en [AdMob](https://admob.google.com/) → **Apps** → **Añadir app** → Android → `com.dailyreflex.tap`.

Necesito **exactamente 4 códigos** (copia/pega tal cual desde la consola):

| # | Qué es | Dónde en AdMob | Formato ejemplo |
|---|--------|----------------|-----------------|
| 1 | **App ID** | App → Configuración de la app | `ca-app-pub-XXXXXXXX~YYYYYYYYYY` |
| 2 | **Banner** | Unidades de anuncio → Crear → **Banner** | `ca-app-pub-XXXXXXXX/ZZZZZZZZZZ` |
| 3 | **Interstitial** | Unidades → **Interstitial** | `ca-app-pub-XXXXXXXX/ZZZZZZZZZZ` |
| 4 | **Rewarded** | Unidades → **Rewarded** | `ca-app-pub-XXXXXXXX/ZZZZZZZZZZ` |

## Cómo pasármelos

Pega en el chat o crea/edita `android/local.properties` (no se sube a git):

```properties
admob.app.id=ca-app-pub-TU_APP_ID~XXXXXXXX
admob.banner.id=ca-app-pub-TU_APP_ID/1111111111
admob.interstitial.id=ca-app-pub-TU_APP_ID/2222222222
admob.rewarded.id=ca-app-pub-TU_APP_ID/3333333333
```

Si no existe el archivo, copia desde `android/local.properties.example`.

## Firebase Analytics (opcional, aparte de AdMob)

No son IDs de AdMob. Para eventos `round_complete` y `ad_rewarded`:

1. [Firebase Console](https://console.firebase.google.com/) → proyecto → añade app Android `com.dailyreflex.tap`
2. Descarga **`google-services.json`**
3. Colócalo en: `android/app/google-services.json`

Sin ese archivo la app compila igual; los eventos solo se registran en log hasta que añadas el JSON.

## Qué NO hace falta para v1

- App Open ads (desactivado en playbook)
- Native / Medium rectangle
- Mediación (MAX) hasta DAU > 500

## Verificación

- **Debug:** puedes seguir con IDs de prueba Google (ya en el proyecto).
- **Release Play:** obligatorio tus 4 IDs reales + política de privacidad con mención AdMob.

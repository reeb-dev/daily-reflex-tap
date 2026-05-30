# Release Google Play — Daily Reflex Tap

**Package:** `com.dailyreflex.tap`  
**Versión actual código:** 1.0.0 (versionCode 1)  
**Estado:** listo para primer release (pendiente submit usuario)

---

## Antes de empezar (bloqueadores)

| Requisito | Estado |
|-----------|--------|
| Cuenta [Google Play Console](https://play.google.com/console) ($25 único) | ⬜ usuario |
| Keystore release (firma app) | ⬜ usuario |
| Política privacidad URL pública | ⬜ legal |
| Icono 512 px + feature graphic 1024×500 | ⬜ ux/tienda |
| 4–8 screenshots teléfono | ⬜ ux/tienda |
| Textos listing EN + traducciones | ⬜ `LOCALIZACION.md` |

---

## 1. Build release (Android Studio)

1. **Build → Select Build Variant** → `release` (no `debug`).
2. Verifica `android/local.properties` — IDs **producción** AdMob:
   - App: `ca-app-pub-9783550633423906~3152995728`
   - Banner / Interstitial / Rewarded (tus unidades reales).
3. **Build → Generate Signed App Bundle / APK** → **Android App Bundle (.aab)**.
4. Keystore: crear nuevo o usar existente (¡guardar backup!).
5. Salida: `app-release.aab` → subir a Play Console.

> Debug usa anuncios **test**; release usa tus IDs **reales**.

---

## 2. Play Console — crear app (si primera vez)

1. **Crear app** → nombre `Daily Reflex Tap`.
2. Tipo: **Juego** o App (recomendado **Juego**).
3. Declaraciones: políticas, exportación EE.UU., etc.
4. Vincular package `com.dailyreflex.tap` al subir el primer AAB.

---

## 3. Ficha de la tienda

Copiar desde `LOCALIZACION.md`:

| Campo | Idioma default | Traducciones |
|-------|----------------|--------------|
| Título | EN | ES, PT, FR, DE, HI, ID |
| Descripción corta | EN | mismas |
| Descripción larga | EN | mismas |

**Categoría:** Juegos → Casual  
**Email contacto:** jesuseep@gmail.com  
**Política privacidad:** URL (obligatorio)

---

## 4. Gráficos

| Asset | Tamaño |
|-------|--------|
| Icono alta res | 512×512 |
| Feature graphic | 1024×500 |
| Screenshots teléfono | mín. 2, recom. 4–8 |

---

## 5. Políticas y cumplimiento

### Clasificación de contenido
- Cuestionario IARC → sin violencia fuerte, sin apuestas, ads sí.

### Data safety (Datos de seguridad)
- ¿Recoge datos? → mínimo (Firebase Analytics si `google-services.json`; si no, casi nada).
- ¿Anuncios? → **Sí**, de terceros (AdMob).
- ¿Compartir datos? → según SDK Google (declarar ads/analytics si aplica).

### Permisos app
- `INTERNET`, `ACCESS_NETWORK_STATE` — justificado (ads).

---

## 6. Subir y publicar

1. **Producción** (o **Prueba interna** primero con tu email).
2. **Crear nueva versión** → subir `.aab`.
3. Notas de la versión (EN ejemplo):
   ```text
   First release: tap when green, beat your reflex score. Offline, free.
   ```
4. **Revisar versión** → **Iniciar lanzamiento a producción** (o rollout gradual 20% → 100%).

**Tiempo revisión Google:** desde horas hasta 7 días (primera app a veces más).

---

## 7. Tras aprobación

- [ ] Probar instalación desde Play en dispositivo limpio.
- [ ] Verificar banner + interstitial + rewarded (prod IDs).
- [ ] Invocar `datos` semana 1 — métricas Play + AdMob.
- [ ] Invocar `crecer` — Shorts/orgánico.
- [ ] Invocar `reviews` — plantillas respuesta ★.
- [ ] Actualizar `portfolio.md` → estado **live**.

---

## 8. Si rechazan (reject)

1. Leer email + detalle en Console (política, permisos, metadata).
2. Invocar `legal` si es privacidad/ads menores.
3. Invocar `publicar` con texto del reject → plan fix.
4. Subir AAB nuevo con `versionCode` +1.

---

## Comandos agente

| Palabra | Uso |
|---------|-----|
| `publicar` | Orquestar este checklist |
| `legal` | Privacidad + data safety texto |
| `tienda` | Pulir listing + screenshots brief |
| `ads` | Confirmar prod IDs en release |

---

## Historial

| Fecha | Evento |
|-------|--------|
| 2026-05-21 | RELEASE-PLAY.md creado — pre-submit |

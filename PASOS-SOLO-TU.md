# Lo que solo TÚ puedes hacer (Play + firma)

La IA ya generó textos legales, listings y checklists. **Google no permite** que un agente entre en tu Play Console ni firme el AAB por ti.

## ✅ Ya hecho por agentes / código

| Item | Dónde |
|------|--------|
| App jugable + ads | `android/` |
| IDs AdMob producción | `android/local.properties` |
| Política privacidad (texto) | `ops/privacy-policy.md` |
| Data safety (borrador) | `ops/data-safety-play-console.md` |
| Listing EN + traducciones | `aso/listing-en.md`, `aso/listing-traducciones.md` |
| Brief icono/screenshots | `aso/creativos-brief.md` |
| Guía release | `RELEASE-PLAY.md` |

## ⬜ Solo manual (≈ 1–2 h)

### 1. Privacidad URL (15 min)

1. ~~Sustituye email~~ → hecho: `jesuseep@gmail.com` en `ops/privacy-policy.md`.
2. Publica ese texto en **GitHub Pages**, Notion pública, o tu web.
3. Copia la URL → la usarás en Play Console.

### 2. Gráficos (30–45 min)

Sigue `aso/creativos-brief.md`:

- Icono 512  
- Feature graphic 1024×500  
- 4–6 capturas de pantalla  

### 3. AAB firmado (15 min)

Android Studio:

1. Build variant **release**  
2. **Build → Generate Signed Bundle**  
3. Crear keystore (guardar contraseña y archivo `.jks` backup)  
4. Obtener `app-release.aab`  

### 4. Play Console (30–45 min)

Con tu cuenta Developer:

1. Crear app **Daily Reflex Tap** (si no existe)  
2. **Ficha tienda** — pegar textos de `aso/listing-en.md` + traducciones  
3. Subir icono, feature graphic, screenshots  
4. **Política privacidad** → tu URL  
5. **Contenido de la app** → clasificación IARC + data safety (`ops/data-safety-play-console.md`)  
6. **Producción** → crear versión → subir `.aab`  
7. **Enviar a revisión**  

### 5. Opcional antes de producción

- **Prueba interna** con tu Gmail como tester (instalar sin revisión pública).

---

## Qué puede seguir haciendo la IA

| Escribes | Hace |
|----------|------|
| `legal` | Ajusta privacidad con tu email |
| `tienda` | Refina listing / ASO |
| `publicar` | Te guía paso a paso mientras haces Console |
| `publicar console` | Solo ficha + data safety |
| Tu email + URL privacidad | Actualizo todos los `[TU-EMAIL]` y `[URL]` en archivos |

---

## Orden hoy (con cuenta Developer lista)

1. Publicar URL privacidad  
2. Capturar screenshots + icono  
3. `publicar` en chat mientras subes AAB  

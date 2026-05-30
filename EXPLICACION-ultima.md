# Última autoprogramación — Frases tentadoras + festejo

**Agente:** ideas + ux + programa

## Qué se añadió

- `game/RetentionPhrases.kt` — pools tentadores por fase y logro
- `game/CelebrationType.kt` — None, Good, Fast, Lightning, NewBest, Milestone 5/10/25
- `ReflexViewModel` — `hookPhrase`, `celebration`, `celebrationEmoji`, `ctaPhrase`
- `GameScreen` — muestra frases, emoji festejo, ms dorado en NEW BEST, haptic vibración

## Festejo de logros (agentes aprobaron)

| Logro | Qué ve el usuario |
|-------|-------------------|
| NEW BEST | 🏆 + frase "RECORD!" + ms dorado + vibración |
| < 200 ms | ✨ + "Fast!" / "Lightning tap!" |
| < 150 ms | ⚡ + "Superhuman!" |
| Ronda 5/10/25 | ⭐/🔥 + frase hito |

## Docs agentes

- `ux/frases-tentadoras.md` — lista completa
- `ux/DIALOGO-FESTEJO-LOGROS.md` — opiniones de cada agente

## Probar

1. Run ▶ — lee frases en espera (rojo)
2. Consigue NEW BEST — vibración + texto dorado
3. Juega 5 rondas — mensaje hito

## Multidioma (gran alcance)

- **7 idiomas:** en, es, pt, fr, de, hi, id (`res/values-*`)
- UI + frases de retención en `strings.xml` (ya no hardcoded en Kotlin)
- Guía Play Console: `LOCALIZACION.md`

**Probar idioma:** Ajustes del teléfono → idioma → reabrir app.

## v1.1 — Features consenso (sonido, share imagen, review, analytics, v2 lite)

| Feature | Archivo / nota |
|---------|----------------|
| Sonido tap / error / récord | `feedback/SoundFeedback.kt` |
| Share imagen PNG | `share/ShareScoreImage.kt` + FileProvider |
| Review Play (In-App Review) | `review/ReviewPromptManager.kt` — tras 3 sesiones + 8 rondas |
| Firebase `round_complete`, `ad_rewarded` | `analytics/AppAnalytics.kt` — requiere `google-services.json` |
| Streak + reto diario + leaderboard local | `ScoreRepository.kt` |
| Temas Classic / Neon / Midnight | menú + `GameThemeColors.kt` |
| Widget home | `widget/ReflexAppWidget.kt` |
| AdMob IDs producción | `ADMOB-IDS-NECESARIOS.md` + `local.properties` |

## Siguiente

1. Pega tus **4 IDs AdMob** (ver `ADMOB-IDS-NECESARIOS.md`)
2. Opcional: `android/app/google-services.json` para Analytics
3. `tienda` + `legal` → publicar

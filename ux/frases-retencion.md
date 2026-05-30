# Frases de retención — consulta agentes (2026-05-21)

**Pregunta:** ¿Añadir frases llamativas que ayuden a retener al usuario?

**Consenso:** **Sí, con reglas.** No reemplazan gameplay ni ASO; suben “una más” y share.

---

## ideas (producto)

> **Sí, llamativo si es corto y con personalidad.** El juego es frío (ms + colores). Frases dan **voz** sin tutorial largo.
>
> - **Waiting:** “Steady…”, “Not yet!”, “Wait for green…”
> - **Too early:** “Ouch — too soon!”, “Green means go!”
> - **Result bueno:** “Fast!”, “New best?”, “Beat {best}ms!”
> - **Result malo:** “Slow tap — again?”, “You can do better”
> - **Entre rondas (Result):** “One more?”, “Round {n} — go!”
>
> **Evitar:** párrafos, guilt trip, spam cada 2 s.

---

## ux

> **Útil si no tapa el dedo ni compite con botones.** Tipografía **secundaria** (16–18sp), no más grande que el ms.
>
> - Máx **1 frase** por fase, rotación aleatoria de pool de 8–12 por tipo.
> - Animación sutil (fade), no shake molesto.
> - **No** durante Signal (solo “TAP!” grande).
> - Contraste blanco/negro según fondo.

---

## ads

> **Sí, si no confunde con CTA de anuncio.** No usar “Watch”, “Free”, “Bonus” en frases de juego.
>
> Frases van **arriba**; botones rewarded **abajo** — separación clara.

---

## mercado

> **Diferenciador ligero en nicho saturado.** Competidores genéricos no tienen tono. Tono recomendado: **casual EN**, ligeramente competitivo, no infantil extremo.
>
> No esperes +50 % D7 solo por frases; es **marginal** (+5–15 % “one more tap” si están bien).

---

## crecer

> Las mejores frases para clips: las que el usuario **screenshot** (“NEW BEST 198ms”). Alinea copy con share.

---

## datos

> Tras launch: comparar sesiones/ronda con y sin frases (EXP-002). Si D7 cae o sesiones bajan → acortar pool.

---

## ceo

> **Aprobado para v1.1** (después de verificar ads). Esfuerzo bajo, riesgo bajo. No retrasa publicación si ya vas a Play.

---

## Implementación sugerida (mentor / programa)

| Fase | Pool ejemplo (EN) |
|------|-------------------|
| Waiting | "Don't tap yet…", "Wait for it…", "Green = go" |
| TooEarly | "Too early!", "Patience…", "Wait for green" |
| Result (beat best) | "NEW BEST!", "You're on fire", "Share it?" |
| Result (normal) | "Nice!", "Again?", "Beat {best}ms" |

Archivo código: `game/RetentionPhrases.kt` → `ViewModel` elige una al cambiar fase.

---

## Veredicto

| Pregunta | Respuesta |
|----------|-----------|
| ¿Útil para retener? | **Sí**, moderado |
| ¿Llamativo? | **Sí**, si breve y variado |
| ¿Ahora o post-launch? | **Post T11–T13 verify** o día 1 si coste <1h |
| ¿Riesgo? | Molestia si hay demasiadas |

**Próximo:** `programa frases` o `ux` valida lista final.

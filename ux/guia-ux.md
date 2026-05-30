# Guía UX — Daily Reflex Tap

## Feedback al tap (solo ondas)

| Momento | Efecto |
|---------|--------|
| Pantalla verde **TAP!** | Ondas concéntricas suaves (loop, como el icono) |
| Tap acertado | Ondas fuertes (sin emojis flotantes) |
| Tap demasiado pronto | Onda corta + sacudida |

Código: `ui/TapFeedbackOverlay.kt` + `ui/GamePhaseAnimations.kt` dentro de `GameScreen`.

## Animaciones de fase (v2)

| Fase | Animación |
|------|-----------|
| Espera (rojo) | Respiración suave del texto + onda lenta de fondo |
| TAP verde | Pulso del texto + ondas |
| Too early | Sacudida horizontal + onda corta |
| Resultado | Pop con rebote + texto dorado en récord + panel inferior |
| Colores | Transición suave entre fases (~380 ms) |

## Menú (v3 — limpio, scores visibles)

Consenso agentes (`ux/frases-retencion.md`, `analisis-mercado.md`): **UX minimal**, sin saturar.

| Regla | Implementación |
|-------|----------------|
| Scores visibles de un vistazo | Tarjeta `MenuScoreSummary`: mejor marca grande + hoy / meta / racha + top 3 en una línea |
| No duplicar ranking | Lista completa solo en **Récords**; menú muestra máx. 3 ms |
| Motivación secundaria | `MotivationLine` — una línea, sin caja pesada |
| CTA claro | **START** verde salvia, ancho completo; hint debajo |
| Tema al final | Chips pequeños + barra de color fina (6dp) |
| Jerarquía | Jugar → Récords/trofeos → Tema |

Código: `ui/MenuScreen.kt`, `ui/MenuScoreSummary.kt`, `ui/MotivationLine.kt`.

## Paleta

Ver `ux/paleta-colores.md`.

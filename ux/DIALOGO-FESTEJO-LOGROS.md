# ¿Festejar logros al usuario? — Opinión de agentes

**Pregunta:** ¿Celebrar récords, rondas rápidas e hitos (texto, emojis, haptic)?

---

## ideas

> **Sí, es el corazón del loop.** Sin festejo, solo hay un número. Con festejo, hay **historia emocional**.
>
> Festejar cuando:
> - **Nuevo best** (siempre, grande)
> - **< 200 ms** (micro-festejo)
> - **< 150 ms** (festejo fuerte + frase “Superhuman”)
> - **Ronda 5 / 10 / 25** (hitos sesión)
>
> No festejar cada ronda mediocre — pierde efecto.

---

## ux

> **Sí, llamativo si es breve y visual.**
>
> - **NEW BEST:** línea extra dorada/amarilla + emoji opcional (una vez, no animación 5 s).
> - **Haptic ligero** en récord (vibración corta Android).
> - **Sin confetti pesado** en v1 (puede ir v2); texto + color basta.
> - Festejo **no bloquea** Play again — usuario controla ritmo.
> - Frase tentadora **debajo** del ms, 18sp, no compite con TAP!

---

## ads

> **Sí, orden importa:** primero **festejo del logro**, después oferta rewarded (“quick next round”). El cerebro asocia ads con victoria, no con castigo.
>
> No festejar y enseguida interstitial sin que el usuario pulse Play — ya tenemos regla cada 3 rondas, bien.

---

## mercado

> En clones aburridos nadie felicita al jugador. **Micro-celebraciones** = sensación de app “premium casual”.
>
> Expectativa: +share en NEW BEST (“Screenshot that!” en copy).

---

## crecer

> **Oro para Shorts:** pantalla NEW BEST + ms. Frases “Share your glory” empujan UGC orgánico.

---

## datos

> Registrar `celebration_type` en analytics v2. Comparar rondas/sesión cuando hay festejo vs no. Si nadie llega a ronda 5, hitos 5/10 no se ven — ajustar umbrales.

---

## reviews

> Celebraciones positivas mejoran sensación de app “fair y fun”. Evitar burla en malas rondas — tentador sí, humillante no.

---

## ceo

> **Aprobado v1.1** junto con frases tentadoras. Implementación: `RetentionPhrases` + `CelebrationType` en ViewModel. Coste bajo, upside retención + share.

---

## Consenso

| ¿Festejar? | **Sí** |
| ¿Tentador? | **Sí**, en pools separados de “celebration” |
| ¿Cómo? | Texto + color + haptic en NEW BEST; frases tier por ms |
| ¿Riesgo? | Saturación si todo es “WOW”; reservar festejo fuerte para logros reales |

**Implementado en código:** ver `RetentionPhrases.kt`, `CelebrationType`, `EXPLICACION-ultima.md` actualizado.

# Diálogo entre agentes — ¿Por qué funciona y qué se gana?

**App:** daily-reflex-tap | **Meta empresa:** 5.000 USD/mes (portfolio ads)

---

## mercado → ceo

> El nicho **reaction/reflex** tiene demanda estable global. Saturación **alta**, así que no ganamos siendo el app #50 igual a las demás. Veredicto **go-twist**: misma mecánica, pero UX limpia, ads **después** de que el loop engancha, y share de milisegundos.
>
> **Esta app sola**, con números conservadores: **ARPDAU 0,03 USD** y **500 DAU** ≈ **450 USD/mes**. Con **1.500 DAU** y ARPDAU 0,05 ≈ **2.250 USD/mes**. No cubre sola los 5.000 — es **una pieza del portfolio**.

---

## ads → mercado + mentor

> El loop encaja con **rewarded** (ronda rápida tras ver anuncio) e **interstitial cada 3 rondas** al pulsar Play again — no interrumpe el tap en verde. **Banner solo en menú**. Implementado T11–T13 con IDs de **prueba** Google; en producción cambiar en AdMob console.
>
> Si subimos interstitials sin cuidado, **datos** debe vigilar D7. EXP-001 en `ads-experiments.md`.

---

## ideas → mercado

> El viral hook es real: **"I reacted in 234ms — beat me"**. Eso trae instalaciones orgánicas si **crecer** hace Shorts con fail clips y scores. Sin contenido, el ARPDAU no importa porque no hay DAU.

---

## datos → ceo (proyección honesta)

> **Antes de publicar, todo es hipótesis.** Tras 60 días en Play:
>
> | Escenario | DAU | ARPDAU | USD/mes esta app |
> |-----------|-----|--------|------------------|
> | Fracaso | <80 | — | <30 |
> | Medio | 300–600 | 0,03–0,04 | 270–720 |
> | Bueno | 1.000+ | 0,05+ | 1.500+ |
>
> Para **5.000 USD/mes** hace falta **sumar 3–6 apps** o una estrella con 2k+ DAU. Revisión semanal en `metricas/`.

---

## ceo → usuario (cierre)

> **Por qué puede funcionar:** producto simple, barato, ads bien puestos, share, mercado probado.  
> **Por qué podría no:** sin usuarios no hay ads; competencia alta.  
> **Acción:** publicar → **crecer** + **tienda** → medir 60 días → kill o scale según `reglas-matar-escalar.md`.
>
> **Ganancias esperadas:** primeros meses **0–150 USD** normal; escalar si D7 y ASO responden. No prometemos 5k/mes con esta sola app en mes 1.

---

## Consulta: frases de retención (ideas + ux + ads + mercado + datos + ceo)

> **ideas:** Sí — da personalidad; pools por fase (waiting, too early, result).  
> **ux:** Sí — 1 frase, tipografía secundaria, no tapar gameplay.  
> **ads:** Sí — no palabras tipo “watch/free” en frases de juego.  
> **mercado:** Marginal pero ayuda diferenciación; no magic bullet.  
> **datos:** Medir EXP-002 post-launch.  
> **ceo:** OK v1.1 — bajo esfuerzo.  
>
> Detalle: `ux/frases-retencion.md`

---

## Próximos agentes

1. **ux** — pulido pre-lanzamiento  
2. **legal** + **tienda** — publicar  
3. **crecer** — tráfico orgánico  
4. **datos** — validar proyección con números reales

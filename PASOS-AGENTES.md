# Pasos para agentes — daily-reflex-tap (casi lista)

> **Humano:** Run ▶ en Studio y prueba menú → juego → share.  
> **Estado código:** T2–T10 implementados por **programa**. Quedan T11–T14.

## Hecho (no rehacer)

| Tarea | Agente | Estado |
|-------|--------|--------|
| T1 | programa | Scaffold |
| T2–T6 | programa | GameScreen, fases, ms, play again |
| T7 | programa | ScoreRepository best ms |
| T8 | programa | Contador rondas sesión |
| T9 | programa | MenuScreen |
| T10 | programa | Share intent |

**Fase actual:** `pre-release` — **AdMob integrado** (test IDs). Ver `DIALOGO-AGENTES-GANANCIAS.md`.

---

## Orden para agentes (restante → publicar)

### 1. **ux** (pulido vendible)

- Revisar contraste rojo/verde, tamaños tap, feedback visual.
- **Splash:** imagen `aso/icon-512.png` en splash según `ux/guia-splash.md` y `plantillas/splash-icono-ux.md` (todos los agentes deben respetarlo).
- Archivos: `ux/guia-ux.md`, brief screenshots para tienda.
- Handoff → **tienda**

### 2. ~~**ads** (T11–T13)~~ ✅ Hecho

- Ver `EXPLICACION-ultima.md` y `ads/AdsManager.kt`
- Producción: cambiar `AdUnitIds.kt` + App ID en manifest

### 3. **legal** (T14 parte 1)

- `ops/release-checklist.md`, `ops/privacy-policy.md`
- Handoff → **tienda**

### 4. **tienda**

- Listing EN desde ficha + ux brief.
- Handoff → **crecer** + **reviews**

### 5. **ceo**

- Go publicar / prioridad portfolio.

### 6. Post-launch

- **crecer** — Shorts/Reels  
- **reviews** — plantillas respuesta  
- **datos** — viernes métricas  
- **ads** — EXP-001 en `ads-experiments.md`

---

## Comandos útiles

```
proceso T11
programa T11
ux
legal
tienda
cadena
```

## Si el humano objeta

`objeto: [texto]` en **proceso** — agente anterior corrige.

## Archivos clave código

```
android/.../game/ReflexViewModel.kt   # lógica T2–T8
android/.../ui/GameScreen.kt          # UI + share T10
android/.../ui/MenuScreen.kt          # T9
android/.../data/ScoreRepository.kt # T7
```

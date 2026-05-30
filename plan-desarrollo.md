# Plan desarrollo — Daily Reflex Tap

## Resumen MVP

Mini juego de reflejos: espera aleatoria → señal verde → tap → muestra ms. Rondas endless, high score local, share intent. **Sin ads** hasta Hito 3 (ver `admob-playbook.md`).

## Arquitectura simple

```
apps/daily-reflex-tap/android/
  app/src/main/java/com/dailyreflex/tap/
    MainActivity.kt          # Nav host Compose
    ui/
      MenuScreen.kt
      GameScreen.kt
      ResultScreen.kt
    game/
      ReflexGameState.kt     # estados: Waiting, Ready, Signal, Result
      ReflexGameLogic.kt     # tiempos, validación tap
    data/
      ScoreRepository.kt     # SharedPreferences high score
```

## Decisiones técnicas

| Tema | Decisión | Por qué |
|------|----------|--------|
| UI | **Jetpack Compose** | Rápido MVP, UI moderna |
| Package | `com.dailyreflex.tap` | Claro en Play |
| Min SDK | 24 | Alcance global ~95 %+ |
| Target SDK | 35 (o último en Studio) | Requisito Play |
| Estado juego | `enum` + `ViewModel` | Simple, testeable |
| Persistencia | SharedPreferences | Solo high score v1 |
| Ads | Hito 3 | Loop primero |

## Hitos

### Hito 1 — Proyecto + pantalla juego mínima (sin lógica fina)

- [x] T1: Crear proyecto Android en `android/` (Studio)
- [x] T2: `GameScreen` con estados visuales placeholder (rojo/espera/verde)
- [x] T3: Tap en verde muestra texto "OK"; tap en rojo "Too early"

### Hito 2 — Lógica reflejos + tiempos

- [x] T4: Delay aleatorio 1,5–4 s antes de verde
- [x] T5: Medir ms entre verde y tap
- [x] T6: Pantalla resultado + Play again

### Hito 3 — Retención local

- [x] T7: Guardar best score (ms menor = mejor)
- [x] T8: Contador de rondas en sesión (para ads cada 3 después)

### Hito 4 — Menú + share

- [x] T9: `MenuScreen` → Start
- [x] T10: Share intent con score en texto

### Hito 5 — AdMob (playbook)

- [ ] T11: Rewarded extra try
- [ ] T12: Interstitial cada 3 rondas
- [ ] T13: Banner menú + UMP stub

### Hito 6 — Release

- [ ] T14: Icono, pruebas, bundle → Ops + tienda

## Cómo probar cada hito

| Hito | Prueba |
|------|--------|
| 1 | App abre, pantalla cambia de color con botones debug |
| 2 | 10 rondas: ms varía; "too early" si tap antes de verde |
| 3 | Cerrar app, reabrir: best score persiste |
| 4 | Share abre sheet del sistema |
| 5 | Test ads ID en debug, sin crash |

## Cuando pedir **codigo**

- Gradle/AdMob no compila
- Quieres que generen `RewardedAdHelper` completo

## Deuda aceptada v1

- Sin streak diario (v2)
- Sin leaderboard online
- Sin sonidos (opcional tú después)
- Sin animaciones fancy

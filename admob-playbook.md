# AdMob Playbook — Daily Reflex Tap

## Objetivo ARPDAU

- **Baseline:** — (pre-lanzamiento)
- **Meta tras optimización:** 0,04–0,08 USD ARPDAU blended (global EN + mix países)
- **Hipótesis:** rewarded alto + interstitial moderado en juego de sesiones cortas

## Formatos activos

| Formato | Ubicación | Frecuencia máx | Estado |
|---------|-----------|----------------|--------|
| Rewarded | Result + Too early | 3 por sesión | **live** |
| Interstitial | Play again cada **3** rondas | cooldown 90s | **live** |
| Banner | Menú | 1 visible | **live** |
| App Open | Cold start | off v1 | off |

## Rewarded — value exchange

- **Opción A:** +1 intento extra tras fallar (ms malo o tap rojo)
- **Opción B:** Saltar espera aleatoria 5s en modo "challenge" (v2)
- CTA EN: `Watch ad for extra try` / `Extra try`

## Interstitial — reglas

- Mostrar solo cuando: usuario pulsa **Play again** tras la 3ª, 6ª, 9ª ronda…
- **No** mostrar: antes de primera ronda, ni entre countdown y señal verde
- Cooldown mínimo: 90 segundos entre interstitials (por si rondas muy rápidas)

## Banner — reglas

- Solo en: menú principal y pantalla de récord personal
- **Nunca** durante countdown ni tap activo

## Consentimiento

- **UMP:** sí antes de escalar tráfico UE/UK
- Testing: usar ad unit IDs de prueba Google en debug
- Producción: IDs en `local.properties` → `admob.rewarded.id` (no commitear)

## Orden implementación (con Mentor / codigo)

1. Core loop **sin** ads (Hito 1–2)
2. Rewarded en game over
3. Interstitial cada 3 rondas
4. Banner en menú
5. UMP antes de release público en UE

## Métricas a vigilar (semanal)

- eCPM rewarded vs interstitial
- Impresiones / DAU
- ARPDAU
- D1, D7 (si D7 cae >15 % tras subir ads → revertir EXP)

## Mediación (futuro)

- Umbral: DAU > 500 estable → evaluar AppLovin MAX

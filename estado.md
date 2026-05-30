# Estado colaborativo — daily-reflex-tap

| Campo | Valor |
|-------|--------|
| **fase** | `pre-release` (listo para release Play) |
| **ultimo_agente** | ads |
| **proximo_agente** | publicar |
| **bloqueo** | URL privacidad + gráficos Play + AAB (ver `PASOS-SOLO-TU.md`) |
| **ultima_tarea** | T11–T13 AdMob integrado |

## Historial handoff

| Fecha | De → A | Nota |
|-------|--------|------|
| 2026-05-21 | programa → ux | MVP listo; pulido visual antes de ads |
| 2026-05-21 | programa → usuario | Verificar juego en emulador |

## Pedidos entre agentes

- [x] **legal (texto):** `ops/privacy-policy.md`, `ops/data-safety-play-console.md`
- [x] **tienda (texto):** `aso/listing-en.md`, `aso/listing-traducciones.md`, `aso/creativos-brief.md`
- [x] **usuario:** email soporte → `jesuseep@gmail.com`
- [x] **usuario:** URL privacidad → https://reeb-dev.github.io/indie-ads-portfolio/daily-reflex-tap-privacy.html
- [ ] **usuario:** icono 512 + feature graphic + screenshots (`aso/creativos-brief.md`)
- [ ] **usuario:** AAB release firmado (Android Studio)
- [ ] **usuario:** Play Console submit (`PASOS-SOLO-TU.md`, `RELEASE-PLAY.md`)

## Nota para el próximo agente

**PASOS-AGENTES.md** tiene la cola completa. No reimplementar GameScreen salvo bug reportado.

**Splash:** todos los agentes deben usar `aso/icon-512.png` en splash (reglas `plantillas/splash-icono-ux.md`, implementación `ux/guia-splash.md`).

# Localización — Daily Reflex Tap

## Idiomas en la app (Android)

La app usa el idioma del sistema del dispositivo. Carpetas `res/values-*`:

| Carpeta | Idioma | Mercados clave |
|---------|--------|----------------|
| `values` | Inglés (default) | Global, EE.UU., UK |
| `values-es` | Español | LATAM, España |
| `values-pt` | Portugués | Brasil, Portugal |
| `values-fr` | Francés | Francia, África francófona |
| `values-de` | Alemán | DACH |
| `values-hi` | Hindi | India |
| `values-in` | Indonesio | Indonesia |

Textos de UI, botones, compartir y **frases de retención** viven en `strings.xml` y `string-array`. Si falta una frase en un idioma, Android hace fallback a inglés.

## Cómo probar

1. Emulador o dispositivo: **Ajustes → Sistema → Idiomas** → añadir español/portugués/etc.
2. Reinstalar o forzar cierre de la app y abrir de nuevo.
3. Verificar menú, rondas, “too early”, récord nuevo y compartir.

## Play Console — ficha por idioma

En **Presencia en la tienda → Ficha principal de la tienda**, añade traducciones para los mismos idiomas. Borradores:

### Inglés (en-US, default)
- **Título:** Daily Reflex Tap - Reflex Game (≤30, ASCII)
- **Descripción corta:** Wait for green, tap fast! Beat your reaction time in milliseconds. (≤80)
- **Descripción:** Ver `aso/listing-en-US-copiar.txt` (sin línea Keywords; bullets con guión `-`)

### Español (es-419 / es-ES)
- **Título:** Daily Reflex Tap — Prueba de reflejos
- **Corta:** Espera el verde y toca rápido. Supera tus ms.
- **Larga:** Mide tus reflejos en segundos. Pantalla roja, toca en verde, tiempo en milisegundos. Récord personal, comparte y juega otra ronda. Gratis, sin cuenta, offline.

### Portugués (pt-BR)
- **Título:** Daily Reflex Tap — Teste de reflexo
- **Corta:** Espere o verde e toque rápido. Bata seu recorde em ms.
- **Larga:** Teste reflexos em segundos. Vermelho → verde → toque. Tempo em ms, recorde, compartilhe. Grátis, sem conta, offline.

### Francés (fr-FR)
- **Título:** Daily Reflex Tap — Test de réflexes
- **Corta:** Attendez le vert, touchez vite. Battez vos ms.
- **Larga:** Mesurez vos réflexes. Rouge → vert → touchez. Temps en ms, record personnel, partage. Gratuit, sans compte, hors ligne.

### Alemán (de-DE)
- **Título:** Daily Reflex Tap — Reflextest
- **Corta:** Warte auf Grün, tippe schnell. Schlag deine ms.
- **Larga:** Reflexe in Sekunden testen. Rot → grün → tippen. Zeit in ms, Rekord, teilen. Kostenlos, kein Konto, offline.

### Hindi (hi-IN)
- **Título:** Daily Reflex Tap — रिफ्लेक्स टेस्ट
- **Corta:** हरी स्क्रीन का इंतज़ार, तेज़ टैप। अपना रिकॉर्ड तोड़ें।
- **Larga:** सेकंडों में रिफ्लेक्स जाँचें। लाल → हरा → टैप। ms में समय, रिकॉर्ड, शेयर। मुफ़्त, बिना खाते, ऑफ़लाइन।

### Indonesio (id)
- **Título:** Daily Reflex Tap — Tes refleks
- **Corta:** Tunggu hijau, ketuk cepat. Kalahkan rekor ms Anda.
- **Larga:** Uji refleks dalam detik. Merah → hijau → ketuk. Waktu ms, rekor, bagikan. Gratis, tanpa akun, offline.

## Palabras clave ASO (por idioma, mezclar en descripción)

- EN: reaction time, reflex test, tap game, milliseconds
- ES: tiempo de reacción, reflejos, juego tap
- PT: tempo de reação, reflexo, jogo de toque
- FR: temps de réaction, réflexes
- DE: Reaktionszeit, Reflex
- HI: प्रतिक्रिया समय, रिफ्लेक्स
- ID: waktu reaksi, refleks

## Agente `tienda`

Al publicar, invoca **`tienda`** con este archivo y pide screenshots con texto en el idioma del mercado objetivo (opcional v1: screenshots en inglés + descripción traducida).

## Ampliar idiomas (v2)

Prioridad si hay tráfico: `values-ja`, `values-ko`, `values-tr`, `values-ar` (RTL requiere revisar layouts), `values-it`, `values-ru`.

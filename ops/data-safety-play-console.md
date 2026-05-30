# Data safety — respuestas Play Console (borrador)

Copia/pega en **App content → Data safety**. Ajusta si añades Firebase `google-services.json`.

## ¿Recopila o comparte datos de usuario?

| Pregunta | Respuesta sugerida |
|----------|-------------------|
| ¿Recopila datos? | **Sí** |
| ¿Comparte datos? | **Sí** (con proveedores de anuncios / Google) |
| ¿Todos los datos cifrados en tránsito? | **Sí** (tráfico HTTPS de SDKs) |
| ¿El usuario puede solicitar eliminación? | **No** (no hay cuenta; datos locales en dispositivo) |

## Tipos de datos (terceros — AdMob / Google)

Marca según asistente de Play (típico para apps con AdMob):

| Tipo | Recopilado | Compartido | Obligatorio | Propósito |
|------|------------|------------|-------------|-----------|
| Identificadores del dispositivo | Sí | Sí | No | Publicidad |
| Diagnóstico (crash, si Play/Firebase) | Opcional | Opcional | No | Análisis |
| Interacción con la app | Opcional | Opcional | No | Publicidad / Análisis |

**Finalidad:** Publicidad o monetización, Análisis (si aplica).

**¿Venta de datos?** No.

## Anuncios

- ¿La app contiene anuncios? **Sí**
- ¿Los anuncios están etiquetados para familias? Según clasificación IARC (no dirigida a niños).

## Notas

- Datos de puntuación/récord: **solo en el dispositivo**, no enviados a servidores propios → no declarar como “recopilados por el desarrollador” salvo que el formulario lo exija para SDKs.

Si no usas Firebase aún, no marques Analytics hasta subir `google-services.json`.

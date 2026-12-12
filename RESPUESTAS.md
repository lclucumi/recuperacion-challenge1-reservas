# Respuestas – Challenge 1: reservas

## 1. Problemas de diseño

1. **Tarifas dentro de un `if/else`:** los precios estaban escritos dentro de `procesar()`, así que agregar un espacio obligaba a modificar ese método.
2. **Un método hace todo:** `procesar()` valida, calcula e imprime. Si se agregaba el descuento ahí, el método crecía aún más.

**¿Cuál resolví primero?** Las tarifas, porque el primer cambio pedido (el auditorio) caía justo en ese `if/else`.

## 2. Decisión de diseño

Separé el código en responsabilidades:

- `TipoEspacio` (enum): tarifas de cada espacio.
- `PoliticaDescuento`: regla del 15 % para reservas académicas de 2 horas o más.
- `ServicioReservas`: valida, calcula el total y muestra los mensajes.

**Por qué:** así se ve dónde están las tarifas y dónde está el descuento, y agregar un espacio es agregar una línea.

**Limitación:** hay más archivos que antes, y el descuento usa división entera.

## 3. Cambios

- Agregué el auditorio a $30.000 por hora.
- Agregué el descuento del 15 % sobre tarifa × horas.
- Se conservan las tarifas de salón y laboratorio, el registro y la confirmación simulados (con el valor final) y los rechazos.

## 4. Comprobaciones (`PruebasReservas.java`)

| Entrada | Esperado | Observado |
|---|---|---|
| salón, 2 h, académica | $17.000 | $17.000 |
| laboratorio, 1 h, académica | $20.000 | $20.000 |
| auditorio, 2 h, no académica | $60.000 | $60.000 |
| auditorio, 2 h, académica | $51.000 | $51.000 |
| salón, 2 h, no académica | $20.000 | $20.000 |
| laboratorio, 2 h, académica | $34.000 | $34.000 |
| salón, 0 h | Rechazo | Rechazo: "La duración debe ser positiva" |
| piscina, 2 h | Rechazo | Rechazo: "Espacio no disponible" |

Pasaron los 8 casos.

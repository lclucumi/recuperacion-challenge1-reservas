# Recuperación del challenge 1: reservas universitarias

**Asignatura:** Desarrollo de Software II · **Modalidad:** individual · **Tiempo:** 90 minutos · **Entrega:** enlace al Pull Request abierto.

## Contexto

Una universidad tiene un programa que procesa reservas de espacios. En la versión inicial, un salón cuesta $10.000 por hora y un laboratorio $20.000 por hora. Se recibe el tipo de espacio, la duración en horas enteras y si la reserva es académica. La versión inicial no aplica descuentos. El programa muestra mensajes simulados de registro y confirmación, sin base de datos ni envío real de notificaciones.

El código inicial funciona. Examina `Reserva.java`, `ServicioReservas.java` y `Main.java`, y sigue el flujo completo de una reserva antes de cambiarlo. No es necesario instalar Gradle.

## Cambios solicitados

1. La universidad agrega un **auditorio**, con tarifa de **$30.000 por hora**. Debe procesarse en el mismo flujo que los espacios existentes.
2. Las reservas **académicas de dos o más horas** reciben un descuento del **15 % del costo base**. Las académicas de una hora y las no académicas conservan el costo base. El descuento se calcula sobre tarifa por hora multiplicada por horas.
3. Las reservas de salón y laboratorio deben seguir calculándose correctamente bajo la nueva política. Conserva el registro y la confirmación simulados; la confirmación debe mostrar el valor final. Mantén el rechazo de duraciones no positivas y espacios no disponibles.

Ejemplos: salón académico de 2 horas: $17.000; laboratorio académico de 1 hora: $20.000; auditorio no académico de 2 horas: $60.000; auditorio académico de 2 horas: $51.000.

## Trabajo por realizar

1. Identifica **dos problemas concretos de diseño** del código inicial y explica cuál atenderás primero y por qué. Puedes apoyarte en principios de diseño, sin aplicar patrones o SOLID por obligación.
2. Realiza los cambios. Tu diseño debe permitir comprender dónde se aplican las tarifas y la política de descuento. No existe una arquitectura única obligatoria.
3. Comprueba los cuatro ejemplos anteriores y además un salón no académico de 2 horas ($20.000), un laboratorio académico de 2 horas ($34.000), una duración de 0 horas y un espacio no disponible. Indica entradas y resultados esperados y observados; los dos últimos deben rechazarse. Puedes usar un programa de prueba, pruebas automatizadas o ejecutar ejemplos en `Main`.
4. Publica tus cambios en una rama y abre un Pull Request hacia `main`, sin hacer merge. En la descripción registra los dos problemas, la decisión de diseño y su justificación, las comprobaciones y un costo o limitación de tu solución. Haz una **auto-revisión**: señala una parte concreta de tu código que revisaste y qué comprobaste en ella.
5. Prepárate para explicar el flujo de una reserva y tus cambios de forma individual.

## Tiempo sugerido

| Actividad | Minutos |
|---|---:|
| Revisar el código y analizar el diseño | 15 |
| Implementar los cambios | 35 |
| Comprobar los casos | 20 |
| Publicar el Pull Request y preparar la explicación | 20 |
| **Total** | **90** |

## Evaluación (0 a 5)

| Criterio | Puntos |
|---|---:|
| Dos problemas de diseño y priorización justificada | 0,75 |
| Decisión de diseño y justificación | 1,00 |
| Cambios correctos y conservación del comportamiento requerido | 1,50 |
| Comprobaciones de escenarios y entradas inválidas | 0,75 |
| Rama, Pull Request y auto-revisión | 0,50 |
| Explicación individual | 0,50 |
| **Total** | **5,00** |

Puedes consultar apuntes y documentación oficial de Java y Git. No uses IA generativa para producir análisis, código o respuestas durante el reto. Si hay un problema de acceso o configuración, informa a la docente inmediatamente.

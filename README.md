# Recuperación del challenge 1: reservas universitarias

Este proyecto contiene una aplicación Java inicial para el reto individual de Desarrollo de Software II. Lee [CHALLENGE.md](CHALLENGE.md) antes de modificar el código. La versión inicial admite salones y laboratorios; los nuevos requisitos son trabajo del estudiante.

## Requisitos y ejecución

Necesitas JDK 17 o superior, Git y acceso a GitHub. Abre una terminal en la raíz de este proyecto. Los comandos siguientes funcionan en macOS, Linux y PowerShell de Windows:

```text
javac -encoding UTF-8 -d out src/Reserva.java src/ServicioReservas.java src/Main.java
java -cp out Main
```

En la versión inicial se muestran dos reservas de $20000 cada una. Los mensajes de registro y confirmación son simulados; no hay base de datos ni notificaciones reales. El programa no usa Gradle ni dependencias externas.

## Trabajo y entrega

Crea una rama desde `main` antes de modificar archivos. Si tienes permiso de escritura en este repositorio, publícala aquí; de lo contrario, crea un fork y publica tu rama en él. Abre un Pull Request hacia `main` del repositorio original y entrega su enlace. No hagas merge. Consulta el enunciado para los casos que debes comprobar y lo que debe contener la descripción.

```text
git switch -c recuperacion/tu-nombre
git add .
git commit -m "Implementa cambios en reservas"
git push -u origin recuperacion/tu-nombre
```

Si Git indica que `origin` no es el repositorio donde tienes permiso de escritura, revisa `git remote -v` y usa tu fork como destino. Sustituye `tu-nombre` por un identificador propio, sin espacios.

# Reglas del proyecto «Reino de Patrones — Facade»

Este archivo lo lee Claude Code automáticamente. Define las convenciones que
**todos los agentes** del flujo agéntico deben respetar.

## Objetivo
Caso de uso en Java que pone en práctica el patrón **Facade**
dentro de la temática del videojuego de rol (RPG) original «Reino de Patrones».

Caso de uso actual: **Iniciar la película en el cine en casa de la posada** (una operación iniciarPelicula coordina audio, video, luces y reproductor).

## Convenciones obligatorias
1. **Todo en español**: nombres de clases, métodos, variables, comentarios,
   mensajes de consola y documentación. Se permiten el nombre en inglés del
   patrón (Facade) y las palabras clave de Java.
2. **Identificadores sin tildes ni ñ** (por ejemplo `contrasena`) para evitar
   problemas de codificación. Los textos (`String`) y comentarios sí llevan tildes.
3. **Cada clase y cada método público lleva Javadoc** explicando qué hace y qué
   rol cumple en el patrón.
4. **Código del patrón** en `codigo-fuente/src/rpg/patrones/fachada/`, con la clase `DemostracionFachada` que
   ejecuta el caso de uso paso a paso desde `rpg.Principal`.
5. **Reglas del patrón**:
   - El cliente solo invoca `iniciarPelicula` / `terminarPelicula` de `FachadaCineEnCasa`.
   - La fachada solo coordina y delega: no implementa la lógica de los subsistemas.
   - Cada subsistema tiene una responsabilidad y no depende de otro subsistema ni de la fachada.
   - Las acciones se anotan en `RegistroDeAcciones` para mostrar y probar el orden.
6. **Pruebas sin dependencias externas** en `pruebas/src/rpg/pruebas/`
   (`PruebasFachada`, registrada en `EjecutorDePruebas`).
7. **Documentación del patrón**:
   - Diagramas UML: `docs/uml/diagrama-clases.svg` y `docs/uml/diagrama-secuencia.svg` (**solo SVG**).
   - Infografía: `docs/infografia_patron.png` (fuente: `docs/fuentes/infografia_patron.svg`).
     Debe tener **íconos e ilustraciones**, no solo texto.
   - Documento: `docs/facade.md` y flujo agéntico: `docs/flujo_agentico.md`.
   - Especificación: `docs/flujo_agentico/especificaciones/facade.md`.
8. Las imágenes se escriben en **SVG**; solo la infografía y el diagrama del flujo se exportan a PNG con
   `scripts/generar-imagenes.ps1`.

## Comandos
| Acción | Windows (PowerShell) | Linux / macOS / Git Bash |
|---|---|---|
| Compilar | `.\scripts\compilar.ps1` | `./scripts/compilar.sh` |
| Ejecutar | `.\scripts\ejecutar.ps1` | `./scripts/ejecutar.sh` |
| Probar | `.\scripts\probar.ps1` | `./scripts/probar.sh` |
| Imágenes PNG | `.\scripts\generar-imagenes.ps1` | — |

## Definición de «terminado»
- `probar` termina con **0 pruebas fallidas** y el compilador no muestra avisos.
- La demostración muestra una sola llamada del cliente y las 10 acciones coordinadas en orden con su resultado.
- Existen el código, las pruebas, los diagramas, la infografía, la documentación
  y la especificación del patrón, y el `README.md` está actualizado.

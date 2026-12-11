# 🤖 Flujo agéntico · Patrón Facade

Este documento describe el **flujo de trabajo asistido por IA** con el que se
construyó el caso de uso **Iniciar la película en el cine en casa de la posada** del patrón Facade
en el videojuego de rol «Reino de Patrones». También explica qué parte valida
el equipo.

![Diagrama del flujo agéntico](flujo_agentico/diagrama-flujo-agentico.png)

---

## 1. Objetivo

Construir, con apoyo de agentes de IA y bajo supervisión del equipo, un caso de
uso en Java del patrón **Facade** que:

- Modele un **cine en casa** con subsistemas de **audio, video y luces** (y reproductor).
- Ofrezca una operación sencilla **`iniciarPelicula`** que coordine las llamadas en el **orden correcto**.
- Haga que el cliente use **solo la fachada** y muestre el orden y el resultado.
- Explique qué complejidad oculta la fachada y sus límites.
- Quede **probado, documentado** (README, UML en SVG, infografía) y **revisado**
  contra los criterios de aceptación de la tarea.

## 2. Entradas

| Entrada | Descripción |
|---|---|
| Enunciado de la tarea | Caso de uso («Modelar un sistema de cine en casa con subsistemas de audio, video y luces. Implementar una Fachada con una operación sencilla (iniciarPelicula) que coordine las llamadas necesarias en el orden correcto; el cliente usa la fachada y no orquesta directamente los subsistemas.»), criterios de aceptación de Facade y lista de entregables obligatorios. |
| Patrón y temática | Patrón **Facade** · temática **videojuego de rol (RPG)** (argumento del comando: `rpg`). |
| Proyectos anteriores | Los repositorios de los demás patrones del mismo RPG (Adapter, Decorator, Composite, Business Delegate…): estructura de carpetas, scripts, estilo visual y agentes. |
| Indicaciones del equipo | Cada actividad en su propia carpeta y repositorio con el nombre del patrón; mantener el proyecto «Reino de Patrones»; infografía con íconos e ilustraciones. |
| Reglas del proyecto | [`CLAUDE.md`](../CLAUDE.md): todo en español, Javadoc, reglas del patrón, rutas de cada entregable y definición de «terminado». |
| Plantilla de especificación | [`flujo_agentico/plantillas/especificacion-caso-de-uso.md`](flujo_agentico/plantillas/especificacion-caso-de-uso.md) |
| Definición de los agentes | [`.claude/agents/`](../.claude/agents/) y el orquestador [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) |

## 3. Pasos

| # | Etapa | Responsable | Entrada | Salida | Si falla… |
|---|---|---|---|---|---|
| 1 | Análisis | agente `analista-de-patrones` | patrón + temática + enunciado | especificación del caso de uso | — |
| 2 | Desarrollo | agente `desarrollador-java` | especificación | código en `codigo-fuente/` | — |
| 3 | Pruebas | agente `probador-java` | código | pruebas + informe | vuelve al paso 2 (máx. 3 veces) |
| 4 | Documentación | agente `documentador-tecnico` | código aprobado | UML (SVG), infografía, documentos, README | — |
| 5 | Revisión automática | agente `revisor-de-calidad` | todo lo anterior | APROBADO / cambios | vuelve al agente responsable (máx. 2 veces) |
| 6 | **Validación humana** | **equipo** | todos los entregables | aprobación final y commit | se pide la corrección y se repite el paso correspondiente |

Para ejecutar el flujo, abre la carpeta del proyecto en VS Code con la extensión
**Claude Code** (o en la terminal con `claude`) y escribe:

```text
/construir-caso-de-uso rpg
```

> **Cómo se construyó esta versión:** Claude Code la elaboró en una sesión de
> trabajo directa, siguiendo estas mismas fases en orden (análisis → desarrollo
> → pruebas → documentación → revisión), sin lanzar el comando. Lo que ocurrió
> en cada fase está en la [bitácora](flujo_agentico/bitacora.md).

## 4. Agentes y herramientas utilizadas

| Agente / herramienta | Archivo | Uso |
|---|---|---|
| 🧭 Orquestador | [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) | Comando `/construir-caso-de-uso`: coordina a los agentes en orden |
| 🔍 Analista | [`.claude/agents/analista-de-patrones.md`](../.claude/agents/analista-de-patrones.md) | Diseña el caso de uso, las clases y las pruebas |
| 👨‍💻 Desarrollador | [`.claude/agents/desarrollador-java.md`](../.claude/agents/desarrollador-java.md) | Escribe el código Java comentado en español |
| 🧪 Probador | [`.claude/agents/probador-java.md`](../.claude/agents/probador-java.md) | Escribe y ejecuta las pruebas |
| 📝 Documentador | [`.claude/agents/documentador-tecnico.md`](../.claude/agents/documentador-tecnico.md) | Diagramas UML en SVG, infografía y documentos |
| ✅ Revisor | [`.claude/agents/revisor-de-calidad.md`](../.claude/agents/revisor-de-calidad.md) | Verifica la lista de control de la tarea |
| Claude Code (modelo Claude) | — | Asistente de IA que ejecuta los agentes |
| JDK 17+ (`javac`, `java`) | [`scripts/`](../scripts/) | Compilar (`-Xlint:all`), ejecutar la demo y correr las pruebas |
| Node.js (script auxiliar) | — | Generar los SVG (UML e infografía) con la misma maqueta de los demás patrones |
| Microsoft Edge sin ventana | [`scripts/generar-imagenes.ps1`](../scripts/generar-imagenes.ps1) | Exportar la infografía SVG a PNG y revisar visualmente los diagramas |
| Git y GitHub (`git`, `gh`) | — | Control de versiones y entrega del repositorio |

## 5. Archivos generados

| Tipo | Archivos |
|---|---|
| Especificación | [`docs/flujo_agentico/especificaciones/facade.md`](flujo_agentico/especificaciones/facade.md) |
| Código Java | [`FachadaCineEnCasa.java`](../codigo-fuente/src/rpg/patrones/fachada/FachadaCineEnCasa.java), [`DemostracionFachada.java`](../codigo-fuente/src/rpg/patrones/fachada/DemostracionFachada.java), [`SistemaDeLuces.java`](../codigo-fuente/src/rpg/patrones/fachada/subsistemas/SistemaDeLuces.java), [`Proyector.java`](../codigo-fuente/src/rpg/patrones/fachada/subsistemas/Proyector.java), [`SistemaDeAudio.java`](../codigo-fuente/src/rpg/patrones/fachada/subsistemas/SistemaDeAudio.java), [`ReproductorDePeliculas.java`](../codigo-fuente/src/rpg/patrones/fachada/subsistemas/ReproductorDePeliculas.java), [`RegistroDeAcciones.java`](../codigo-fuente/src/rpg/patrones/fachada/subsistemas/RegistroDeAcciones.java), [`Principal.java`](../codigo-fuente/src/rpg/Principal.java), [`Consola.java`](../codigo-fuente/src/rpg/utilidades/Consola.java) |
| Pruebas | [`pruebas/src/rpg/pruebas/`](../pruebas/src/rpg/pruebas/) (`PruebasFachada`, `Verificador`, `EjecutorDePruebas`) |
| UML (solo SVG) | [`docs/uml/diagrama-clases.svg`](uml/diagrama-clases.svg), [`docs/uml/diagrama-secuencia.svg`](uml/diagrama-secuencia.svg) |
| Infografía | [`docs/infografia_patron.png`](infografia_patron.png) (fuente editable: [`docs/fuentes/infografia_patron.svg`](fuentes/infografia_patron.svg)) |
| Documentación | [`README.md`](../README.md), [`docs/facade.md`](facade.md), [`docs/guia-de-ejecucion.md`](guia-de-ejecucion.md), [`docs/pruebas.md`](pruebas.md), [`docs/diagramas-uml.md`](diagramas-uml.md) |
| Registro | [`docs/flujo_agentico/bitacora.md`](flujo_agentico/bitacora.md) |
| Scripts | [`scripts/`](../scripts/) (compilar, ejecutar, probar, generar imágenes) |

## 6. Validación humana

La IA propone y el **equipo decide**. Todo lo que generan los agentes se trata
como un borrador hasta que una persona lo revisa.

**Decisiones que tomó el equipo antes de generar**

| Decisión | Cómo se aplicó |
|---|---|
| Cada actividad va en su propia carpeta y repositorio, con el nombre del patrón | Carpeta y repositorio `Facade`, con la misma estructura, scripts y agentes que los demás patrones |
| El caso de uso debe pertenecer al mismo proyecto personal, el RPG «Reino de Patrones» | El cine en casa está en la **posada del reino** y la película es «La leyenda del dragón de cristal»; los subsistemas pedidos (audio, video y luces) se mantienen tal cual |
| La infografía debe tener íconos, imágenes o elementos llamativos, no solo texto | La infografía combina íconos con una ilustración propia del patrón (sección «Así se ve») |

**Lista de control del equipo antes de entregar** (marcar al revisar)

- [ ] Confirmar que `DemostracionFachada` no llama a los subsistemas para iniciar la película, solo a la fachada.
- [ ] Ejecutar `scripts/ejecutar.ps1` y comprobar los 10 pasos en orden y la línea de resultado.
- [ ] Revisar que el README explica la complejidad oculta, por qué no la elimina y por qué no debe concentrar responsabilidades.
- [ ] Ejecutar `scripts/probar.ps1`: 9 pruebas superadas, 0 fallidas, sin avisos de compilación.
- [ ] Comparar los nombres de clases y métodos de los SVG de `docs/uml/` con el código.
- [ ] Revisar y ajustar la infografía (definición, funcionamiento, cuándo usarlo, ventajas y limitaciones).
- [ ] Confirmar que el repositorio de GitHub está actualizado y entregar su URL en Classroom.

> **Criterio del equipo:** solo se hace commit después de compilar, ejecutar,
> probar y leer el resultado.

# 🎬 Patrón Facade · Reino de Patrones

### Fachada (interfaz simplificada) — Iniciar la película en el cine en casa de la posada

> Proyecto de **Ingeniería de Software** que implementa en Java el patrón
> **Facade** mediante un caso de uso de **«Reino de Patrones»**, un videojuego
> de rol (RPG) original. En la posada del reino hay un **cine en casa** con cuatro subsistemas: **luces**, **video** (proyector), **audio** y **reproductor**. El cliente solo llama a **`cine.iniciarPelicula(titulo)`** y la **`FachadaCineEnCasa`** coordina **10 llamadas en el orden correcto**; `terminarPelicula()` lo deshace en orden inverso. El proyecto incluye un **flujo agéntico**
> de 5 agentes de IA y la validación humana del equipo.

☕ Java 17+ (probado con OpenJDK 26) · 🧪 9 pruebas, 0 fallidas · 📐 2 diagramas UML (SVG) · 🖼️ 1 infografía · 🤖 5 agentes · 🇪🇸 100 % en español

![Infografía del patrón Facade](docs/infografia_patron.png)

---

## 📑 Contenido
1. [Problema y caso de uso](#-problema-y-caso-de-uso)
2. [Patrón aplicado](#-patrón-aplicado)
3. [Qué complejidad oculta la fachada y qué no debe hacer](#-qué-complejidad-oculta-la-fachada-y-qué-no-debe-hacer)
4. [Estructura de carpetas](#-estructura-de-carpetas)
5. [Requisitos](#-requisitos)
6. [Instrucciones para ejecutar](#-instrucciones-para-ejecutar)
7. [Diagramas UML](#-diagramas-uml)
8. [Pruebas](#-pruebas)
9. [Flujo agéntico](#-flujo-agéntico)
10. [Documentación](#-documentación)
11. [Cumplimiento de la tarea](#-cumplimiento-de-la-tarea)
12. [Tecnologías y referencias](#-tecnologías-y-referencias)

---

## 🎮 Problema y caso de uso

| | |
|---|---|
| **Enunciado** | Modelar un sistema de cine en casa con subsistemas de audio, video y luces. Implementar una Fachada con una operación sencilla (iniciarPelicula) que coordine las llamadas necesarias en el orden correcto; el cliente usa la fachada y no orquesta directamente los subsistemas. |
| **Problema** | Ver una película exige **10 llamadas a 4 subsistemas en un orden preciso**: atenuar luces, encender el proyector antes de elegir la entrada, encender el audio antes de ajustar el volumen y cargar la película antes de reproducirla. Si cada cliente orquestara todo, repetiría la secuencia y **fallaría** al equivocarse de orden (`IllegalStateException`). |
| **Caso de uso** | **Iniciar la película en el cine en casa de la posada.** La `FachadaCineEnCasa` recibe los subsistemas existentes (`SistemaDeLuces`, `Proyector`, `SistemaDeAudio`, `ReproductorDePeliculas`) y ofrece dos operaciones: `iniciarPelicula(titulo)` (luces → video → audio → reproductor) y `terminarPelicula()` (en orden inverso). Cada subsistema anota lo que hace en un `RegistroDeAcciones`, que la demostración imprime para **mostrar el orden y el resultado**. |
| **Actor** | El cliente (`DemostracionFachada`), que invoca **una sola operación** de la fachada. |
| **Escenarios de la demostración** | **Una llamada** a `iniciarPelicula` con sus **10 acciones numeradas** y el resultado, `terminarPelicula` en orden inverso, lo que pasa **sin fachada** cuando el orden es incorrecto y un **uso avanzado** directo de un subsistema. |

---

## 💡 Patrón aplicado

> El patrón **Facade** (fachada) proporciona una **interfaz unificada y simple** para un conjunto de interfaces de un subsistema. Define una operación de **más alto nivel** que **coordina** a los subsistemas y **delega** en ellos, de modo que el cliente no necesita conocer sus detalles ni el orden de las llamadas.

| Rol del patrón | Clase | Archivo |
|---|---|---|
| **Fachada** | `FachadaCineEnCasa` | [FachadaCineEnCasa.java](codigo-fuente/src/rpg/patrones/fachada/FachadaCineEnCasa.java) |
| **Subsistema** (luces) | `SistemaDeLuces` | [SistemaDeLuces.java](codigo-fuente/src/rpg/patrones/fachada/subsistemas/SistemaDeLuces.java) |
| **Subsistema** (video) | `Proyector` | [Proyector.java](codigo-fuente/src/rpg/patrones/fachada/subsistemas/Proyector.java) |
| **Subsistema** (audio) | `SistemaDeAudio` | [SistemaDeAudio.java](codigo-fuente/src/rpg/patrones/fachada/subsistemas/SistemaDeAudio.java) |
| **Subsistema** (reproductor) | `ReproductorDePeliculas` | [ReproductorDePeliculas.java](codigo-fuente/src/rpg/patrones/fachada/subsistemas/ReproductorDePeliculas.java) |
| Apoyo (bitácora) | `RegistroDeAcciones` | [RegistroDeAcciones.java](codigo-fuente/src/rpg/patrones/fachada/subsistemas/RegistroDeAcciones.java) |
| **Cliente** | `DemostracionFachada` | [DemostracionFachada.java](codigo-fuente/src/rpg/patrones/fachada/DemostracionFachada.java) |

**La fachada: una operación simple que coordina en orden y delega:**
```java
public String iniciarPelicula(String titulo) {
    luces.atenuar(LUZ_DE_PELICULA);                 // 1. luces
    proyector.encender();                           // 2-4. video
    proyector.seleccionarEntrada("HDMI 1");
    proyector.ajustarFormato("panorámico 21:9");
    audio.encender();                               // 5-7. audio
    audio.seleccionarModo("envolvente 5.1");
    audio.ajustarVolumen(VOLUMEN_DE_PELICULA);
    reproductor.encender();                         // 8-10. reproductor
    reproductor.cargar(titulo);
    reproductor.reproducir();
    return "Reproduciendo «" + titulo + "» · luces al " + luces.obtenerIntensidad() + " % ...";
}
```

**El cliente invoca una sola operación:**
```java
FachadaCineEnCasa cine = new FachadaCineEnCasa(luces, proyector, audio, reproductor);
cine.iniciarPelicula("La leyenda del dragón de cristal");
```

---

## 🎭 Qué complejidad oculta la fachada y qué no debe hacer

### ¿Qué complejidad oculta?

Al cliente le oculta **cómo** se prepara la sala:

- **Cuántos** subsistemas intervienen (4) y **cuántas** llamadas hacen falta (10).
- El **orden** obligatorio: luces → video → audio → reproductor, y el inverso al terminar.
- Las **precondiciones** de cada subsistema: el proyector debe estar encendido
  antes de elegir la entrada, el audio antes de ajustar el volumen y la
  película cargada antes de reproducir (si no, `IllegalStateException`).
- Los **valores de configuración** del caso común: luz al 10 %, HDMI 1,
  formato 21:9, sonido 5.1 y volumen 35.

El cliente pasa de **10 llamadas a 4 objetos** a **1 llamada a 1 objeto**, y
si mañana cambia el orden o se agrega un subsistema (por ejemplo, una pantalla
motorizada), solo cambia la fachada.

### ¿Por qué no elimina la complejidad interna?

La fachada **no hace desaparecer** la complejidad: la **reubica y la
encapsula**. Las 10 llamadas, las validaciones y los estados de cada equipo
siguen existiendo dentro de los subsistemas; la demostración lo comprueba en
la sección «Sin fachada», donde `reproducir()` antes de `cargar(...)` sigue
fallando. Quien mantenga el cine debe seguir entendiendo cada subsistema, y
los subsistemas **siguen disponibles** para usos avanzados (subir el volumen
directamente a 60).

### ¿Por qué no debe concentrar todas las responsabilidades?

La fachada **solo coordina y delega**. No atenúa la luz, no decodifica video
ni mezcla audio por sí misma: cada subsistema conserva **una responsabilidad
concreta** (las pruebas verifican que ningún subsistema depende de otro ni de
la fachada). Si se le agregara la lógica de todos (calcular el volumen según
la película, gestionar la cartelera, cobrar la entrada…), se convertiría en
una **«clase dios»**:

- crecería sin control y cualquier cambio la afectaría;
- acoplaría dominios que no tienen relación;
- sería difícil de probar y de reutilizar.

Si aparecen casos de uso muy distintos, es mejor **varias fachadas pequeñas**
(por ejemplo, una para «karaoke» y otra para «película») que una fachada que
lo haga todo.

---

## 📁 Estructura de carpetas

```text
📦 Facade/
│
├── 📘 README.md                          ← este documento
├── 📏 CLAUDE.md                          ← reglas comunes para los agentes de IA
├── 🙈 .gitignore / .gitattributes
│
├── 🤖 .claude/                           ← implementación del flujo agéntico
│   ├── agents/                           ← los 5 agentes especializados
│   │   ├── analista-de-patrones.md
│   │   ├── desarrollador-java.md
│   │   ├── probador-java.md
│   │   ├── documentador-tecnico.md
│   │   └── revisor-de-calidad.md
│   └── commands/
│       └── construir-caso-de-uso.md      ← orquestador: /construir-caso-de-uso
│
├── ☕ codigo-fuente/                      ← CÓDIGO JAVA
│   └── src/rpg/
│       ├── Principal.java                ← punto de entrada (main)
│       ├── utilidades/
│       │   └── Consola.java              ← formato de la salida por consola
│       └── patrones/fachada/        ← CLASES DEL PATRÓN
│           ├── FachadaCineEnCasa.java            ← «Fachada»: iniciarPelicula / terminarPelicula
│           ├── DemostracionFachada.java          ← «Cliente»: una sola llamada
│           ├── subsistemas/                      ← SUBSISTEMAS EXISTENTES
│           │   ├── SistemaDeLuces.java           ← luces
│           │   ├── Proyector.java                ← video
│           │   ├── SistemaDeAudio.java           ← audio
│           │   ├── ReproductorDePeliculas.java   ← reproductor
│           │   ├── RegistroDeAcciones.java       ← bitácora del orden de las acciones
│
├── 🧪 pruebas/                           ← PRUEBAS AUTOMÁTICAS
│   └── src/rpg/pruebas/
│       ├── Verificador.java              ← mini marco de pruebas (sin dependencias)
│       ├── PruebasFachada.java           ← pruebas del patrón
│       └── EjecutorDePruebas.java        ← ejecuta las pruebas
│
├── 📚 docs/                              ← DOCUMENTACIÓN Y ENTREGABLES
│   ├── flujo_agentico.md                 ← flujo de trabajo asistido (entregable 4)
│   ├── infografia_patron.png             ← infografía del patrón (entregable 6)
│   ├── uml/                              ← diagramas UML, solo SVG (entregable 5)
│   │   ├── diagrama-clases.svg
│   │   └── diagrama-secuencia.svg
│   ├── README.md                         ← índice de la documentación
│   ├── facade.md                         ← el patrón explicado a fondo
│   ├── diagramas-uml.md                  ← notación de los diagramas
│   ├── guia-de-ejecucion.md              ← requisitos y solución de problemas
│   ├── pruebas.md                        ← estrategia y resultados
│   ├── fuentes/
│   │   └── infografia_patron.svg         ← fuente editable de la infografía
│   └── flujo_agentico/                   ← material de apoyo del flujo agéntico
│       ├── bitacora.md                   ← registro de ejecuciones y correcciones
│       ├── diagrama-flujo-agentico.svg / .png
│       ├── especificaciones/facade.md
│       └── plantillas/especificacion-caso-de-uso.md
│
└── ⚙️ scripts/                            ← AUTOMATIZACIÓN
    ├── compilar.ps1 / compilar.sh
    ├── ejecutar.ps1 / ejecutar.sh
    ├── probar.ps1   / probar.sh
    └── generar-imagenes.ps1              ← exporta la infografía SVG a PNG
```

> La carpeta `bin/` se crea al compilar y no se sube al repositorio.

---

## 🧰 Requisitos

- **JDK 17 o superior** (probado con OpenJDK 26). `java -version` y `javac -version` deben funcionar.
- No se necesita Maven, Gradle, ninguna librería externa ni conexión a internet.
- Opcional: PowerShell (Windows) o Bash (Linux, macOS o Git Bash) para los scripts.

---

## 🚀 Instrucciones para ejecutar

Desde la carpeta raíz del proyecto:

**Windows (PowerShell)**
```powershell
.\scripts\ejecutar.ps1     # compila y ejecuta el caso de uso
.\scripts\probar.ps1       # compila y ejecuta las pruebas
```

**Linux / macOS / Git Bash**
```bash
./scripts/ejecutar.sh
./scripts/probar.sh
```

**Manual (sin scripts)**
```bash
javac -encoding UTF-8 -d bin/app $(find codigo-fuente/src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp bin/app rpg.Principal
```

Si PowerShell bloquea los scripts: `powershell -ExecutionPolicy Bypass -File .\scripts\ejecutar.ps1`.
Más detalles en la [guía de ejecución](docs/guia-de-ejecucion.md).

### Salida del programa

El cliente invoca **una sola operación** de la fachada y la salida muestra, **numeradas y en orden**, las acciones que la fachada coordinó en cada subsistema y el resultado; después, lo que pasa si se orquesta a mano con el orden equivocado.

```text
======================================================================
  PATRÓN FACADE  -  INICIAR LA PELÍCULA EN EL CINE EN CASA DE LA POSADA
======================================================================

  El cliente invoca UNA operación: cine.iniciarPelicula(...)
----------------------------------------------------------------------
   [1] [Luces] atenuar al 10 %
   [2] [Video] encender proyector
   [3] [Video] seleccionar entrada HDMI 1
   [4] [Video] formato panorámico 21:9
   [5] [Audio] encender amplificador
   [6] [Audio] modo envolvente 5.1
   [7] [Audio] volumen 35
   [8] [Reproductor] encender
   [9] [Reproductor] cargar «La leyenda del dragón de cristal»
   [10] [Reproductor] reproducir «La leyenda del dragón de cristal»
   * Resultado: Reproduciendo «La leyenda del dragón de cristal» · luces al 10 % · video por HDMI 1 · audio 5.1 a volumen 35
   * 1 llamada del cliente -> 10 llamadas coordinadas en 4 subsistemas.

  Terminar también es una sola operación: cine.terminarPelicula()
----------------------------------------------------------------------
   [1] [Reproductor] detener
   [2] [Reproductor] apagar
   [3] [Audio] apagar amplificador
   [4] [Video] apagar proyector
   [5] [Luces] encender al 100 %
   * Resultado: Película terminada · equipos apagados · luces al 100 %

  Sin fachada: el cliente debe conocer el orden de 4 subsistemas
----------------------------------------------------------------------
   * reproducir() antes de cargar(...) -> No se puede reproducir: el reproductor debe estar encendido y con una película cargada.
   * ajustarVolumen(35) antes de encender() -> El audio está apagado: primero hay que encenderlo.

  La fachada no encierra a los subsistemas
----------------------------------------------------------------------
   * Un usuario avanzado sube el volumen directamente en SistemaDeAudio: volumen 60
   * La fachada simplifica el caso común; cada subsistema conserva su propia responsabilidad.

Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!
```

---

## 📐 Diagramas UML

Se entregan **únicamente en formato SVG** dentro de [`docs/uml/`](docs/uml/).

| Diagrama de clases (roles del patrón) | Diagrama de secuencia (caso de uso) |
|:-:|:-:|
| [<img src="docs/uml/diagrama-clases.svg" width="420">](docs/uml/diagrama-clases.svg) | [<img src="docs/uml/diagrama-secuencia.svg" width="420">](docs/uml/diagrama-secuencia.svg) |

Notación explicada en [docs/diagramas-uml.md](docs/diagramas-uml.md).

---

## 🧪 Pruebas

**9 pruebas superadas · 0 fallidas** · compilación con `javac -Xlint:all` sin avisos.

- ✅ La fachada ofrece una interfaz simple: dos operaciones públicas
- ✅ IniciarPelicula coordina 10 acciones en el orden correcto
- ✅ IniciarPelicula delega en los cuatro subsistemas y deja la sala lista
- ✅ TerminarPelicula apaga en orden inverso y enciende las luces
- ✅ Sin fachada, el orden equivocado falla: reproducir sin cargar
- ✅ Sin fachada, el orden equivocado falla: volumen o entrada con el equipo apagado
- ✅ Cada subsistema conserva una responsabilidad concreta y no conoce a los demás
- ✅ Los subsistemas siguen disponibles para usos avanzados
- ✅ Validaciones: título vacío y subsistema faltante

Detalle y resultado completo en [docs/pruebas.md](docs/pruebas.md).

---

## 🤖 Flujo agéntico

El proyecto incluye un **flujo agéntico para Claude Code**: un orquestador
(`/construir-caso-de-uso`) coordina a **5 agentes especializados** (analista,
desarrollador, probador, documentador y revisor), y el **equipo valida** cada
resultado antes de entregarlo.

![Flujo agéntico](docs/flujo_agentico/diagrama-flujo-agentico.png)

Objetivo, entradas, pasos, agentes y herramientas, archivos generados y
validación humana: **[docs/flujo_agentico.md](docs/flujo_agentico.md)**.

---

## 📚 Documentación

| Documento | Contenido |
|---|---|
| [docs/flujo_agentico.md](docs/flujo_agentico.md) | Flujo de trabajo asistido por IA y validación humana |
| [docs/uml/](docs/uml/) | Diagrama de clases y diagrama de secuencia (SVG) |
| [docs/infografia_patron.png](docs/infografia_patron.png) | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| [docs/facade.md](docs/facade.md) | Definición, caso de uso, participantes, código, ventajas y limitaciones |
| [docs/guia-de-ejecucion.md](docs/guia-de-ejecucion.md) | Requisitos, ejecución y solución de problemas |
| [docs/pruebas.md](docs/pruebas.md) | Estrategia de pruebas y resultados |
| [CLAUDE.md](CLAUDE.md) | Reglas comunes que respetan todos los agentes |

---

## ✅ Cumplimiento de la tarea

**Criterios de aceptación del patrón Facade**

| Criterio | Dónde se cumple |
|---|---|
| La fachada ofrece una interfaz simple y delega en varios subsistemas existentes | [FachadaCineEnCasa.java](codigo-fuente/src/rpg/patrones/fachada/FachadaCineEnCasa.java): 2 operaciones públicas que delegan en `SistemaDeLuces`, `Proyector`, `SistemaDeAudio` y `ReproductorDePeliculas` |
| La operación del caso de uso coordina las acciones necesarias y la ejecución muestra su orden y resultado | [Salida del programa](#salida-del-programa): pasos 1–10 de `iniciarPelicula` numerados en orden y la línea «Resultado: Reproduciendo…»; prueba «iniciarPelicula coordina 10 acciones en el orden correcto» |
| El cliente invoca una sola operación de la fachada; cada subsistema conserva una responsabilidad concreta | `DemostracionFachada` llama solo a `cine.iniciarPelicula(...)` («1 llamada del cliente -> 10 llamadas»); prueba «cada subsistema conserva una responsabilidad concreta…» |
| En el README explica qué complejidad oculta la fachada y por qué no elimina la complejidad interna ni debe concentrar todas las responsabilidades | Sección [Qué complejidad oculta la fachada y qué no debe hacer](#-qué-complejidad-oculta-la-fachada-y-qué-no-debe-hacer) |

**Entregables obligatorios**

| # | Entregable | Dónde |
|:-:|---|---|
| 1 | URL del repositorio Git | <https://github.com/ManuelPCMX/Facade> |
| 2 | Código Java ejecutable, organizado en carpetas y en español | [`codigo-fuente/`](codigo-fuente/), [`pruebas/`](pruebas/), [`scripts/`](scripts/) |
| 3 | README con problema, caso de uso, patrón, estructura, requisitos y ejecución | Este archivo |
| 4 | `docs/flujo_agentico.md` | [docs/flujo_agentico.md](docs/flujo_agentico.md) |
| 5 | UML de clases y de secuencia, solo SVG, en `docs/uml/` | [docs/uml/](docs/uml/) |
| 6 | `docs/infografia_patron.png` | [docs/infografia_patron.png](docs/infografia_patron.png) |

---

## 🔧 Tecnologías y referencias

**Tecnologías:** Java 17+ (OpenJDK 26) · PowerShell / Bash · SVG · Git · Claude Code (agentes y comandos).

**Referencias**
- Gamma, E., Helm, R., Johnson, R. y Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*, «Facade». Addison-Wesley.
- Freeman, E. y Robson, E. (2020). *Head First Design Patterns* (2.ª ed.), capítulo 7 «The Adapter and Facade Patterns» (ejemplo del cine en casa). O'Reilly.
- Refactoring.Guru. *Facade*. https://refactoring.guru/es/design-patterns/facade

---

<p align="center">⚔️ Reino de Patrones · Patrón Facade · Ingeniería de Software</p>

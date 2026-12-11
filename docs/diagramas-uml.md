# 📐 Diagramas UML · Patrón Facade

Diagramas necesarios para entender el caso de uso **Iniciar la película en el cine en casa de la posada**. Están en
formato **SVG** (vectorial) y se entregan **únicamente en SVG** dentro de `docs/uml/`.

| Archivo | Qué muestra |
|---|---|
| [diagrama-clases.svg](uml/diagrama-clases.svg) | La **fachada** con sus referencias a los cuatro **subsistemas**, el cliente que solo la usa, el registro de acciones y dos notas: el **orden** de `iniciarPelicula()` y lo que la fachada **no** hace |
| [diagrama-secuencia.svg](uml/diagrama-secuencia.svg) | El **flujo** de una sola llamada del cliente a `iniciarPelicula()`, las 10 llamadas coordinadas en orden y `terminarPelicula()` en orden inverso |

## Notación usada
| Símbolo | Significado |
|---|---|
| `«interface»`, `«cliente»`… | Estereotipo: tipo de elemento o rol en el patrón |
| `+` / `−` / `~` | Público / privado / de paquete |
| Texto subrayado | Miembro `static` |
| Línea punteada con triángulo hueco ┄▷ | Realización (`implements`) |
| Línea continua con triángulo hueco ──▷ | Herencia (`extends`) |
| Línea continua con flecha abierta ──> | Asociación (una clase guarda a la otra en un campo) |
| Rombo hueco ◇──> / rombo relleno ◆──> | Agregación / composición |
| Línea punteada con flecha abierta ┄> | Dependencia («usa», «create») |
| Fondo resaltado en un método | Operación clave del patrón |
| Flecha con punta rellena → (secuencia) | Llamada a un método |
| Flecha punteada ┄> (secuencia) | Retorno, creación o excepción (en rojo) |
| Marcos `alt`, `loop`, `opt` | Camino alternativo, repetición u opcional |
| Círculos numerados | Orden de los pasos del flujo |

## Diagrama de clases
![Diagrama de clases](uml/diagrama-clases.svg)

## Diagrama de secuencia
![Diagrama de secuencia](uml/diagrama-secuencia.svg)

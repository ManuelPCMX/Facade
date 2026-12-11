# Especificación de caso de uso · Facade

> Elaborada por el agente **analista-de-patrones** a partir de la plantilla
> [`especificacion-caso-de-uso.md`](../plantillas/especificacion-caso-de-uso.md).

## 1. Datos generales
| Campo | Valor |
|---|---|
| Patrón | Facade |
| Temática | Videojuego de rol (RPG) «Reino de Patrones» |
| Caso de uso | Iniciar la película en el cine en casa de la posada |
| Paquete Java | `rpg.patrones.fachada` |

## 2. Problema
Ver una película requiere 10 llamadas a 4 subsistemas en un orden preciso; los clientes repetirían la secuencia y fallarían al equivocarse.

## 3. Solución con el patrón
Crear `FachadaCineEnCasa` con `iniciarPelicula(titulo)` y `terminarPelicula()`, que coordinan los subsistemas en orden y delegan en ellos.

## 4. Clases y roles
| Clase | Tipo | Rol en el patrón | Responsabilidad |
|---|---|---|---|
| `FachadaCineEnCasa` | clase | Fachada | Coordina y delega |
| `SistemaDeLuces` | clase | Subsistema | Iluminación |
| `Proyector` | clase | Subsistema | Video |
| `SistemaDeAudio` | clase | Subsistema | Sonido |
| `ReproductorDePeliculas` | clase | Subsistema | Película |
| `RegistroDeAcciones` | clase | Apoyo | Bitácora del orden |
| `DemostracionFachada` | clase | Cliente | Una sola llamada |

## 5. Flujo del caso de uso (demostración)
1. Crear los subsistemas y la fachada.
2. Llamar a `iniciarPelicula` e imprimir las 10 acciones en orden y el resultado.
3. Llamar a `terminarPelicula` e imprimir las 5 acciones de cierre.
4. Mostrar los errores de orquestar a mano en el orden equivocado.
5. Mostrar un uso avanzado directo de un subsistema.

## 6. Casos de prueba
| # | Descripción |
|---|---|
| 1 | la fachada ofrece una interfaz simple: dos operaciones públicas |
| 2 | iniciarPelicula coordina 10 acciones en el orden correcto |
| 3 | iniciarPelicula delega en los cuatro subsistemas y deja la sala lista |
| 4 | terminarPelicula apaga en orden inverso y enciende las luces |
| 5 | sin fachada, el orden equivocado falla: reproducir sin cargar |
| 6 | sin fachada, el orden equivocado falla: volumen o entrada con el equipo apagado |
| 7 | cada subsistema conserva una responsabilidad concreta y no conoce a los demás |
| 8 | los subsistemas siguen disponibles para usos avanzados |
| 9 | validaciones: título vacío y subsistema faltante |

## 7. Criterios de aceptación
- [x] La fachada ofrece una interfaz simple y delega en varios subsistemas existentes
- [x] La operación del caso de uso coordina las acciones necesarias y la ejecución muestra su orden y resultado
- [x] El cliente invoca una sola operación de la fachada; cada subsistema conserva una responsabilidad concreta
- [x] En el README explica qué complejidad oculta la fachada y por qué no elimina la complejidad interna ni debe concentrar todas las responsabilidades
- [x] Compila sin avisos.
- [x] Todas las pruebas pasan.
- [x] Todo el código está comentado y en español.

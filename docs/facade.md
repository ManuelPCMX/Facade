# 🎬 Patrón Facade

> **Categoría:** Estructural (GoF) · **También llamado:** Fachada (interfaz simplificada)

![Infografía Facade](infografia_patron.png)

## 1. Definición
El patrón **Facade** (fachada) proporciona una **interfaz unificada y simple** para un conjunto de interfaces de un subsistema. Define una operación de **más alto nivel** que **coordina** a los subsistemas y **delega** en ellos, de modo que el cliente no necesita conocer sus detalles ni el orden de las llamadas.

## 2. Caso de uso: Iniciar la película en el cine en casa de la posada
Ver una película exige **10 llamadas a 4 subsistemas en un orden preciso**: atenuar luces, encender el proyector antes de elegir la entrada, encender el audio antes de ajustar el volumen y cargar la película antes de reproducirla. Si cada cliente orquestara todo, repetiría la secuencia y **fallaría** al equivocarse de orden (`IllegalStateException`).

La `FachadaCineEnCasa` recibe los subsistemas existentes (`SistemaDeLuces`, `Proyector`, `SistemaDeAudio`, `ReproductorDePeliculas`) y ofrece dos operaciones: `iniciarPelicula(titulo)` (luces → video → audio → reproductor) y `terminarPelicula()` (en orden inverso). Cada subsistema anota lo que hace en un `RegistroDeAcciones`, que la demostración imprime para **mostrar el orden y el resultado**.

## 3. Participantes
| Rol del patrón | Clase | Responsabilidad |
|---|---|---|
| **Fachada** | `FachadaCineEnCasa` | Operaciones simples `iniciarPelicula` y `terminarPelicula`; coordina y delega |
| **Subsistema** (luces) | `SistemaDeLuces` | Atenuar y encender las luces |
| **Subsistema** (video) | `Proyector` | Encender, entrada de video y formato de imagen |
| **Subsistema** (audio) | `SistemaDeAudio` | Encender, modo de sonido y volumen |
| **Subsistema** (reproductor) | `ReproductorDePeliculas` | Encender, cargar, reproducir y detener |
| Apoyo (bitácora) | `RegistroDeAcciones` | Anota las acciones en orden para mostrarlas y probarlas |
| **Cliente** | `DemostracionFachada` | Invoca una sola operación de la fachada |

## 4. Código clave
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

## 5. Qué complejidad oculta la fachada y qué no debe hacer
#### ¿Qué complejidad oculta?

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

#### ¿Por qué no elimina la complejidad interna?

La fachada **no hace desaparecer** la complejidad: la **reubica y la
encapsula**. Las 10 llamadas, las validaciones y los estados de cada equipo
siguen existiendo dentro de los subsistemas; la demostración lo comprueba en
la sección «Sin fachada», donde `reproducir()` antes de `cargar(...)` sigue
fallando. Quien mantenga el cine debe seguir entendiendo cada subsistema, y
los subsistemas **siguen disponibles** para usos avanzados (subir el volumen
directamente a 60).

#### ¿Por qué no debe concentrar todas las responsabilidades?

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

## 6. Cuándo usarlo
- Un conjunto de subsistemas es **complejo de usar** y la mayoría de los clientes solo necesita el caso común.
- Muchos clientes **repiten la misma secuencia** de llamadas.
- Quieres **desacoplar** a los clientes de los detalles de los subsistemas, por ejemplo entre capas.
- Necesitas un **punto de entrada** claro a un subsistema heredado.

## 7. Ventajas y limitaciones
| 👍 Ventajas | 👎 Limitaciones |
|---|---|
| Interfaz simple para el caso común (1 llamada en vez de 10) | No elimina la complejidad interna: solo la encapsula |
| El orden correcto vive en un solo lugar | Puede convertirse en una «clase dios» si acumula responsabilidades |
| Desacopla al cliente de los subsistemas | Oculta opciones avanzadas al cliente que solo la usa a ella |
| Los subsistemas siguen disponibles para usos avanzados | Es otra clase que mantener cuando cambian los subsistemas |

## 8. Patrones relacionados
- **Remote Facade:** la misma idea aplicada a llamadas remotas de grano grueso.
- **Mediator:** también coordina objetos, pero estos se comunican *a través* de él; con Facade los subsistemas no saben que existe.
- **Adapter:** cambia una interfaz para hacerla compatible; Facade crea una interfaz nueva y más simple.

## 9. Diagramas
![Diagrama de clases](uml/diagrama-clases.svg)

![Diagrama de secuencia](uml/diagrama-secuencia.svg)

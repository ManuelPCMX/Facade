package rpg;

import rpg.patrones.fachada.DemostracionFachada;

/**
 * Punto de entrada del proyecto <b>"Reino de Patrones - Facade"</b>.
 *
 * <p>Ejecuta paso a paso el caso de uso del patrón <b>Facade</b>:
 * <i>Iniciar la película en el cine en casa de la posada</i>.</p>
 *
 * <p>Uso: {@code java rpg.Principal}</p>
 */
public final class Principal {

    /** Clase de arranque: no se instancia. */
    private Principal() {
    }

    /**
     * Método principal: ejecuta la demostración del patrón.
     *
     * @param argumentos no se usan
     */
    public static void main(String[] argumentos) {
        DemostracionFachada.ejecutar();

        System.out.println();
        System.out.println("Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!");
    }
}

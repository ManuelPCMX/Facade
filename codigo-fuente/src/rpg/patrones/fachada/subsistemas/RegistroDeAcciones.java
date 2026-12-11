package rpg.patrones.fachada.subsistemas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Bitácora compartida donde cada subsistema anota lo que hace, en orden.
 *
 * <p>No es parte del patrón: sirve para <b>mostrar y probar el orden</b> en
 * que la fachada coordina a los subsistemas.</p>
 */
public final class RegistroDeAcciones {

    /** Acciones en el orden en que ocurrieron. */
    private final List<String> acciones = new ArrayList<>();

    /**
     * Anota una acción.
     *
     * @param subsistema nombre del subsistema que actúa
     * @param accion     descripción de la acción
     */
    public void registrar(String subsistema, String accion) {
        acciones.add("[" + subsistema + "] " + accion);
    }

    /**
     * @return acciones registradas, de solo lectura y en orden
     */
    public List<String> obtenerAcciones() {
        return Collections.unmodifiableList(acciones);
    }

    /** Borra las acciones anotadas (para empezar una nueva operación). */
    public void limpiar() {
        acciones.clear();
    }
}

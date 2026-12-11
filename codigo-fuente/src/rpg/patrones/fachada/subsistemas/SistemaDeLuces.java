package rpg.patrones.fachada.subsistemas;

/**
 * <b>Rol en el patrón: Subsistema</b> (luces de la sala).
 *
 * <p>Su única responsabilidad es la iluminación: encender y atenuar.</p>
 */
public final class SistemaDeLuces {

    /** Bitácora compartida. */
    private final RegistroDeAcciones registro;

    /** Intensidad actual (0 a 100 %). */
    private int intensidad = 100;

    /**
     * @param registro bitácora donde se anotan las acciones
     */
    public SistemaDeLuces(RegistroDeAcciones registro) {
        this.registro = registro;
    }

    /**
     * Atenúa las luces hasta el porcentaje indicado.
     *
     * @param porcentaje intensidad deseada, de 0 a 100
     * @throws IllegalArgumentException si el porcentaje está fuera de rango
     */
    public void atenuar(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("La intensidad debe estar entre 0 y 100.");
        }
        intensidad = porcentaje;
        registro.registrar("Luces", "atenuar al " + porcentaje + " %");
    }

    /** Enciende las luces al 100 %. */
    public void encender() {
        intensidad = 100;
        registro.registrar("Luces", "encender al 100 %");
    }

    /**
     * @return intensidad actual en porcentaje
     */
    public int obtenerIntensidad() {
        return intensidad;
    }
}

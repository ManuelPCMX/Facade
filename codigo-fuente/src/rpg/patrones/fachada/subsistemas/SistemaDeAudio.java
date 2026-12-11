package rpg.patrones.fachada.subsistemas;

/**
 * <b>Rol en el patrón: Subsistema</b> (audio).
 *
 * <p>Su única responsabilidad es el sonido: encenderse, elegir el modo y el
 * volumen.</p>
 */
public final class SistemaDeAudio {

    /** Bitácora compartida. */
    private final RegistroDeAcciones registro;

    /** Si el amplificador está encendido. */
    private boolean encendido;

    /** Volumen actual (0 a 100). */
    private int volumen;

    /**
     * @param registro bitácora donde se anotan las acciones
     */
    public SistemaDeAudio(RegistroDeAcciones registro) {
        this.registro = registro;
    }

    /** Enciende el amplificador. */
    public void encender() {
        encendido = true;
        registro.registrar("Audio", "encender amplificador");
    }

    /**
     * Selecciona el modo de sonido.
     *
     * @param modo por ejemplo «envolvente 5.1»
     * @throws IllegalStateException si el audio está apagado
     */
    public void seleccionarModo(String modo) {
        exigirEncendido();
        registro.registrar("Audio", "modo " + modo);
    }

    /**
     * Ajusta el volumen.
     *
     * @param nuevoVolumen valor de 0 a 100
     * @throws IllegalStateException    si el audio está apagado
     * @throws IllegalArgumentException si el volumen está fuera de rango
     */
    public void ajustarVolumen(int nuevoVolumen) {
        exigirEncendido();
        if (nuevoVolumen < 0 || nuevoVolumen > 100) {
            throw new IllegalArgumentException("El volumen debe estar entre 0 y 100.");
        }
        volumen = nuevoVolumen;
        registro.registrar("Audio", "volumen " + nuevoVolumen);
    }

    /** Apaga el amplificador. */
    public void apagar() {
        encendido = false;
        registro.registrar("Audio", "apagar amplificador");
    }

    /**
     * @return {@code true} si está encendido
     */
    public boolean estaEncendido() {
        return encendido;
    }

    /**
     * @return volumen actual
     */
    public int obtenerVolumen() {
        return volumen;
    }

    /** Lanza un error si se usa el audio apagado. */
    private void exigirEncendido() {
        if (!encendido) {
            throw new IllegalStateException("El audio está apagado: primero hay que encenderlo.");
        }
    }
}

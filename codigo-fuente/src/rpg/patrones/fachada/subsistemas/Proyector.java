package rpg.patrones.fachada.subsistemas;

/**
 * <b>Rol en el patrón: Subsistema</b> (video).
 *
 * <p>Su única responsabilidad es la imagen: encenderse, elegir la entrada de
 * video y el formato de pantalla.</p>
 */
public final class Proyector {

    /** Bitácora compartida. */
    private final RegistroDeAcciones registro;

    /** Si el proyector está encendido. */
    private boolean encendido;

    /** Entrada de video seleccionada. */
    private String entrada = "ninguna";

    /**
     * @param registro bitácora donde se anotan las acciones
     */
    public Proyector(RegistroDeAcciones registro) {
        this.registro = registro;
    }

    /** Enciende el proyector. */
    public void encender() {
        encendido = true;
        registro.registrar("Video", "encender proyector");
    }

    /**
     * Selecciona la entrada de video.
     *
     * @param nuevaEntrada por ejemplo «HDMI 1»
     * @throws IllegalStateException si el proyector está apagado
     */
    public void seleccionarEntrada(String nuevaEntrada) {
        exigirEncendido();
        entrada = nuevaEntrada;
        registro.registrar("Video", "seleccionar entrada " + nuevaEntrada);
    }

    /**
     * Ajusta el formato de la imagen.
     *
     * @param formato por ejemplo «panorámico 21:9»
     * @throws IllegalStateException si el proyector está apagado
     */
    public void ajustarFormato(String formato) {
        exigirEncendido();
        registro.registrar("Video", "formato " + formato);
    }

    /** Apaga el proyector. */
    public void apagar() {
        encendido = false;
        registro.registrar("Video", "apagar proyector");
    }

    /**
     * @return {@code true} si está encendido
     */
    public boolean estaEncendido() {
        return encendido;
    }

    /**
     * @return entrada de video seleccionada
     */
    public String obtenerEntrada() {
        return entrada;
    }

    /** Lanza un error si se usa el proyector apagado. */
    private void exigirEncendido() {
        if (!encendido) {
            throw new IllegalStateException("El proyector está apagado: primero hay que encenderlo.");
        }
    }
}

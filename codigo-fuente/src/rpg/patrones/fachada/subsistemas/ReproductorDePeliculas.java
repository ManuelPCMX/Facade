package rpg.patrones.fachada.subsistemas;

/**
 * <b>Rol en el patrón: Subsistema</b> (reproductor de video).
 *
 * <p>Su única responsabilidad es la película: encenderse, cargarla,
 * reproducirla y detenerla. Exige un orden: no reproduce si está apagado o
 * si no hay película cargada.</p>
 */
public final class ReproductorDePeliculas {

    /** Bitácora compartida. */
    private final RegistroDeAcciones registro;

    /** Si el reproductor está encendido. */
    private boolean encendido;

    /** Película cargada (o {@code null}). */
    private String pelicula;

    /** Si se está reproduciendo. */
    private boolean reproduciendo;

    /**
     * @param registro bitácora donde se anotan las acciones
     */
    public ReproductorDePeliculas(RegistroDeAcciones registro) {
        this.registro = registro;
    }

    /** Enciende el reproductor. */
    public void encender() {
        encendido = true;
        registro.registrar("Reproductor", "encender");
    }

    /**
     * Carga una película.
     *
     * @param titulo título de la película
     * @throws IllegalStateException si el reproductor está apagado
     */
    public void cargar(String titulo) {
        if (!encendido) {
            throw new IllegalStateException("El reproductor está apagado: no puede cargar «" + titulo + "».");
        }
        pelicula = titulo;
        registro.registrar("Reproductor", "cargar «" + titulo + "»");
    }

    /**
     * Reproduce la película cargada.
     *
     * @throws IllegalStateException si está apagado o no hay película
     */
    public void reproducir() {
        if (!encendido || pelicula == null) {
            throw new IllegalStateException("No se puede reproducir: el reproductor debe estar encendido y con una película cargada.");
        }
        reproduciendo = true;
        registro.registrar("Reproductor", "reproducir «" + pelicula + "»");
    }

    /** Detiene la reproducción. */
    public void detener() {
        reproduciendo = false;
        registro.registrar("Reproductor", "detener");
    }

    /** Apaga el reproductor y expulsa la película. */
    public void apagar() {
        encendido = false;
        pelicula = null;
        registro.registrar("Reproductor", "apagar");
    }

    /**
     * @return {@code true} si se está reproduciendo
     */
    public boolean estaReproduciendo() {
        return reproduciendo;
    }

    /**
     * @return película cargada o {@code null}
     */
    public String obtenerPelicula() {
        return pelicula;
    }
}

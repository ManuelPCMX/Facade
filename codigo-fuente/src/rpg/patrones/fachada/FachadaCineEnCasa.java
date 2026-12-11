package rpg.patrones.fachada;

import rpg.patrones.fachada.subsistemas.Proyector;
import rpg.patrones.fachada.subsistemas.ReproductorDePeliculas;
import rpg.patrones.fachada.subsistemas.SistemaDeAudio;
import rpg.patrones.fachada.subsistemas.SistemaDeLuces;

/**
 * <b>Rol en el patrón: Fachada.</b>
 *
 * <p>Ofrece una interfaz <b>simple</b> ({@link #iniciarPelicula(String)} y
 * {@link #terminarPelicula()}) sobre cuatro subsistemas existentes. Solo
 * <b>coordina</b>: decide el orden de las llamadas y delega cada tarea en el
 * subsistema responsable. No atenúa luces, no decodifica video ni mezcla
 * audio por sí misma.</p>
 */
public final class FachadaCineEnCasa {

    /** Intensidad de las luces durante la película. */
    public static final int LUZ_DE_PELICULA = 10;

    /** Volumen durante la película. */
    public static final int VOLUMEN_DE_PELICULA = 35;

    private final SistemaDeLuces luces;
    private final Proyector proyector;
    private final SistemaDeAudio audio;
    private final ReproductorDePeliculas reproductor;

    /**
     * Crea la fachada sobre los subsistemas existentes.
     *
     * @param luces       subsistema de luces
     * @param proyector   subsistema de video
     * @param audio       subsistema de audio
     * @param reproductor subsistema reproductor
     */
    public FachadaCineEnCasa(SistemaDeLuces luces, Proyector proyector, SistemaDeAudio audio,
            ReproductorDePeliculas reproductor) {
        if (luces == null || proyector == null || audio == null || reproductor == null) {
            throw new IllegalArgumentException("La fachada necesita los cuatro subsistemas.");
        }
        this.luces = luces;
        this.proyector = proyector;
        this.audio = audio;
        this.reproductor = reproductor;
    }

    /**
     * Prepara la sala y empieza la película, en el orden correcto:
     * luces → video → audio → reproductor.
     *
     * @param titulo película a ver
     * @return resumen comprensible del resultado
     * @throws IllegalArgumentException si el título está vacío
     */
    public String iniciarPelicula(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Indica qué película quieres ver.");
        }
        luces.atenuar(LUZ_DE_PELICULA);
        proyector.encender();
        proyector.seleccionarEntrada("HDMI 1");
        proyector.ajustarFormato("panorámico 21:9");
        audio.encender();
        audio.seleccionarModo("envolvente 5.1");
        audio.ajustarVolumen(VOLUMEN_DE_PELICULA);
        reproductor.encender();
        reproductor.cargar(titulo);
        reproductor.reproducir();
        return "Reproduciendo «" + titulo + "» · luces al " + luces.obtenerIntensidad() + " % · video por "
                + proyector.obtenerEntrada() + " · audio 5.1 a volumen " + audio.obtenerVolumen();
    }

    /**
     * Detiene la película y deja la sala como estaba, en orden inverso.
     *
     * @return resumen del resultado
     */
    public String terminarPelicula() {
        reproductor.detener();
        reproductor.apagar();
        audio.apagar();
        proyector.apagar();
        luces.encender();
        return "Película terminada · equipos apagados · luces al " + luces.obtenerIntensidad() + " %";
    }
}

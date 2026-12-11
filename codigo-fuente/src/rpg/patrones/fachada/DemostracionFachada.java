package rpg.patrones.fachada;

import rpg.patrones.fachada.subsistemas.Proyector;
import rpg.patrones.fachada.subsistemas.RegistroDeAcciones;
import rpg.patrones.fachada.subsistemas.ReproductorDePeliculas;
import rpg.patrones.fachada.subsistemas.SistemaDeAudio;
import rpg.patrones.fachada.subsistemas.SistemaDeLuces;
import rpg.utilidades.Consola;

import java.util.List;

/**
 * Demostración paso a paso del caso de uso <b>Iniciar la película en el cine
 * en casa de la posada</b> con el patrón <b>Facade</b>.
 *
 * <p>El cliente invoca una sola operación de la fachada; la salida muestra el
 * orden en que se coordinaron los subsistemas y el resultado. Después se
 * muestra qué pasa si el cliente orquesta los subsistemas a mano.</p>
 */
public final class DemostracionFachada {

    /** Película de la demostración. */
    public static final String PELICULA = "La leyenda del dragón de cristal";

    /** Clase de utilidad: no se instancia. */
    private DemostracionFachada() {
    }

    /**
     * Ejecuta la demostración completa.
     */
    public static void ejecutar() {
        Consola.titulo("Patrón Facade  -  Iniciar la película en el cine en casa de la posada");

        RegistroDeAcciones registro = new RegistroDeAcciones();
        SistemaDeLuces luces = new SistemaDeLuces(registro);
        Proyector proyector = new Proyector(registro);
        SistemaDeAudio audio = new SistemaDeAudio(registro);
        ReproductorDePeliculas reproductor = new ReproductorDePeliculas(registro);
        FachadaCineEnCasa cine = new FachadaCineEnCasa(luces, proyector, audio, reproductor);

        // 1) Una sola llamada del cliente.
        Consola.subtitulo("El cliente invoca UNA operación: cine.iniciarPelicula(...)");
        String resultado = cine.iniciarPelicula(PELICULA);
        mostrarAcciones(registro.obtenerAcciones());
        Consola.info("Resultado: " + resultado);
        Consola.info("1 llamada del cliente -> " + registro.obtenerAcciones().size()
                + " llamadas coordinadas en 4 subsistemas.");

        // 2) Terminar también es una sola llamada.
        Consola.subtitulo("Terminar también es una sola operación: cine.terminarPelicula()");
        registro.limpiar();
        String cierre = cine.terminarPelicula();
        mostrarAcciones(registro.obtenerAcciones());
        Consola.info("Resultado: " + cierre);

        // 3) Lo que oculta la fachada: el orden importa.
        Consola.subtitulo("Sin fachada: el cliente debe conocer el orden de 4 subsistemas");
        RegistroDeAcciones otroRegistro = new RegistroDeAcciones();
        ReproductorDePeliculas reproductorSuelto = new ReproductorDePeliculas(otroRegistro);
        SistemaDeAudio audioSuelto = new SistemaDeAudio(otroRegistro);
        try {
            reproductorSuelto.encender();
            reproductorSuelto.reproducir();
        } catch (IllegalStateException error) {
            Consola.info("reproducir() antes de cargar(...) -> " + error.getMessage());
        }
        try {
            audioSuelto.ajustarVolumen(35);
        } catch (IllegalStateException error) {
            Consola.info("ajustarVolumen(35) antes de encender() -> " + error.getMessage());
        }

        // 4) Los subsistemas siguen disponibles para usos avanzados.
        Consola.subtitulo("La fachada no encierra a los subsistemas");
        cine.iniciarPelicula(PELICULA);
        audio.ajustarVolumen(60);
        Consola.info("Un usuario avanzado sube el volumen directamente en SistemaDeAudio: volumen "
                + audio.obtenerVolumen());
        Consola.info("La fachada simplifica el caso común; cada subsistema conserva su propia responsabilidad.");
    }

    /**
     * Imprime las acciones numeradas en el orden en que ocurrieron.
     *
     * @param acciones acciones registradas
     */
    private static void mostrarAcciones(List<String> acciones) {
        for (int i = 0; i < acciones.size(); i++) {
            Consola.paso(i + 1, acciones.get(i));
        }
    }
}

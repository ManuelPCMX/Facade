package rpg.pruebas;

import rpg.patrones.fachada.FachadaCineEnCasa;
import rpg.patrones.fachada.subsistemas.Proyector;
import rpg.patrones.fachada.subsistemas.RegistroDeAcciones;
import rpg.patrones.fachada.subsistemas.ReproductorDePeliculas;
import rpg.patrones.fachada.subsistemas.SistemaDeAudio;
import rpg.patrones.fachada.subsistemas.SistemaDeLuces;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import static rpg.pruebas.Verificador.esVerdadero;
import static rpg.pruebas.Verificador.lanzaExcepcion;
import static rpg.pruebas.Verificador.sonIguales;

/**
 * Pruebas del patrón <b>Facade</b> ({@link FachadaCineEnCasa} y sus subsistemas).
 */
public final class PruebasFachada {

    private PruebasFachada() {
    }

    /** Cine armado con un registro compartido. */
    private static final class Sala {
        final RegistroDeAcciones registro = new RegistroDeAcciones();
        final SistemaDeLuces luces = new SistemaDeLuces(registro);
        final Proyector proyector = new Proyector(registro);
        final SistemaDeAudio audio = new SistemaDeAudio(registro);
        final ReproductorDePeliculas reproductor = new ReproductorDePeliculas(registro);
        final FachadaCineEnCasa cine = new FachadaCineEnCasa(luces, proyector, audio, reproductor);
    }

    /**
     * Ejecuta todas las pruebas del patrón.
     *
     * @param v verificador que acumula los resultados
     */
    public static void ejecutar(Verificador v) {
        v.grupo("Facade - FachadaCineEnCasa");

        v.prueba("la fachada ofrece una interfaz simple: dos operaciones públicas", () -> {
            List<String> publicos = new ArrayList<>();
            for (Method metodo : FachadaCineEnCasa.class.getDeclaredMethods()) {
                if (Modifier.isPublic(metodo.getModifiers())) {
                    publicos.add(metodo.getName());
                }
            }
            sonIguales(2, publicos.size());
            esVerdadero(publicos.contains("iniciarPelicula") && publicos.contains("terminarPelicula"), "operaciones del caso de uso");
        });

        v.prueba("iniciarPelicula coordina 10 acciones en el orden correcto", () -> {
            Sala sala = new Sala();
            sala.cine.iniciarPelicula("Prueba");
            sonIguales(List.of(
                    "[Luces] atenuar al 10 %",
                    "[Video] encender proyector",
                    "[Video] seleccionar entrada HDMI 1",
                    "[Video] formato panorámico 21:9",
                    "[Audio] encender amplificador",
                    "[Audio] modo envolvente 5.1",
                    "[Audio] volumen 35",
                    "[Reproductor] encender",
                    "[Reproductor] cargar «Prueba»",
                    "[Reproductor] reproducir «Prueba»"), sala.registro.obtenerAcciones());
        });

        v.prueba("iniciarPelicula delega en los cuatro subsistemas y deja la sala lista", () -> {
            Sala sala = new Sala();
            String resultado = sala.cine.iniciarPelicula("Prueba");
            sonIguales(10, sala.luces.obtenerIntensidad());
            esVerdadero(sala.proyector.estaEncendido(), "proyector encendido");
            sonIguales(35, sala.audio.obtenerVolumen());
            esVerdadero(sala.reproductor.estaReproduciendo(), "reproduciendo");
            esVerdadero(resultado.startsWith("Reproduciendo «Prueba»"), "resultado comprensible");
        });

        v.prueba("terminarPelicula apaga en orden inverso y enciende las luces", () -> {
            Sala sala = new Sala();
            sala.cine.iniciarPelicula("Prueba");
            sala.registro.limpiar();
            sala.cine.terminarPelicula();
            sonIguales(List.of("[Reproductor] detener", "[Reproductor] apagar", "[Audio] apagar amplificador",
                    "[Video] apagar proyector", "[Luces] encender al 100 %"), sala.registro.obtenerAcciones());
            sonIguales(100, sala.luces.obtenerIntensidad());
            esVerdadero(!sala.proyector.estaEncendido() && !sala.audio.estaEncendido(), "equipos apagados");
        });

        v.prueba("sin fachada, el orden equivocado falla: reproducir sin cargar", () -> {
            ReproductorDePeliculas reproductor = new ReproductorDePeliculas(new RegistroDeAcciones());
            reproductor.encender();
            lanzaExcepcion(IllegalStateException.class, reproductor::reproducir);
        });

        v.prueba("sin fachada, el orden equivocado falla: volumen o entrada con el equipo apagado", () -> {
            lanzaExcepcion(IllegalStateException.class, () -> new SistemaDeAudio(new RegistroDeAcciones()).ajustarVolumen(30));
            lanzaExcepcion(IllegalStateException.class, () -> new Proyector(new RegistroDeAcciones()).seleccionarEntrada("HDMI 1"));
        });

        v.prueba("cada subsistema conserva una responsabilidad concreta y no conoce a los demás", () -> {
            for (Class<?> clase : List.of(SistemaDeLuces.class, Proyector.class, SistemaDeAudio.class, ReproductorDePeliculas.class)) {
                for (java.lang.reflect.Field campo : clase.getDeclaredFields()) {
                    Class<?> tipo = campo.getType();
                    esVerdadero(tipo != SistemaDeLuces.class && tipo != Proyector.class && tipo != SistemaDeAudio.class
                            && tipo != ReproductorDePeliculas.class && tipo != FachadaCineEnCasa.class,
                            clase.getSimpleName() + " no debería depender de otro subsistema");
                }
            }
        });

        v.prueba("los subsistemas siguen disponibles para usos avanzados", () -> {
            Sala sala = new Sala();
            sala.cine.iniciarPelicula("Prueba");
            sala.audio.ajustarVolumen(60);
            sonIguales(60, sala.audio.obtenerVolumen());
        });

        v.prueba("validaciones: título vacío y subsistema faltante", () -> {
            lanzaExcepcion(IllegalArgumentException.class, () -> new Sala().cine.iniciarPelicula(" "));
            lanzaExcepcion(IllegalArgumentException.class, () -> new FachadaCineEnCasa(null, null, null, null));
            lanzaExcepcion(IllegalArgumentException.class, () -> new SistemaDeLuces(new RegistroDeAcciones()).atenuar(150));
        });
    }
}

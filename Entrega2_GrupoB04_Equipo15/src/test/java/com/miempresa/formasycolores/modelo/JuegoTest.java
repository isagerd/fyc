package com.miempresa.formasycolores.modelo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Juego.
 *
 * @author Equipo 15 - Grupo B04
 */
class JuegoTest {

    private Juego juego;

    @BeforeEach
    void setUp() {
        juego = new Juego("Isabel");
    }

    @Test
    void testConstructor() {
        // Prueba positiva: constructor válido
        assertNotNull(juego);
        assertNotNull(juego.getJugador());
        assertEquals("Isabel", juego.getJugador().getNombre());
        assertEquals(0, juego.getJugador().getPuntaje());
        assertFalse(juego.juegoTerminado());
    }

    @Test
    void testGetNumeroTotalRondas() {
        assertEquals(5, juego.getNumeroTotalRondas());
    }

    @Test
    void testGetIndiceRondaActual() {
        assertEquals(0, juego.getIndiceRondaActual());
    }

    @Test
    void testGetRondaActual() {
        // Prueba positiva: obtener la primera ronda
        Ronda ronda = juego.getRondaActual();
        assertNotNull(ronda);
        assertEquals(1, ronda.getNumeroRonda());
    }

    @Test
    void testGetRondaActualCuandoJuegoTerminado() {
        // Prueba negativa: cuando el juego termina, getRondaActual debe retornar null
        completarTodasLasRondas();
        assertNull(juego.getRondaActual());
    }

    @Test
    void testProcesarRespuestaCorrecta() {
        // Prueba positiva: procesar respuesta correcta
        Ronda ronda = juego.getRondaActual();
        Opcion opcionCorrecta = ronda.getOpcionCorrecta();

        boolean resultado = juego.procesarRespuesta(opcionCorrecta);

        assertTrue(resultado);
        assertEquals(10, juego.getJugador().getPuntaje());
        assertEquals(1, juego.getIndiceRondaActual());
    }

    @Test
    void testProcesarRespuestaIncorrecta() {
        // Prueba negativa: procesar respuesta incorrecta
        Ronda ronda = juego.getRondaActual();
        Opcion opcionCorrecta = ronda.getOpcionCorrecta();

        // Buscar una opción incorrecta
        Opcion opcionIncorrecta = ronda.getOpciones().stream()
                .filter(op -> !op.equals(opcionCorrecta))
                .findFirst()
                .orElse(null);

        assertNotNull(opcionIncorrecta);
        boolean resultado = juego.procesarRespuesta(opcionIncorrecta);

        assertFalse(resultado);
        assertEquals(0, juego.getJugador().getPuntaje());
        assertEquals(0, juego.getIndiceRondaActual()); // No avanza de ronda
    }

    @Test
    void testJuegoTerminadoInicial() {
        // Al inicio el juego no está terminado
        assertFalse(juego.juegoTerminado());
    }

    @Test
    void testJuegoTerminadoDespuesDeCompletarRondas() {
        // Prueba positiva: el juego termina después de completar 5 rondas
        completarTodasLasRondas();
        assertTrue(juego.juegoTerminado());
    }

    @Test
    void testAcumulacionPuntaje() {
        // Prueba: el puntaje se acumula correctamente
        completarTodasLasRondas();
        assertEquals(50, juego.getJugador().getPuntaje());
    }

    @Test
    void testReiniciarJuego() {
        // Prueba positiva: reiniciar el juego
        completarTodasLasRondas();
        assertEquals(50, juego.getJugador().getPuntaje());
        assertTrue(juego.juegoTerminado());

        juego.reiniciar();

        assertEquals(0, juego.getJugador().getPuntaje());
        assertFalse(juego.juegoTerminado());
        assertEquals(0, juego.getIndiceRondaActual());
        assertNotNull(juego.getRondaActual());
    }

    @Test
    void testGetJugador() {
        Jugador jugador = juego.getJugador();
        assertNotNull(jugador);
        assertEquals("Isabel", jugador.getNombre());
    }

    @Test
    void testProgresionRondas() {
        // Verificar que las rondas progresan de 1 a 5
        for (int i = 1; i <= 5; i++) {
            assertFalse(juego.juegoTerminado());
            Ronda ronda = juego.getRondaActual();
            assertEquals(i, ronda.getNumeroRonda());

            // Completar la ronda
            juego.procesarRespuesta(ronda.getOpcionCorrecta());
        }

        assertTrue(juego.juegoTerminado());
    }

    @Test
    void testProcesarRespuestaCuandoJuegoTerminado() {
        // Prueba negativa: procesar respuesta cuando el juego ya terminó
        completarTodasLasRondas();

        Opcion cualquierOpcion = new Opcion(Figura.CIRCULO, Color.ROJO);
        boolean resultado = juego.procesarRespuesta(cualquierOpcion);

        assertFalse(resultado);
    }

    @Test
    void testRondasTienenOpcionesValidas() {
        // Verificar que cada ronda tiene 9 opciones (3 figuras x 3 colores)
        for (int i = 0; i < 5; i++) {
            Ronda ronda = juego.getRondaActual();
            assertNotNull(ronda);
            assertEquals(9, ronda.getOpciones().size());

            // Completar la ronda para avanzar
            juego.procesarRespuesta(ronda.getOpcionCorrecta());
        }
    }

    @Test
    void testMultiplesIntentosEnUnaRonda() {
        // Prueba: múltiples intentos incorrectos no suman puntos
        Ronda ronda = juego.getRondaActual();
        Opcion correcta = ronda.getOpcionCorrecta();

        // Buscar opciones incorrectas
        Opcion incorrecta1 = ronda.getOpciones().stream()
                .filter(op -> !op.equals(correcta))
                .findFirst()
                .orElse(null);

        // Intentos incorrectos
        juego.procesarRespuesta(incorrecta1);
        assertEquals(0, juego.getJugador().getPuntaje());

        juego.procesarRespuesta(incorrecta1);
        assertEquals(0, juego.getJugador().getPuntaje());

        // Intento correcto
        juego.procesarRespuesta(correcta);
        assertEquals(10, juego.getJugador().getPuntaje());
    }

    // Método auxiliar para completar todas las rondas
    private void completarTodasLasRondas() {
        while (!juego.juegoTerminado()) {
            Ronda ronda = juego.getRondaActual();
            juego.procesarRespuesta(ronda.getOpcionCorrecta());
        }
    }
}
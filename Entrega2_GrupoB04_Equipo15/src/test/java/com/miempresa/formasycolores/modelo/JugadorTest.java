package com.miempresa.formasycolores.modelo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Jugador.
 *
 * @author Equipo 15 - Grupo B04
 */
class JugadorTest {

    private Jugador jugador;

    @BeforeEach
    void setUp() {
        jugador = new Jugador("Isabel");
    }

    @Test
    void testConstructor() {
        // Prueba positiva: constructor válido
        assertNotNull(jugador);
        assertEquals("Isabel", jugador.getNombre());
        assertEquals(0, jugador.getPuntaje());
    }

    @Test
    void testGetNombre() {
        assertEquals("Isabel", jugador.getNombre());
    }

    @Test
    void testSetNombre() {
        jugador.setNombre("Braham");
        assertEquals("Braham", jugador.getNombre());
    }

    @Test
    void testGetPuntajeInicial() {
        // El puntaje inicial debe ser 0
        assertEquals(0, jugador.getPuntaje());
    }

    @Test
    void testAgregarPuntos() {
        // Prueba positiva: agregar puntos correctamente
        jugador.agregarPuntos(10);
        assertEquals(10, jugador.getPuntaje());

        jugador.agregarPuntos(20);
        assertEquals(30, jugador.getPuntaje());

        jugador.agregarPuntos(15);
        assertEquals(45, jugador.getPuntaje());
    }

    @Test
    void testAgregarPuntosCero() {
        // Prueba: agregar 0 puntos no debe cambiar el puntaje
        jugador.agregarPuntos(0);
        assertEquals(0, jugador.getPuntaje());
    }

    @Test
    void testAgregarPuntosNegativos() {
        // Prueba negativa: agregar puntos negativos (técnicamente resta)
        jugador.agregarPuntos(20);
        jugador.agregarPuntos(-5);
        assertEquals(15, jugador.getPuntaje());
    }

    @Test
    void testReiniciarPuntaje() {
        // Prueba positiva: reiniciar puntaje
        jugador.agregarPuntos(50);
        assertEquals(50, jugador.getPuntaje());

        jugador.reiniciarPuntaje();
        assertEquals(0, jugador.getPuntaje());
    }

    @Test
    void testReiniciarPuntajeDesdeVacio() {
        // Reiniciar puntaje cuando ya es 0
        jugador.reiniciarPuntaje();
        assertEquals(0, jugador.getPuntaje());
    }

    @Test
    void testToString() {
        assertEquals("Jugador: Isabel | Puntaje: 0", jugador.toString());

        jugador.agregarPuntos(30);
        assertEquals("Jugador: Isabel | Puntaje: 30", jugador.toString());
    }

    @Test
    void testAcumulacionPuntaje() {
        // Prueba de acumulación múltiple de puntos
        for (int i = 0; i < 5; i++) {
            jugador.agregarPuntos(10);
        }
        assertEquals(50, jugador.getPuntaje());
    }

    @Test
    void testCambiarNombreYMantenerPuntaje() {
        // Verificar que cambiar el nombre no afecta el puntaje
        jugador.agregarPuntos(25);
        jugador.setNombre("Andrés");

        assertEquals("Andrés", jugador.getNombre());
        assertEquals(25, jugador.getPuntaje());
    }
}
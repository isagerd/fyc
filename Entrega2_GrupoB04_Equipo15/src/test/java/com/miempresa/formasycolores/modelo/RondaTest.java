package com.miempresa.formasycolores.modelo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Pruebas unitarias para la clase Ronda.
 *
 * @author Equipo 15 - Grupo B04
 */
class RondaTest {

    private Ronda ronda;
    private Opcion opcionCorrecta;
    private Opcion opcionIncorrecta;
    private List<Opcion> opciones;

    @BeforeEach
    void setUp() {
        opcionCorrecta = new Opcion(Figura.CIRCULO, Color.ROJO);
        opcionIncorrecta = new Opcion(Figura.CUADRADO, Color.AZUL);

        opciones = new ArrayList<>();
        opciones.add(opcionCorrecta);
        opciones.add(opcionIncorrecta);
        opciones.add(new Opcion(Figura.TRIANGULO, Color.VERDE));

        ronda = new Ronda(1, opcionCorrecta, opciones);
    }

    @Test
    void testConstructor() {
        assertNotNull(ronda);
        assertEquals(1, ronda.getNumeroRonda());
        assertEquals(opcionCorrecta, ronda.getOpcionCorrecta());
        assertEquals(3, ronda.getOpciones().size());
        assertFalse(ronda.isCompletada());
        assertEquals(0, ronda.getIntentos());
    }

    @Test
    void testVerificarRespuestaCorrecta() {
        // Prueba positiva: respuesta correcta
        boolean resultado = ronda.verificarRespuesta(opcionCorrecta);

        assertTrue(resultado);
        assertTrue(ronda.isCompletada());
        assertEquals(1, ronda.getIntentos());
    }

    @Test
    void testVerificarRespuestaIncorrecta() {
        // Prueba negativa: respuesta incorrecta
        boolean resultado = ronda.verificarRespuesta(opcionIncorrecta);

        assertFalse(resultado);
        assertFalse(ronda.isCompletada());
        assertEquals(1, ronda.getIntentos());
    }

    @Test
    void testMultiplesIntentos() {
        // Prueba: varios intentos incorrectos seguidos de uno correcto
        assertFalse(ronda.verificarRespuesta(opcionIncorrecta));
        assertEquals(1, ronda.getIntentos());
        assertFalse(ronda.isCompletada());

        assertFalse(ronda.verificarRespuesta(opcionIncorrecta));
        assertEquals(2, ronda.getIntentos());
        assertFalse(ronda.isCompletada());

        assertTrue(ronda.verificarRespuesta(opcionCorrecta));
        assertEquals(3, ronda.getIntentos());
        assertTrue(ronda.isCompletada());
    }

    @Test
    void testGetNumeroRonda() {
        assertEquals(1, ronda.getNumeroRonda());

        Ronda ronda2 = new Ronda(5, opcionCorrecta, opciones);
        assertEquals(5, ronda2.getNumeroRonda());
    }

    @Test
    void testGetOpcionCorrecta() {
        assertEquals(opcionCorrecta, ronda.getOpcionCorrecta());
    }

    @Test
    void testGetOpciones() {
        List<Opcion> opcionesObtenidas = ronda.getOpciones();
        assertEquals(3, opcionesObtenidas.size());
        assertTrue(opcionesObtenidas.contains(opcionCorrecta));
        assertTrue(opcionesObtenidas.contains(opcionIncorrecta));
    }

    @Test
    void testGetOpcionesInmutable() {
        // Prueba negativa: la lista devuelta debe ser inmutable
        List<Opcion> opcionesObtenidas = ronda.getOpciones();

        assertThrows(UnsupportedOperationException.class, () -> {
            opcionesObtenidas.add(new Opcion(Figura.CIRCULO, Color.VERDE));
        });
    }

    @Test
    void testEstadoInicialRonda() {
        // Verificar estado inicial
        assertEquals(0, ronda.getIntentos());
        assertFalse(ronda.isCompletada());
    }
}
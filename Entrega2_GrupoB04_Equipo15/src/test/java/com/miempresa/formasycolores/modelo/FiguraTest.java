package com.miempresa.formasycolores.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Figura.
 *
 * @author Equipo 15 - Grupo B04
 */
class FiguraTest {

    @Test
    void testGetNombre() {
        assertEquals("Círculo", Figura.CIRCULO.getNombre());
        assertEquals("Cuadrado", Figura.CUADRADO.getNombre());
        assertEquals("Triángulo", Figura.TRIANGULO.getNombre());
    }

    @Test
    void testToString() {
        assertEquals("Círculo", Figura.CIRCULO.toString());
        assertEquals("Cuadrado", Figura.CUADRADO.toString());
        assertEquals("Triángulo", Figura.TRIANGULO.toString());
    }

    @Test
    void testValuesLength() {
        // Verifica que hay exactamente 3 figuras
        assertEquals(3, Figura.values().length);
    }

    @Test
    void testValueOf() {
        // Prueba positiva: valor válido
        assertEquals(Figura.CIRCULO, Figura.valueOf("CIRCULO"));
        assertEquals(Figura.CUADRADO, Figura.valueOf("CUADRADO"));
        assertEquals(Figura.TRIANGULO, Figura.valueOf("TRIANGULO"));
    }

    @Test
    void testValueOfInvalido() {
        // Prueba negativa: valor inválido debe lanzar excepción
        assertThrows(IllegalArgumentException.class, () -> {
            Figura.valueOf("INVALIDO");
        });
    }
}
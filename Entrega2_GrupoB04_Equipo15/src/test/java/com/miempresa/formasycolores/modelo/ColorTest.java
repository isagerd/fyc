package com.miempresa.formasycolores.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Color.
 *
 * @author Equipo 15 - Grupo B04
 */
class ColorTest {

    @Test
    void testGetNombre() {
        assertEquals("Rojo", Color.ROJO.getNombre());
        assertEquals("Verde", Color.VERDE.getNombre());
        assertEquals("Azul", Color.AZUL.getNombre());
    }

    @Test
    void testToString() {
        assertEquals("Rojo", Color.ROJO.toString());
        assertEquals("Verde", Color.VERDE.toString());
        assertEquals("Azul", Color.AZUL.toString());
    }

    @Test
    void testValuesLength() {
        // Verifica que hay exactamente 3 colores
        assertEquals(3, Color.values().length);
    }

    @Test
    void testValueOf() {
        // Prueba positiva: valor válido
        assertEquals(Color.ROJO, Color.valueOf("ROJO"));
        assertEquals(Color.VERDE, Color.valueOf("VERDE"));
        assertEquals(Color.AZUL, Color.valueOf("AZUL"));
    }

    @Test
    void testValueOfInvalido() {
        // Prueba negativa: valor inválido debe lanzar excepción
        assertThrows(IllegalArgumentException.class, () -> {
            Color.valueOf("AMARILLO");
        });
    }
}
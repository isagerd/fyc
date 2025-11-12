package com.miempresa.formasycolores.modelo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Opcion.
 *
 * @author Equipo 15 - Grupo B04
 */
class OpcionTest {

    private Opcion opcion1;
    private Opcion opcion2;
    private Opcion opcion3;

    @BeforeEach
    void setUp() {
        opcion1 = new Opcion(Figura.CIRCULO, Color.ROJO);
        opcion2 = new Opcion(Figura.CIRCULO, Color.ROJO);
        opcion3 = new Opcion(Figura.CUADRADO, Color.AZUL);
    }

    @Test
    void testConstructor() {
        // Prueba positiva: constructor válido
        assertNotNull(opcion1);
        assertEquals(Figura.CIRCULO, opcion1.getFigura());
        assertEquals(Color.ROJO, opcion1.getColor());
    }

    @Test
    void testGetFigura() {
        assertEquals(Figura.CIRCULO, opcion1.getFigura());
        assertEquals(Figura.CUADRADO, opcion3.getFigura());
    }

    @Test
    void testGetColor() {
        assertEquals(Color.ROJO, opcion1.getColor());
        assertEquals(Color.AZUL, opcion3.getColor());
    }

    @Test
    void testEqualsOpcionesIguales() {
        // Prueba positiva: dos opciones con misma figura y color son iguales
        assertEquals(opcion1, opcion2);
    }

    @Test
    void testEqualsOpcionesDiferentes() {
        // Prueba negativa: opciones diferentes no son iguales
        assertNotEquals(opcion1, opcion3);
    }

    @Test
    void testEqualsMismaInstancia() {
        // Prueba positiva: una opción es igual a sí misma
        assertEquals(opcion1, opcion1);
    }

    @Test
    void testEqualsConNull() {
        // Prueba negativa: una opción no es igual a null
        assertNotEquals(null, opcion1);
    }

    @Test
    void testHashCode() {
        // Opciones iguales deben tener el mismo hashCode
        assertEquals(opcion1.hashCode(), opcion2.hashCode());
    }

    @Test
    void testHashCodeDiferente() {
        // Prueba negativa: opciones diferentes deberían tener hashCode diferente
        assertNotEquals(opcion1.hashCode(), opcion3.hashCode());
    }

    @Test
    void testToString() {
        assertEquals("Círculo Rojo", opcion1.toString());
        assertEquals("Cuadrado Azul", opcion3.toString());
    }
}
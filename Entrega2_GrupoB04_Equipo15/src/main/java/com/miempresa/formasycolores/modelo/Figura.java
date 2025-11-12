package com.miempresa.formasycolores.modelo;

/**
 * Representa una figura geométrica del juego.
 * Las figuras disponibles son: CÍRCULO, CUADRADO y TRIÁNGULO.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public enum Figura {
    CIRCULO("Círculo"),
    CUADRADO("Cuadrado"),
    TRIANGULO("Triángulo");

    private final String nombre;

    /**
     * Constructor de la figura.
     *
     * @param nombre Nombre descriptivo de la figura
     */
    Figura(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre de la figura.
     *
     * @return Nombre de la figura
     */
    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
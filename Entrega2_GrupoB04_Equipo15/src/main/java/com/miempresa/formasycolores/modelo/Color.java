package com.miempresa.formasycolores.modelo;

/**
 * Representa un color disponible en el juego.
 * Los colores disponibles son: ROJO, VERDE y AZUL.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public enum Color {
    ROJO("Rojo"),
    VERDE("Verde"),
    AZUL("Azul");

    private final String nombre;

    /**
     * Constructor del color.
     *
     * @param nombre Nombre descriptivo del color
     */
    Color(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre del color.
     *
     * @return Nombre del color
     */
    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
package com.miempresa.formasycolores.modelo;

import java.util.Objects;

/**
 * Representa una opción del juego, que es una combinación de figura y color.
 * Por ejemplo: Círculo Rojo, Triángulo Verde, etc.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public class Opcion {
    private final Figura figura;
    private final Color color;

    /**
     * Constructor de una opción.
     *
     * @param figura La figura geométrica de la opción
     * @param color El color de la opción
     */
    public Opcion(Figura figura, Color color) {
        this.figura = figura;
        this.color = color;
    }

    /**
     * Obtiene la figura de esta opción.
     *
     * @return La figura
     */
    public Figura getFigura() {
        return figura;
    }

    /**
     * Obtiene el color de esta opción.
     *
     * @return El color
     */
    public Color getColor() {
        return color;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Opcion opcion = (Opcion) o;
        return figura == opcion.figura && color == opcion.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(figura, color);
    }

    @Override
    public String toString() {
        return figura.getNombre() + " " + color.getNombre();
    }
}
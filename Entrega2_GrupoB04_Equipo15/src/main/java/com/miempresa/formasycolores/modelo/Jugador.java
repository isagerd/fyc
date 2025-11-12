package com.miempresa.formasycolores.modelo;

/**
 * Representa al jugador del juego.
 * Mantiene el puntaje acumulado durante las rondas.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public class Jugador {
    private String nombre;
    private int puntaje;

    /**
     * Constructor del jugador.
     *
     * @param nombre Nombre del jugador
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntaje = 0;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return Nombre del jugador
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del jugador.
     *
     * @param nombre Nuevo nombre del jugador
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el puntaje actual del jugador.
     *
     * @return Puntaje acumulado
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Agrega puntos al puntaje del jugador.
     *
     * @param puntos Cantidad de puntos a agregar
     */
    public void agregarPuntos(int puntos) {
        this.puntaje += puntos;
    }

    /**
     * Reinicia el puntaje del jugador a cero.
     */
    public void reiniciarPuntaje() {
        this.puntaje = 0;
    }

    @Override
    public String toString() {
        return "Jugador: " + nombre + " | Puntaje: " + puntaje;
    }
}
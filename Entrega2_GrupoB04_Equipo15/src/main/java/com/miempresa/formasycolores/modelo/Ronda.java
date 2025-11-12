package com.miempresa.formasycolores.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa una ronda del juego.
 * Cada ronda tiene una opción correcta (objetivo) y varias opciones para elegir.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public class Ronda {
    private final int numeroRonda;
    private final Opcion opcionCorrecta;
    private final List<Opcion> opciones;
    private int intentos;
    private boolean completada;

    /**
     * Constructor de una ronda.
     *
     * @param numeroRonda Número de la ronda (1-5)
     * @param opcionCorrecta La opción que el jugador debe seleccionar
     * @param opciones Lista de todas las opciones disponibles para elegir
     */
    public Ronda(int numeroRonda, Opcion opcionCorrecta, List<Opcion> opciones) {
        this.numeroRonda = numeroRonda;
        this.opcionCorrecta = opcionCorrecta;
        this.opciones = new ArrayList<>(opciones);
        this.intentos = 0;
        this.completada = false;
    }

    /**
     * Verifica si la opción seleccionada es correcta.
     *
     * @param opcionSeleccionada La opción que seleccionó el jugador
     * @return true si es correcta, false si no
     */
    public boolean verificarRespuesta(Opcion opcionSeleccionada) {
        intentos++;
        if (opcionCorrecta.equals(opcionSeleccionada)) {
            completada = true;
            return true;
        }
        return false;
    }

    /**
     * Obtiene el número de la ronda.
     *
     * @return Número de ronda
     */
    public int getNumeroRonda() {
        return numeroRonda;
    }

    /**
     * Obtiene la opción correcta de esta ronda.
     *
     * @return La opción correcta
     */
    public Opcion getOpcionCorrecta() {
        return opcionCorrecta;
    }

    /**
     * Obtiene todas las opciones disponibles en esta ronda.
     *
     * @return Lista de opciones
     */
    public List<Opcion> getOpciones() {
        return Collections.unmodifiableList(opciones);
    }

    /**
     * Obtiene el número de intentos realizados en esta ronda.
     *
     * @return Número de intentos
     */
    public int getIntentos() {
        return intentos;
    }

    /**
     * Verifica si la ronda fue completada exitosamente.
     *
     * @return true si fue completada, false si no
     */
    public boolean isCompletada() {
        return completada;
    }
}
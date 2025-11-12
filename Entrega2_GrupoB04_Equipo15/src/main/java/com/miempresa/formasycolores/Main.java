package com.miempresa.formasycolores;

import com.miempresa.formasycolores.juego.ControladorJuego;

/**
 * Clase principal que inicia el juego Formas & Colores.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public class Main {
    /**
     * Método principal que arranca la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        ControladorJuego controlador = new ControladorJuego();
        controlador.iniciar();
    }
}
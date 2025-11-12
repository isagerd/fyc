package com.miempresa.formasycolores.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Representa el juego completo de "Formas & Colores".
 * Gestiona las rondas, el jugador y la lógica principal del juego.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public class Juego {
    private static final int NUMERO_RONDAS = 5;
    private static final int PUNTOS_POR_ACIERTO = 10;
    private static final int NUMERO_OPCIONES = 9; // 3 figuras x 3 colores

    private final Jugador jugador;
    private final List<Ronda> rondas;
    private int rondaActual;
    private final Random random;

    /**
     * Constructor del juego.
     *
     * @param nombreJugador Nombre del jugador
     */
    public Juego(String nombreJugador) {
        this.jugador = new Jugador(nombreJugador);
        this.rondas = new ArrayList<>();
        this.rondaActual = 0;
        this.random = new Random();
        generarRondas();
    }

    /**
     * Genera las 5 rondas del juego con opciones aleatorias.
     */
    private void generarRondas() {
        List<Opcion> todasLasOpciones = generarTodasLasOpciones();

        for (int i = 1; i <= NUMERO_RONDAS; i++) {
            Collections.shuffle(todasLasOpciones, random);
            Opcion opcionCorrecta = todasLasOpciones.get(random.nextInt(todasLasOpciones.size()));
            Ronda ronda = new Ronda(i, opcionCorrecta, new ArrayList<>(todasLasOpciones));
            rondas.add(ronda);
        }
    }

    /**
     * Genera todas las combinaciones posibles de figura y color.
     *
     * @return Lista con las 9 opciones posibles
     */
    private List<Opcion> generarTodasLasOpciones() {
        List<Opcion> opciones = new ArrayList<>();
        for (Figura figura : Figura.values()) {
            for (Color color : Color.values()) {
                opciones.add(new Opcion(figura, color));
            }
        }
        return opciones;
    }

    /**
     * Obtiene la ronda actual.
     *
     * @return La ronda actual o null si el juego terminó
     */
    public Ronda getRondaActual() {
        if (rondaActual < rondas.size()) {
            return rondas.get(rondaActual);
        }
        return null;
    }

    /**
     * Procesa la respuesta del jugador en la ronda actual.
     *
     * @param opcionSeleccionada La opción seleccionada por el jugador
     * @return true si la respuesta es correcta, false si no
     */
    public boolean procesarRespuesta(Opcion opcionSeleccionada) {
        Ronda ronda = getRondaActual();
        if (ronda == null) {
            return false;
        }

        boolean esCorrecto = ronda.verificarRespuesta(opcionSeleccionada);

        if (esCorrecto) {
            jugador.agregarPuntos(PUNTOS_POR_ACIERTO);
            rondaActual++;
        }

        return esCorrecto;
    }

    /**
     * Verifica si el juego ha terminado.
     *
     * @return true si todas las rondas fueron completadas, false si no
     */
    public boolean juegoTerminado() {
        return rondaActual >= NUMERO_RONDAS;
    }

    /**
     * Obtiene el jugador del juego.
     *
     * @return El jugador
     */
    public Jugador getJugador() {
        return jugador;
    }

    /**
     * Obtiene el número total de rondas del juego.
     *
     * @return Número total de rondas
     */
    public int getNumeroTotalRondas() {
        return NUMERO_RONDAS;
    }

    /**
     * Obtiene el índice de la ronda actual (0-4).
     *
     * @return Índice de la ronda actual
     */
    public int getIndiceRondaActual() {
        return rondaActual;
    }

    /**
     * Reinicia el juego, generando nuevas rondas y reiniciando el puntaje.
     */
    public void reiniciar() {
        rondas.clear();
        rondaActual = 0;
        jugador.reiniciarPuntaje();
        generarRondas();
    }
}
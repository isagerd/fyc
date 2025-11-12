package com.miempresa.formasycolores.juego;

import com.miempresa.formasycolores.modelo.*;

import java.util.List;
import java.util.Scanner;

/**
 * Controlador que gestiona la interacción con el usuario
 * y coordina la lógica del juego en consola.
 *
 * @author Equipo 15 - Grupo B04
 * @version 1.0
 */
public class ControladorJuego {
    private Juego juego;
    private final Scanner scanner;

    /**
     * Constructor del controlador.
     */
    public ControladorJuego() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia el juego y gestiona el flujo principal.
     */
    public void iniciar() {
        mostrarBienvenida();

        boolean jugarDeNuevo = true;
        while (jugarDeNuevo) {
            String nombreJugador = solicitarNombreJugador();
            juego = new Juego(nombreJugador);

            jugarPartida();

            jugarDeNuevo = preguntarJugarDeNuevo();
        }

        mostrarDespedida();
    }

    /**
     * Muestra el mensaje de bienvenida.
     */
    private void mostrarBienvenida() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   ¡BIENVENIDO A FORMAS & COLORES!     ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\n¡Prepárate para identificar figuras y colores!\n");
    }

    /**
     * Solicita el nombre del jugador.
     *
     * @return Nombre ingresado por el jugador
     */
    private String solicitarNombreJugador() {
        System.out.print("Por favor, ingresa tu nombre: ");
        return scanner.nextLine().trim();
    }

    /**
     * Ejecuta una partida completa del juego.
     */
    private void jugarPartida() {
        System.out.println("\n¡Comencemos, " + juego.getJugador().getNombre() + "!");
        System.out.println("Jugarás " + juego.getNumeroTotalRondas() + " rondas.");
        System.out.println("Cada acierto suma 10 puntos. ¡Buena suerte!\n");

        while (!juego.juegoTerminado()) {
            jugarRonda();
        }

        mostrarResultadoFinal();
    }

    /**
     * Ejecuta una ronda del juego.
     */
    private void jugarRonda() {
        Ronda ronda = juego.getRondaActual();

        System.out.println("═══════════════════════════════════════");
        System.out.println("RONDA " + ronda.getNumeroRonda() + " de " + juego.getNumeroTotalRondas());
        System.out.println("═══════════════════════════════════════");

        Opcion objetivo = ronda.getOpcionCorrecta();
        System.out.println("\n🎯 SELECCIONA: " + objetivo.getFigura().getNombre().toUpperCase()
                + " " + objetivo.getColor().getNombre().toUpperCase());

        boolean respuestaCorrecta = false;
        while (!respuestaCorrecta) {
            mostrarOpciones(ronda.getOpciones());
            int seleccion = leerSeleccion(ronda.getOpciones().size());

            if (seleccion == -1) {
                continue; // Selección inválida, volver a intentar
            }

            Opcion opcionSeleccionada = ronda.getOpciones().get(seleccion - 1);
            respuestaCorrecta = juego.procesarRespuesta(opcionSeleccionada);

            if (respuestaCorrecta) {
                mostrarMensajeAcierto();
            } else {
                mostrarMensajeError();
            }
        }

        System.out.println("Puntaje actual: " + juego.getJugador().getPuntaje() + " puntos\n");
    }

    /**
     * Muestra las opciones disponibles numeradas.
     *
     * @param opciones Lista de opciones a mostrar
     */
    private void mostrarOpciones(List<Opcion> opciones) {
        System.out.println("\nOpciones disponibles:");
        for (int i = 0; i < opciones.size(); i++) {
            System.out.printf("%d. %s%n", (i + 1), opciones.get(i));
        }
    }

    /**
     * Lee la selección del usuario.
     *
     * @param maxOpciones Número máximo de opciones
     * @return Número seleccionado o -1 si es inválido
     */
    private int leerSeleccion(int maxOpciones) {
        System.out.print("\nTu selección (1-" + maxOpciones + "): ");
        try {
            int seleccion = Integer.parseInt(scanner.nextLine().trim());
            if (seleccion < 1 || seleccion > maxOpciones) {
                System.out.println("❌ Por favor, ingresa un número entre 1 y " + maxOpciones);
                return -1;
            }
            return seleccion;
        } catch (NumberFormatException e) {
            System.out.println("❌ Por favor, ingresa un número válido");
            return -1;
        }
    }

    /**
     * Muestra un mensaje de acierto motivador.
     */
    private void mostrarMensajeAcierto() {
        String[] mensajes = {
                "✅ ¡CORRECTO! ¡Excelente trabajo!",
                "✅ ¡MUY BIEN! ¡Sigue así!",
                "✅ ¡PERFECTO! ¡Eres muy bueno!",
                "✅ ¡GENIAL! ¡Lo lograste!",
                "✅ ¡INCREÍBLE! ¡Vas muy bien!"
        };
        System.out.println("\n" + mensajes[(int)(Math.random() * mensajes.length)]);
        System.out.println("¡Ganaste 10 puntos!\n");
    }

    /**
     * Muestra un mensaje de error motivador.
     */
    private void mostrarMensajeError() {
        String[] mensajes = {
                "❌ Incorrecto. ¡Inténtalo de nuevo! Tú puedes.",
                "❌ No es esa. ¡Vamos, intenta otra vez!",
                "❌ Esa no es. ¡No te rindas, sigue intentando!",
                "❌ Casi. ¡Prueba con otra opción!"
        };
        System.out.println("\n" + mensajes[(int)(Math.random() * mensajes.length)] + "\n");
    }

    /**
     * Muestra el resultado final del juego.
     */
    private void mostrarResultadoFinal() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         ¡JUEGO TERMINADO!             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\n" + juego.getJugador());
        System.out.println("\n¡Felicidades por completar todas las rondas!");

        int puntaje = juego.getJugador().getPuntaje();
        if (puntaje == 50) {
            System.out.println("🌟 ¡PUNTAJE PERFECTO! ¡Eres un maestro!");
        } else if (puntaje >= 40) {
            System.out.println("🎉 ¡Excelente desempeño!");
        } else if (puntaje >= 30) {
            System.out.println("👍 ¡Buen trabajo!");
        } else {
            System.out.println("💪 ¡Sigue practicando, mejorarás!");
        }
    }

    /**
     * Pregunta si el jugador desea jugar de nuevo.
     *
     * @return true si desea jugar de nuevo, false si no
     */
    private boolean preguntarJugarDeNuevo() {
        System.out.print("\n¿Deseas jugar de nuevo? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
    }

    /**
     * Muestra el mensaje de despedida.
     */
    private void mostrarDespedida() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  ¡Gracias por jugar! Hasta pronto     ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
}
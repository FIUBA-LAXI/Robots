package org.tp1equipoLAXI.modelo;

import java.awt.*;

/*
 * Clase principal que orquesta la lógica del juego.
 * Administra el estado general: tablero, jugador, robots, nivel, y recursos recolectados.
 * Se encarga de procesar cada turno, manejar el avance de nivel,
 * verificar condiciones de fin del juego y reiniciar la partida.
 * También otorga teletransportaciones seguras al comenzar cada nivel.
 */
public class Juego {
    private Tablero tablero;
    private Jugador jugador;
    private Robot[] robots;
    private int nivelActual;
    private int recursosRecolectados;

    public Juego(int filas, int columnas, int numRobots, int nivelActual) {
        this.tablero = new Tablero(filas, columnas, 4);
        Point centro = tablero.obtenerCentro();
        this.jugador = new Jugador(centro.x, centro.y); // Posición inicial del jugador
        this.robots = new Robot[numRobots]; // Ejemplo: 5 robots
        this.nivelActual = nivelActual;
        this.recursosRecolectados = 0;
    }

    public void iniciarJuego() {
        // Lógica para iniciar el juego
    }

    public void procesarTurno() {
        // Lógica para procesar cada turno del juego
    }

    public void avanzarNivel() {
        // Lógica para avanzar al siguiente nivel
    }

    public void reiniciarJuego() {
        // Lógica para reiniciar el juego
    }
}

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
        tablero.inicializarRecolectables(); //hay q pasarlo a public mepa
    }

    public void procesarTurno() {
        // Lógica para procesar cada turno del juego
        // jugador.moverJugador(direccion, tablero); //q direccion iria? osea como la recibo??
        // Mover los robots (después de que el jugador se movió)
        for (Robot robot : robots) {
            robot.moverHaciaJugador(jugador, tablero);
        }
        // Jugador chocó con un robot?
        if (tablero.motor.hayColisionEntreJugadorYRobot(jugador, robots)) {
            // Si hay colisión, el jugador pierde o el juego reinicia
            reiniciarJuego();
            return; //????
        }
        // Recolectar si el jugador pisa un recurso VER SI ESTO PUEDE SER UN METODO DEL JUGADOR
        for (Recolectable diamante : tablero.getRecolectables()) {
            if (diamante != null && diamante.getX() == jugador.getX() && diamante.getY() == jugador.getY()) {
                jugador.aumentarPuntos(10); // ver cuanto va a valer el diamante
                recursosRecolectados++;
                // Eliminar el recolectable ????????
            }
            // Jugador chocó con un incendio?
            if (tablero.motor.hayColisionEntreIncendioYJugador(jugador, tablero.getIncendios())) {
                reiniciarJuego();
            }

            // robot vs robot?
            if (tablero.motor.hayColisionEntreRobots(robots)) {
                // hay q poner el incendio. algo asi como ¿crearIncendio?
            }

            // Si pasa esto, avanzo el nivel
            if (recursosRecolectados >= tablero.getRecolectables().length) {
                avanzarNivel();
            }

        }

    }

    public void avanzarNivel() {
        // Lógica para avanzar al siguiente nivel
    }

    public void reiniciarJuego() {
        // Lógica para reiniciar el juego
        // consultar: que se reinicie el juego implica que el jugador tenga q volver seleccionar el tablero y todo eso, o simplemente usamos el mismo tablero y reiniciamos todos los puntos obtenidos y etc?
    }
}

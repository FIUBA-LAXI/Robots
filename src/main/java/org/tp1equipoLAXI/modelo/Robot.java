package org.tp1equipoLAXI.modelo;

import java.util.List;
/*
 * Clase abstracta que representa a un robot dentro del juego.
 * Los robots se mueven automáticamente hacia la posición del jugador
 * después de cada movimiento de este.
 * Dependiendo del tipo, se moverán una o dos celdas por turno.
 * Existen dos subtipos: RobotLento (1x) y RobotRapido (2x),
 * implementados mediante polimorfismo.
 */
public abstract class Robot extends Posicion {
    private static int velocidad;

    public Robot(int x, int y, int velocidad) {
        super(x, y);
        Robot.velocidad = velocidad;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public abstract int getTipo();

    public abstract void moverHaciaJugador(Jugador jugador, Tablero tablero);

    public abstract List<int[]> obtenerPosicionesAlcanzables(Tablero tablero);
}

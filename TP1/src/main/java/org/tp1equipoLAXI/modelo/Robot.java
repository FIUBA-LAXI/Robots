package org.tp1equipoLAXI.modelo;
/*
 * Clase abstracta que representa a un robot dentro del juego.
 * Los robots se mueven automáticamente hacia la posición del jugador
 * después de cada movimiento de este.
 * Dependiendo del tipo, se moverán una o dos celdas por turno.
 * Existen dos subtipos: RobotLento (1x) y RobotRapido (2x),
 * implementados mediante polimorfismo.
 */
public abstract class Robot extends Posicion {

    public Robot(int posicion_x, int posicion_y) {
        super(posicion_x, posicion_y);
    }

    public abstract void moverHaciaJugador(Jugador jugador, Tablero tablero);
}

package org.tp1equipoLAXI.modelo;

import java.util.List;

import static org.tp1equipoLAXI.logica.ValidadorDeMovimiento.validarMovimientoPasoAPaso;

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
    protected static final int[][] DIRECCIONES_ADYACENTES = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1}, {0, 0}, {0, 1},
            {1, -1}, {1, 0}, {1, 1}
    };

    public Robot(int x, int y, int velocidad) {
        super(x, y);
        Robot.velocidad = velocidad;
    }

    public abstract int getTipo();

    public abstract void moverHaciaJugador(Jugador jugador, Tablero tablero);

    public abstract List<int[]> obtenerPosicionesAlcanzables(Tablero tablero);

    protected abstract int[] calcularPasosHaciaJugador(Jugador jugador);

    public int getVelocidad() {
        return velocidad;
    }

    protected void intentarMoverAPosicionPreferida(int destinoX, int destinoY, Tablero tablero) {
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), destinoX, destinoY)) {
            actualizarPosicion(destinoX, destinoY);
            return;
        }
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), destinoX, getY())) {
            actualizarPosicion(destinoX, getY());
            return;
        }
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), getX(), destinoY)) {
            actualizarPosicion(getX(), destinoY);
        }
    }

}

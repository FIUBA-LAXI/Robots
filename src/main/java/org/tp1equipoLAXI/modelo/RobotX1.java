package org.tp1equipoLAXI.modelo;

import java.util.ArrayList;
import java.util.List;

import static org.tp1equipoLAXI.logica.ValidadorDeMovimiento.validarMovimientoPasoAPaso;

public class RobotX1 extends Robot{
    public RobotX1(int x, int y) {
        super(x, y, 1);
    }

    @Override
    public int getTipo() {
        return 1;
    }

    @Override
    public void moverHaciaJugador(Jugador jugador, Tablero tablero) {
        int[] pasos = calcularPasosHaciaJugador(jugador);
        int destinoX = getX() + pasos[0];
        int destinoY = getY() + pasos[1];

        // Intentar el movimiento ideal (incluye diagonal)
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), destinoX, destinoY)) {
            actualizarPosicion(destinoX, destinoY);
            return;
        }

        // Intentar solo eje X
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), destinoX, getY())) {
            actualizarPosicion(destinoX, getY());
            return;
        }

        // Intentar solo eje Y
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), getX(), destinoY)) {
            actualizarPosicion(getX(), destinoY);
        }
    }

    private int[] calcularPasosHaciaJugador(Jugador jugador) {
        int dx = Integer.compare(jugador.getX(), getX());
        int dy = Integer.compare(jugador.getY(), getY());
        return new int[]{dx, dy}; // Sólo 1 paso en cada eje como máximo
    }

    @Override
    public List<int[]> obtenerPosicionesAlcanzables(Tablero tablero) {
        List<int[]> posiciones = new ArrayList<>();
        int[][] direcciones = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
        };

        for (int[] dir : direcciones) {
            int nuevaX = getX() + dir[0];
            int nuevaY = getY() + dir[1];
            if (validarMovimientoPasoAPaso(tablero, getX(), getY(), nuevaX, nuevaY)) {
                posiciones.add(new int[]{nuevaX, nuevaY});
            }
        }
        return posiciones;
    }
}

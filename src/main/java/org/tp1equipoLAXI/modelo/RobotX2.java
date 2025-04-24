package org.tp1equipoLAXI.modelo;

import java.util.ArrayList;
import java.util.List;

import static org.tp1equipoLAXI.logica.ValidadorDeMovimiento.validarMovimientoPasoAPaso;

public class RobotX2 extends Robot{
    public RobotX2(int x, int y) {
        super(x, y, 2);
    }

    @Override
    public int getTipo() {
        return 2;
    }

    @Override
    public void moverHaciaJugador(Jugador jugador, Tablero tablero) {
        int[] pasos = calcularPasosHaciaJugador(jugador);
        int destinoX = getX() + pasos[0];
        int destinoY = getY() + pasos[1];

        // Intentar el movimiento ideal
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), destinoX, destinoY)) {
            actualizarPosicion(destinoX, destinoY);
            return;
        }

        // Intentar eje X solo
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), destinoX, getY())) {
            actualizarPosicion(destinoX, getY());
            return;
        }

        // Intentar eje Y solo
        if (validarMovimientoPasoAPaso(tablero, getX(), getY(), getX(), destinoY)) {
            actualizarPosicion(getX(), destinoY);
        }
    }

    private int[] calcularPasosHaciaJugador(Jugador jugador) {
        int dx = Integer.compare(jugador.getX(), getX());
        int dy = Integer.compare(jugador.getY(), getY());

        int distanciaX = Math.abs(jugador.getX() - getX());
        int distanciaY = Math.abs(jugador.getY() - getY());

        int pasosX = (distanciaX >= 2) ? 2 * dx : dx;
        int pasosY = (distanciaY >= 2) ? 2 * dy : dy;

        return new int[]{pasosX, pasosY};
    }

    @Override
    public List<int[]> obtenerPosicionesAlcanzables(Tablero tablero) {
        List<int[]> posiciones = new ArrayList<>();

        int[] posiblesSaltos = {-2, -1, 0, 1, 2};

        for (int dx : posiblesSaltos) {
            for (int dy : posiblesSaltos) {
                if (dx == 0 && dy == 0) continue; // no quedarse en el lugar

                int nuevaX = getX() + dx;
                int nuevaY = getY() + dy;

                if (validarMovimientoPasoAPaso(tablero, getX(), getY(), nuevaX, nuevaY)) {
                        posiciones.add(new int[]{nuevaX, nuevaY});
                }
            }
        }

        return posiciones;
    }
}

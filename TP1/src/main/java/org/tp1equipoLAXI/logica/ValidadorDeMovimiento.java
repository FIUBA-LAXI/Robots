package org.tp1equipoLAXI.logica;
import org.tp1equipoLAXI.modelo.*;

import java.util.List;

public class ValidadorDeMovimiento {
    public static boolean validarMovimiento(Tablero tablero, int x, int y, Objeto objeto) {
        if (!tablero.estaDentroDelTablero(x, y)) {
            return false;
        }
        if (objeto == Objeto.ROBOT) {
            for (Recolectable r : tablero.getRecolectables()) {
                if (r.getX() == x && r.getY() == y) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean validarMovimientoPasoAPaso(Tablero tablero, int origenX, int origenY, int destinoX, int destinoY) {
        int pasos = Math.max(Math.abs(destinoX - origenX), Math.abs(destinoY - origenY));
        int dx = Integer.compare(destinoX, origenX);
        int dy = Integer.compare(destinoY, origenY);

        for (int i = 1; i <= pasos; i++) {
            int pasoX = origenX + i * dx;
            int pasoY = origenY + i * dy;
            if (!validarMovimiento(tablero, pasoX, pasoY, Objeto.ROBOT)) {
                return false;
            }
        }
        return true;
    }

    public boolean esTeletransportacionSegura(int x, int y, List<Robot> robots, Tablero tablero) {
        for (Robot robot : robots) {
            List<int[]> posiciones = robot.obtenerPosicionesAlcanzables(tablero);
            for (int[] posicion : posiciones) {
                if (posicion[0] == x && posicion[1] == y) {
                    return false;
                }
            }
        }
        return true;
    }
}

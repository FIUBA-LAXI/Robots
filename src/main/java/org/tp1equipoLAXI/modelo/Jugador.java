package org.tp1equipoLAXI.modelo;

import org.tp1equipoLAXI.logica.ValidadorDeMovimiento;
import java.util.List;

/*
 * Representa al jugador dentro del juego.
 * Tiene una posición actual en el tablero y una cantidad de usos de teletransportación segura.
 * El jugador puede moverse en las 8 direcciones posibles o teletransportarse
 * (a una celda aleatoria o a elección si tiene usos seguros).
 * Recolecta recursos al pisar celdas que los contengan.
 */
public class Jugador extends Posicion{
    private boolean muerto;
    private int puntaje;
    private int usosTeletransportacionSegura;

    public Jugador(int x, int y) {
        super(x, y);
        this.muerto = false;
        puntaje = 0;
        usosTeletransportacionSegura = 3;
    }

    public int getUsosTeletransportacionSegura() {
        return usosTeletransportacionSegura;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void aumentarPuntos(int puntosGanados) {
        puntaje += puntosGanados;
    }

    public void aumentarUsosTeletransportacion() {
        usosTeletransportacionSegura++;
    }

    public void teletransportarAleatorio(Tablero tablero, ValidadorDeMovimiento validador) {
        int nuevaX, nuevaY;
        do {
            nuevaX = (int) (Math.random() * tablero.getFilas());
            nuevaY = (int) (Math.random() * tablero.getColumnas());
        } while (!ValidadorDeMovimiento.validarMovimiento(tablero, nuevaX, nuevaY, Objeto.JUGADOR));
        actualizarPosicion(nuevaX, nuevaY);
    }
    public boolean teletransportarSegura(int x, int y, Tablero tablero, ValidadorDeMovimiento validador, List<Robot> robots) {
        boolean dentroDelTablero = ValidadorDeMovimiento.validarMovimiento(tablero, x, y, Objeto.JUGADOR);
        boolean segura = validador.esTeletransportacionSegura(x, y, robots, tablero);

        if (usosTeletransportacionSegura > 0 && dentroDelTablero && segura) {
            actualizarPosicion(x, y);
            usosTeletransportacionSegura--;
            return true;
        }
        return false;
    }

    public void moverJugador(Direccion direccion, Tablero tablero) {
        int x = getX();
        int y = getY();
        switch (direccion) {
            case ARRIBA:
                y++;
                break;
            case ABAJO:
                y--;
                break;
            case IZQUIERDA:
                x--;
                break;
            case DERECHA:
                x++;
                break;
            case DIAGONAL_ARRIBA_IZQUIERDA:
                x--;
                y++;
                break;
            case DIAGONAL_ARRIBA_DERECHA:
                x++;
                y++;
                break;
            case DIAGONAL_ABAJO_IZQUIERDA:
                x--;
                y--;
                break;
            case DIAGONAL_ABAJO_DERECHA:
                x++;
                y--;
                break;
        }
        if (ValidadorDeMovimiento.validarMovimiento(tablero, x, y, Objeto.JUGADOR)) {
            actualizarPosicion(x, y);
        }
    }

    public boolean isMuerto() {
        return muerto;
    }

    public void setMuerto(boolean muerto) {
        this.muerto = muerto;
    }
}
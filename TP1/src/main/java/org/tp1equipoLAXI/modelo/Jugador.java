package org.tp1equipoLAXI.modelo;
import java.util.ArrayList;
/*
 * Representa al jugador dentro del juego.
 * Tiene una posición actual en el tablero y una cantidad de usos de teletransportación segura.
 * El jugador puede moverse en las 8 direcciones posibles o teletransportarse
 * (a una celda aleatoria o a elección si tiene usos seguros).
 * Recolecta recursos al pisar celdas que los contengan.
 */
public class Jugador {
    private int puntos; //capaz no hace falta?
    private int usosTeletransportacionSegura;
    private Celda posicionActual;
    public enum Direccion {
        ARRIBA,
        ABAJO,
        IZQUIERDA,
        DERECHA,
        DIAGONAL_ARRIBA_IZQUIERDA,
        DIAGONAL_ARRIBA_DERECHA,
        DIAGONAL_ABAJO_IZQUIERDA,
        DIAGONAL_ABAJO_DERECHA
    } //ver estoo

    public Jugador(Celda posicionInicial) {
        posicionActual = posicionInicial;
        puntos = 0;
        usosTeletransportacionSegura = 0;
    }

    public Celda getPosicionActual() {
        return posicionActual;
    }

    public int getPuntos() {
        return puntos;
    }

    public void mover(Direccion direccion) {
        switch (direccion) {
            case ARRIBA:
                // mover hacia arriba
                break;
            case ABAJO:
                // mover hacia abajo
                break;
            case IZQUIERDA:
                // mover hacia izquierda
                break;
            case DERECHA:
                // mover hacia derecha
                break;
            case DIAGONAL_ARRIBA_IZQUIERDA:
                // mover diagonal arriba izquierda
                break;
            case DIAGONAL_ARRIBA_DERECHA:
                // mover diagonal arriba derecha
                break;
            case DIAGONAL_ABAJO_IZQUIERDA:
                // mover diagonal abajo izquierda
                break;
            case DIAGONAL_ABAJO_DERECHA:
                // mover diagonal abajo derecha
                break;
        }
    }
    public void teletransportarAleatorio(Tablero tablero) {
        int filaAleatoria = (int) (Math.random() * tablero.getFilas());
        int columnaAleatoria = (int) (Math.random() * tablero.getColumnas());
        posicionActual = tablero.getCelda(filaAleatoria, columnaAleatoria);
    }
    public void teletransportarSegura(Celda celdaDestino) {
        if (usosTeletransportacionSegura > 0) {
            posicionActual = celdaDestino;
            usosTeletransportacionSegura--;
        }
    }
    public void aumentarPuntos(int puntosGanados) {
        puntos += puntosGanados;
    }

    public void aumentarUsosTeletransportacion() {
        usosTeletransportacionSegura++;
    }

    public boolean usarTeletransportacionSegura() {
        if (usosTeletransportacionSegura > 0) {
            usosTeletransportacionSegura--;
            return true;
        }
        return false;
    }

    public int getUsosTeletransportacion() {
        return usosTeletransportacionSegura;
    }

}
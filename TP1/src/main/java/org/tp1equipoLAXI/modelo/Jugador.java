package org.tp1equipoLAXI.modelo;

/*
 * Representa al jugador dentro del juego.
 * Tiene una posición actual en el tablero y una cantidad de usos de teletransportación segura.
 * El jugador puede moverse en las 8 direcciones posibles o teletransportarse
 * (a una celda aleatoria o a elección si tiene usos seguros).
 * Recolecta recursos al pisar celdas que los contengan.
 */
public class Jugador extends Objeto{
    private int puntaje;
    private int usosTeletransportacionSegura;

    public Jugador(int posicion_x, int posicion_y) {
        super(posicion_x, posicion_y);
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

    public void teletransportarAleatorio(Tablero tablero) {
        int filaAleatoria = (int) (Math.random() * tablero.filas());
        int columnaAleatoria = (int) (Math.random() * tablero.columnas());
        actualizarPosicion(filaAleatoria, columnaAleatoria);
    }
    public boolean teletransportarSegura(int posicion_x, int posicion_y, Tablero tablero) {
        if (usosTeletransportacionSegura > 0 && tablero.validarMovimiento(posicion_x, posicion_y)) {
            actualizarPosicion(posicion_x, posicion_y);
            usosTeletransportacionSegura--;
            return true;
        }
        return false;
    }
}
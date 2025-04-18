package org.tp1equipoLAXI.modelo;

/*
 * Representa al jugador dentro del juego.
 * Tiene una posición actual en el tablero y una cantidad de usos de teletransportación segura.
 * El jugador puede moverse en las 8 direcciones posibles o teletransportarse
 * (a una celda aleatoria o a elección si tiene usos seguros).
 * Recolecta recursos al pisar celdas que los contengan.
 */
public class Jugador extends Posicion{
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
        int filaAleatoria = (int) (Math.random() * tablero.getFilas());
        int columnaAleatoria = (int) (Math.random() * tablero.getColumnas());
        actualizarPosicion(filaAleatoria, columnaAleatoria);
    }
    public boolean teletransportarSegura(int posicion_x, int posicion_y, Tablero tablero) {
        if (usosTeletransportacionSegura > 0 && tablero.validarMovimiento(posicion_x, posicion_y, Objeto.JUGADOR)) {
            actualizarPosicion(posicion_x, posicion_y);
            usosTeletransportacionSegura--;
            return true;
        }
        return false;
    }

    public void moverJugador(Direccion direccion, Tablero tablero) {
        int nueva_x = getX();
        int nueva_y = getY();
        switch (direccion) {
            case ARRIBA:
                nueva_y++;
                break;
            case ABAJO:
                nueva_y--;
                break;
            case IZQUIERDA:
                nueva_x--;
                break;
            case DERECHA:
                nueva_x++;
                break;
            case DIAGONAL_ARRIBA_IZQUIERDA:
                nueva_x--;
                nueva_y++;
                break;
            case DIAGONAL_ARRIBA_DERECHA:
                nueva_x++;
                nueva_y++;
                break;
            case DIAGONAL_ABAJO_IZQUIERDA:
                nueva_x--;
                nueva_y--;
                break;
            case DIAGONAL_ABAJO_DERECHA:
                nueva_x++;
                nueva_y--;
                break;
        }
        if (tablero.validarMovimiento(nueva_x, nueva_y, Objeto.JUGADOR)) {
            actualizarPosicion(nueva_x, nueva_y);
        }
    }
}
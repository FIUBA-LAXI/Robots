package org.tp1equipoLAXI.modelo;

public class Objeto extends Posicion{
    public Objeto(int posicion_x, int posicion_y) {
        super(posicion_x, posicion_y);
    }

    public void moverObjeto(Direccion direccion, Tablero tablero) {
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
        if (tablero.validarMovimiento(nueva_x, nueva_y)) {
            actualizarPosicion(nueva_x, nueva_y);
        }
    }
}

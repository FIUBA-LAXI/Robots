package org.tp1equipoLAXI.modelo;

public class RobotX1 extends Robot{
    public RobotX1(int posicion_x, int posicion_y) {
        super(posicion_x, posicion_y);
    }

    @Override
    public void moverHaciaJugador(Jugador jugador, Tablero tablero) {
        int nueva_x = getX();
        int nueva_y = getY();

        if (jugador.getX() > getX()) {
            nueva_x++;
        } else if (jugador.getX() < getX()) {
            nueva_x--;
        }

        if (jugador.getY() > getY()) {
            nueva_y++;
        } else if (jugador.getY() < getY()) {
            nueva_y--;
        }

        if (tablero.validarMovimiento(nueva_x, nueva_y, Objeto.ROBOT)) {
            actualizarPosicion(nueva_x, nueva_y);
        }
    }
}

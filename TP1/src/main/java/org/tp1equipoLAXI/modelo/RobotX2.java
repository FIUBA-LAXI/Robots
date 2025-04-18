package org.tp1equipoLAXI.modelo;

public class RobotX2 extends Robot{
    public RobotX2(int posicion_x, int posicion_y) {
        super(posicion_x, posicion_y);
    }

    @Override
    public void moverHaciaJugador(Jugador jugador, Tablero tablero) {
        int nueva_x = getX();
        int nueva_y = getY();

        if (jugador.getX() > getX()) {
            nueva_x += 2; // Mover dos celdas hacia la derecha
        } else if (jugador.getX() < getX()) {
            nueva_x -= 2; // Mover dos celdas hacia la izquierda
        }

        if (jugador.getY() > getY()) {
            nueva_y += 2; // Mover dos celdas hacia abajo
        } else if (jugador.getY() < getY()) {
            nueva_y -= 2; // Mover dos celdas hacia arriba
        }

        if (tablero.validarMovimiento(nueva_x, nueva_y, Objeto.ROBOT)) {
            actualizarPosicion(nueva_x, nueva_y);
        }
    }
}

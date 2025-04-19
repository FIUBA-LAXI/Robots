package org.tp1equipoLAXI.modelo;

public class RobotX1 extends Robot{
    public RobotX1(int posicionX, int posicionY) {
        super(posicionX, posicionY);
    }

    @Override
    public void moverHaciaJugador(Jugador jugador, Tablero tablero) {
        int[] pasos = calcularPasosHaciaJugador(jugador);
        int destinoX = getX() + pasos[0];
        int destinoY = getY() + pasos[1];

        // Intentar el movimiento ideal (incluye diagonal)
        if (validarMovimientoPasoAPaso(getX(), getY(), destinoX, destinoY, tablero)) {
            actualizarPosicion(destinoX, destinoY);
            return;
        }

        // Intentar solo eje X
        if (validarMovimientoPasoAPaso(getX(), getY(), destinoX, getY(), tablero)) {
            actualizarPosicion(destinoX, getY());
            return;
        }

        // Intentar solo eje Y
        if (validarMovimientoPasoAPaso(getX(), getY(), getX(), destinoY, tablero)) {
            actualizarPosicion(getX(), destinoY);
        }
    }

    private int[] calcularPasosHaciaJugador(Jugador jugador) {
        int dx = Integer.compare(jugador.getX(), getX());
        int dy = Integer.compare(jugador.getY(), getY());
        return new int[]{dx, dy}; // Sólo 1 paso en cada eje como máximo
    }
}

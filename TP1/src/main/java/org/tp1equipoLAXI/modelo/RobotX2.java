package org.tp1equipoLAXI.modelo;

public class RobotX2 extends Robot{
    public RobotX2(int posicionX, int posicionY) {
        super(posicionX, posicionY);
    }

    @Override
    public void moverHaciaJugador(Jugador jugador, Tablero tablero) {
        int[] pasos = calcularPasosHaciaJugador(jugador);
        int destinoX = getX() + pasos[0];
        int destinoY = getY() + pasos[1];

        // Intentar el movimiento ideal
        if (validarMovimientoPasoAPaso(getX(), getY(), destinoX, destinoY, tablero)) {
            actualizarPosicion(destinoX, destinoY);
            return;
        }

        // Intentar eje X solo
        if (validarMovimientoPasoAPaso(getX(), getY(), destinoX, getY(), tablero)) {
            actualizarPosicion(destinoX, getY());
            return;
        }

        // Intentar eje Y solo
        if (validarMovimientoPasoAPaso(getX(), getY(), getX(), destinoY, tablero)) {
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
}

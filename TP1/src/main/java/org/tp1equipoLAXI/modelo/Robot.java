package org.tp1equipoLAXI.modelo;
/*
 * Clase abstracta que representa a un robot dentro del juego.
 * Los robots se mueven automáticamente hacia la posición del jugador
 * después de cada movimiento de este.
 * Dependiendo del tipo, se moverán una o dos celdas por turno.
 * Existen dos subtipos: RobotLento (1x) y RobotRapido (2x),
 * implementados mediante polimorfismo.
 */
public abstract class Robot extends Posicion {

    public Robot(int posicionX, int posicionY) {
        super(posicionX, posicionY);
    }

    public abstract void moverHaciaJugador(Jugador jugador, Tablero tablero);

    /*
     * Valida que, por ejemplo el robot, no pueda atravesar a un recolectable
     * */
    public boolean validarMovimientoPasoAPaso(int origenX, int origenY, int destinoX, int destinoY, Tablero tablero) {
        int pasos = Math.max(Math.abs(destinoX - origenX), Math.abs(destinoY - origenY));
        int dx = Integer.compare(destinoX, origenX);
        int dy = Integer.compare(destinoY, origenY);

        for (int i = 1; i <= pasos; i++) {
            int pasoX = origenX + i * dx;
            int pasoY = origenY + i * dy;
            if (tablero.motor.hayColisionEntreIncendioYUnRobot(this, tablero.getIncendios())) {
                return false;
            }
            if (!tablero.validarMovimiento(pasoX, pasoY, Objeto.ROBOT)) {
                return false;
            }
        }

        return true;
    }
}

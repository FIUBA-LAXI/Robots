package org.tp1equipoLAXI.controlador;

import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.Vista;

public class Controlador {
    private final Juego juego;
    private final Vista vista;

    public Controlador(Juego juego, Vista vista) {
        this.juego = juego;
        this.vista = vista;
    }

    public void teleportRandom() {
        juego.getJugador().teletransportarAleatorio(juego.getTablero(), juego.getValidadorDeMovimiento());    // o como hayas definido
        vista.actualizar(juego);
    }

//    public void teleportSafe() {
//        juego.getJugador().teletransportarSegura(); esto no anda
//        vista.actualizar(juego);
//    }

    public void saltearTurno() {
        juego.procesarTurno(null);
        vista.actualizar(juego);
    }
    // métodos para mover con teclado, etc.
}

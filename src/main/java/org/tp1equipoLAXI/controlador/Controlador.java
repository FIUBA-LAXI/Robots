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

//    public void teleportSafe(){
//        juego.getJugador().teletransportarSegura();
//        vista.update();
//    }
    public void teleportRandom(){
        juego.getJugador().teletransportarAleatorio(juego.getTablero() , juego.getValidadorDeMovimiento());
        vista.vistaActualizar(juego);
    }
}

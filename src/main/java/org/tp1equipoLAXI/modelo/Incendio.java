package org.tp1equipoLAXI.modelo;

/*
 * Incendio si colisionan dos robots.
 */
public class Incendio extends Posicion implements Interactuable{
    public Incendio(int x, int y) {
        super(x, y);
    }

    @Override
    public void interactuar(Juego juego, Jugador jugador) {
        jugador.setMuerto(true);
    }
}

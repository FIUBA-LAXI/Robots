package org.tp1equipoLAXI.modelo;

public class Recolectable extends Posicion implements Interactuable {
    public Recolectable(int x, int y) {
        super(x, y);
    }

    @Override
    public void interactuar(Juego juego, Jugador jugador) {
        jugador.aumentarPuntos(10);
        juego.aumentarRecursosRecolectados();
    }
}

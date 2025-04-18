package org.tp1equipoLAXI.modelo;

public class Posicion {
    private int x;
    private int y;

    public Posicion(int posicion_x, int posicion_y) {
        this.x = posicion_x;
        this.y = posicion_y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void actualizarPosicion(int nueva_x, int nueva_y) {
        this.x = nueva_x;
        this.y = nueva_y;
    }

    public boolean esIgual(Posicion otraPosicion) {
        return this.x == otraPosicion.x && this.y == otraPosicion.y;
    }

    public int distancia(Posicion otraPosicion) {
        return Math.abs(this.x - otraPosicion.x) + Math.abs(this.y - otraPosicion.y);
    }
}

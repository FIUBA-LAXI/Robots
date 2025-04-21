package org.tp1equipoLAXI.modelo;

public class Posicion {
    private int x;
    private int y;

    public Posicion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Posicion getPosicion() {
        return this;
    }

    public void actualizarPosicion(int nuevaX, int nuevaY) {
        this.x = nuevaX;
        this.y = nuevaY;
    }

    public boolean esIgualA(Posicion otra) {
        return this.x == otra.getX() && this.y == otra.getY();
    }
}

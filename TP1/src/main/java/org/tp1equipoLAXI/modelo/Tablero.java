package org.tp1equipoLAXI.modelo;
import java.awt.Point;

/*
 * Representa el tablero del juego, una grilla bidimensional de NxM celdas.
 * Se encarga de administrar la ubicación de las entidades (jugador, robots, recursos),
 * validar movimientos y calcular distancias.
 * También contiene la lógica para inicializar cada nivel con nuevas posiciones
 * y recursos aleatorios, manteniendo las reglas de distancia mínima entre recursos.
 */
public class Tablero {
    private final int filas;
    private final int columnas;
    private Recolectable[] recolectables;

    public Tablero(int filas, int columnas, int cantidadRecolectables) {
        this.filas = filas;
        this.columnas = columnas;
        this.recolectables = new Recolectable[cantidadRecolectables];
    }

    /*
    * Quizas la distancia entre recolectables se le puede pasar por parametro
    * al constructor de Tablero
    * */
    private void inicializarRecolectables() {
        Point posicionCero = obtenerPosicionAleatoria();
        recolectables[0] = new Recolectable(posicionCero.x, posicionCero.y);
        int cantRecolectables = recolectables.length;
        Point[] posicionesAChequear = new Point[cantRecolectables];
        posicionesAChequear[0] = posicionCero;
        for (int i = 1; i < recolectables.length; i++) {
            Point posicionAleatoria = obtenerPosicionAleatoriaMinimoADistanciaD(posicionesAChequear, 3);
            posicionesAChequear[i] = posicionAleatoria;
            recolectables[i] = new Recolectable(posicionAleatoria.x, posicionAleatoria.y);
        }
    }

    public int getFilas() {
        return filas;
    }
    public int getColumnas() {
        return columnas;
    }

    public Recolectable[] getRecolectables() {
        return recolectables;
    }

    public Point obtenerCentro() {
        int centroX = filas / 2;
        int centroY = columnas / 2;
        return new Point(centroX, centroY);
    }

    public Point obtenerPosicionAleatoria() {
        int x = (int) (Math.random() * filas);
        int y = (int) (Math.random() * columnas);
        return new Point(x, y);
    }

    /*
    * Chequear!!!
     */
    public Point obtenerPosicionAleatoriaMinimoADistanciaD(Point[] points, int d) {
        do {
            Point posicionAleatoria = obtenerPosicionAleatoria();
            boolean esValida = true;
            for (Point point : points) {
                if (point != null && posicionAleatoria.distance(point) < d) {
                    esValida = false;
                    break;
                }
            }
            if (esValida) {
                return posicionAleatoria;
            }
        } while (true);
    }

    public boolean validarMovimiento(int x, int y, Objeto objeto) {
        if (objeto == Objeto.ROBOT) {
            for (Recolectable recolectable : recolectables) {
                if (recolectable.getX() == x && recolectable.getY() == y) {
                    return false; // No se puede mover a una celda ocupada por un recolectable
                }
            }
        }
        return (x >= 0 && x < filas && y >= 0 && y < columnas);
    }

}


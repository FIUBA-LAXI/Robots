package org.tp1equipoLAXI.modelo;
import java.awt.Point;

/*
 * Representa el tablero del juego, una grilla bidimensional de NxM celdas.
 * Se encarga de administrar la ubicación de las entidades (jugador, robots, recursos),
 * validar movimientos y calcular distancias.
 * También contiene la lógica para inicializar cada nivel con nuevas posiciones
 * y recursos aleatorios, manteniendo las reglas de distancia mínima entre recursos.
 */
public record Tablero(int filas, int columnas) {

    public Point obtenerCentro() {
        int centroX = filas / 2;
        int centroY = columnas / 2;
        return new Point(centroX, centroY);
    }

    public boolean validarMovimiento(int x, int y) {
        return (x >= 0 && x < filas && y >= 0 && y < columnas);
    }
}


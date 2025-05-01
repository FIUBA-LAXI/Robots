package org.tp1equipoLAXI.logica;
import java.util.Random;

public class GeneradorDePosiciones {
    private final int filas;
    private final int columnas;
    private final Random random;

    public GeneradorDePosiciones(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.random = new Random();
    }

    public int[] generarPosicionAleatoria() {
        return new int[] { random.nextInt(columnas), random.nextInt(filas) };
    }

    public int[] generarConDistanciaMinima(int[][] posiciones, int dPosiciones, int centroX, int centroY, int dCentro) {
        while (true) {
            int[] nueva = generarPosicionAleatoria();
            boolean valido = true;
            for (int[] pos : posiciones) {
                if (pos != null && distancia(nueva, pos) < dPosiciones) {
                    valido = false;
                    break;
                }
            }
            if (distancia(nueva, new int[]{centroX, centroY}) < dCentro) {
                valido = false;
            }
            if (valido) return nueva;
        }
    }

    private double distancia(int[] a, int[] b) {
        return Math.sqrt(Math.pow(a[0] - b[0], 2) + Math.pow(a[1] - b[1], 2));
    }
}

package org.tp1equipoLAXI.logica;

import org.tp1equipoLAXI.modelo.*;

import java.util.ArrayList;
import java.util.List;

public class GeneradorDeEntidades extends GeneradorDePosiciones {

    public GeneradorDeEntidades(int filas, int columnas) {
        super(filas, columnas);
    }

    public List<Robot> generarRobots(int cantidad, Jugador jugador, int nivel, List<Recolectable> recolectables) {
        List<Robot> robots = new ArrayList<>();

        // Calcular proporción de dificultad en base a tipos de robots: va del 0.2 (20%) al 0.8 (80%) según el nivel
        double proporcionX2 = Math.min(0.2 + (nivel * 0.1), 0.8); // se va acercando a 80%
        int cantidadX2 = (int) (cantidad * proporcionX2);
        int cantidadX1 = cantidad - cantidadX2;

        // Chequear que, si la cantidad es mayor a dos, haya por lo menos un robot de cada tipo
        if (cantidad >= 2) {
            if (cantidadX2 == 0) {
                cantidadX2 = 1;
                cantidadX1 = cantidad - 1; //saco uno de los robotX1 para poner uno X2
            } else if (cantidadX1 == 0) {
                cantidadX1 = 1;
                cantidadX2 = cantidad - 1; //sino, hago al revés
            }
        }

        for (int i = 0; i < cantidadX2; i++) {
            int[] pos = generarConDistanciaMinima(obtenerPosiciones(recolectables), 1, jugador.getX(), jugador.getY(), 3);
            robots.add(new RobotX2(pos[0], pos[1]));
        }

        for (int i = 0; i < cantidadX1; i++) {
            int[] pos = generarConDistanciaMinima(obtenerPosiciones(recolectables), 1, jugador.getX(), jugador.getY(), 3);
            robots.add(new RobotX1(pos[0], pos[1]));
        }

        return robots;
    }

    public List<Recolectable> generarRecolectables(int cantidad, Jugador jugador) {
        List<Recolectable> recolectables = new ArrayList<>();

        while (recolectables.size() < cantidad) {
            int[] pos = generarConDistanciaMinima(obtenerPosiciones(recolectables), 3, jugador.getX(), jugador.getY(), 1);
            recolectables.add(new Recolectable(pos[0], pos[1]));
        }

        return recolectables;
    }

    @SafeVarargs
    private int[][] obtenerPosiciones(List<? extends Posicion>... listas) {
        List<int[]> posiciones = new ArrayList<>();

        for (List<? extends Posicion> lista : listas) {
            for (Posicion p : lista) {
                posiciones.add(new int[]{p.getX(), p.getY()});
            }
        }

        return posiciones.toArray(new int[0][]);
    }

}


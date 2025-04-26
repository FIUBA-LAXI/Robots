package org.tp1equipoLAXI.logica;

import org.tp1equipoLAXI.modelo.*;

import java.util.ArrayList;
import java.util.List;

public class GeneradorDeEntidades extends GeneradorDePosiciones {

    public GeneradorDeEntidades(int filas, int columnas) {
        super(filas, columnas);
    }

    public List<Robot> generarRobots(int cantidad, Jugador jugador, int nivel) {
        List<Robot> robots = new ArrayList<>();

        // Calcular proporción de dificultad: va del 0.2 (20%) al 0.8 (80%) según el nivel
        double proporcionX2 = Math.min(0.2 + (nivel * 0.1), 0.8); // se va acercando a 80%
        int cantidadX2 = (int) (cantidad * proporcionX2);
        int cantidadX1 = cantidad - cantidadX2;

        List<int[]> posicionesOcupadas = new ArrayList<>();
        posicionesOcupadas.add(new int[] { jugador.getX(), jugador.getY() });

        for (int i = 0; i < cantidadX2; i++) {
            int[] pos = generarConDistanciaMinima(posicionesOcupadas.toArray(new int[0][]), 3);
            robots.add(new RobotX2(pos[0], pos[1]));
            posicionesOcupadas.add(pos);
        }

        for (int i = 0; i < cantidadX1; i++) {
            int[] pos = generarConDistanciaMinima(posicionesOcupadas.toArray(new int[0][]), 3);
            robots.add(new RobotX1(pos[0], pos[1]));
            posicionesOcupadas.add(pos);
        }

        return robots;
    }


    public List<Recolectable> generarRecolectables(int cantidad, Jugador jugador, List<Robot> robots, List<Incendio> incendios) {
        List<Recolectable> recolectables = new ArrayList<>();

        while (recolectables.size() < cantidad) {
            int[] pos = generarConDistanciaMinima(obtenerPosicionesConJugador(jugador, robots, incendios, recolectables), 1);
            recolectables.add(new Recolectable(pos[0], pos[1]));
        }

        return recolectables;
    }

    @SafeVarargs
    private int[][] obtenerPosicionesConJugador(Jugador jugador, List<? extends Posicion>... listas) {
        List<int[]> posiciones = new ArrayList<>();

        // Agregamos posiciones de todas las listas
        for (List<? extends Posicion> lista : listas) {
            for (Posicion p : lista) {
                posiciones.add(new int[]{p.getX(), p.getY()});
            }
        }

        // Agregamos la posición del jugador
        posiciones.add(new int[]{jugador.getX(), jugador.getY()});

        return posiciones.toArray(new int[0][]);
    }

}


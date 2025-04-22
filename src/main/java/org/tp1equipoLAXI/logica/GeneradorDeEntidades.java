package org.tp1equipoLAXI.logica;

import org.tp1equipoLAXI.modelo.*;

import java.util.ArrayList;
import java.util.List;

public class GeneradorDeEntidades extends GeneradorDePosiciones {

    public GeneradorDeEntidades(int filas, int columnas) {
        super(filas, columnas);
    }

    public List<Robot> generarRobots(int cantidad, Jugador jugador) {
        List<Robot> robots = new ArrayList<>();

        while (robots.size() < cantidad) {
            int[] pos = generarConDistanciaMinima(new int[][] { { jugador.getX(), jugador.getY() } }, 3);
            Robot nuevoRobot = (robots.size() % 2 == 0)
                    ? new RobotX1(pos[0], pos[1])
                    : new RobotX2(pos[0], pos[1]);
            robots.add(nuevoRobot);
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


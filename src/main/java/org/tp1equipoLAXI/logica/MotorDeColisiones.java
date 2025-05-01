package org.tp1equipoLAXI.logica;

import org.tp1equipoLAXI.modelo.*;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

public class MotorDeColisiones {

    public boolean hayColisionEntreJugadorYRobot(Jugador jugador, List<Robot> robots) {
        return robots.stream().anyMatch(robot -> jugador.getPosicion().esIgualA(robot.getPosicion()));
    }

    public List<Robot> obtenerRobotsEnColision(List<Robot> robots) {
        List<Robot> enColision = new ArrayList<>();
        for (int i = 0; i < robots.size(); i++) {
            for (int j = i + 1; j < robots.size(); j++) {
                if (robots.get(i).getPosicion().esIgualA(robots.get(j).getPosicion())) {
                    enColision.add(robots.get(i));
                    enColision.add(robots.get(j));
                }
            }
        }
        return enColision;
    }

    public List<Robot> obtenerRobotsSobreIncendios(List<Robot> robots, List<Incendio> incendios) {
        List<Robot> muertos = new ArrayList<>();
        for (Robot robot : robots) {
            if (hayColisionEntreRobotYIncendio(robot, incendios)) {
                muertos.add(robot);
            }
        }
        return muertos;
    }

    public boolean hayColisionEntreRobotYIncendio(Robot robot, List<Incendio> incendios) {
        return incendios.stream().anyMatch(incendio -> robot.getPosicion().esIgualA(incendio.getPosicion()));
    }

    public void resolverColisionEntreJugadorYIncendio(Jugador jugador, List<Incendio> incendios) {
        for (Incendio incendio : incendios) {
            if (jugador.getPosicion().esIgualA(incendio.getPosicion())) {
                incendio.interactuar(null, jugador); // Pasar null como juego ya que no se usa en la implementación actual
            }
        }
    }

    public void resolverColisionEntreJugadorYRecolectable(Jugador jugador, List<Recolectable> recolectables, Juego juego) {
        Iterator<Recolectable> it = recolectables.iterator();
        while (it.hasNext()) {
            Recolectable r = it.next();
            if (jugador.getPosicion().esIgualA(r.getPosicion())) {
                r.interactuar(juego, jugador); // interacción con el recurso
                it.remove(); // se elimina del tablero
            }
        }
    }
}

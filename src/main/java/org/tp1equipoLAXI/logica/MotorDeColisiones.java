package org.tp1equipoLAXI.logica;

import org.tp1equipoLAXI.modelo.*;

import java.util.List;

public class MotorDeColisiones {
    
    public boolean hayColisionEntreJugadorYRobot(Jugador jugador, List<Robot> robots) {
        return robots.stream().anyMatch(robot -> jugador.getPosicion().esIgualA(robot.getPosicion()));
    }

    public boolean hayColisionEntreRobots(List<Robot> robots) {
        for (int i = 0; i < robots.size(); i++) {
            for (int j = i + 1; j < robots.size(); j++) {
                if (robots.get(i).getPosicion().esIgualA(robots.get(j).getPosicion())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hayColisionEntreRobotYIncendio(Robot robot, List<Incendio> incendios) {
        return incendios.stream().anyMatch(incendio -> robot.getPosicion().esIgualA(incendio.getPosicion()));
    }


    public boolean hayColisionEntreCualquierRobotYIncendio(List<Robot> robots, List<Incendio> incendios) {
        return robots.stream().anyMatch(robot -> hayColisionEntreRobotYIncendio(robot, incendios));
    }

    public boolean hayColisionEntreJugadorYIncendio(Jugador jugador, List<Incendio> incendios) {
        return incendios.stream().anyMatch(incendio -> jugador.getPosicion().esIgualA(incendio.getPosicion()));
    }

    public void resolverColisionEntreJugadorYIncendio(Jugador jugador, List<Incendio> incendios) {
        for (Incendio incendio : incendios) {
            if (jugador.getPosicion().esIgualA(incendio.getPosicion())) {
                incendio.interactuar(null, jugador); // Pasar null como juego ya que no se usa en la implementación actual
            }
        }
    }

    public boolean hayColisionEntreJugadorYRecolectable(Jugador jugador, List<Recolectable> recolectables) {
        return recolectables.stream().anyMatch(recolectable -> jugador.getPosicion().esIgualA(recolectable.getPosicion()));
    }} //NO SE POR QUE EL INTELLIJ ME MARCA ERROR CON UN SOLO }
package org.tp1equipoLAXI.modelo;

public class MotorDeColisiones {
    
    public boolean hayColisionEntreJugadorYRobot(Jugador jugador, Robot[] robots) {
        for (Robot robot : robots) {
            if (jugador.getPosicion().equals(robot.getPosicion())) {
                return true; // Colisión detectada
            }
        }
        return false; // No hay colisión
    }

    public boolean hayColisionEntreRobots(Robot[] robots) {
        for (int i = 0; i < robots.length; i++) {
            for (int j = i + 1; j < robots.length; j++) {
                if (robots[i].getPosicion().equals(robots[j].getPosicion())) {
                    return true; // Colisión detectada
                }
            }
        }
        return false; // No hay colisión
    }

    public boolean hayColisionEntreIncendioYRobot(Robot[] robots, Incendio[] incendios) {
        for (Robot robot : robots) {
            for (Incendio incendio : incendios) {
                if (robot.getPosicion().equals(incendio.getPosicion())) {
                    return true; // Colisión detectada
                }
            }
        }
        return false; // No hay colisión
    }

    public boolean hayColisionEntreIncendioYJugador(Jugador jugador, Incendio[] incendios) {
        for (Incendio incendio : incendios) {
            if (jugador.getPosicion().equals(incendio.getPosicion())) {
                return true; // Colisión detectada
            }
        }
        return false; // No hay colisión
    }

    public boolean hayColsionEntreJugadorYRecolectable(Jugador jugador, Recolectable[] recolectables) {
        for (Recolectable recolectable : recolectables) {
            if (jugador.getPosicion().equals(recolectable.getPosicion())) {
                return true; // Colisión detectada
            }
        }
        return false; // No hay colisión
    }
}

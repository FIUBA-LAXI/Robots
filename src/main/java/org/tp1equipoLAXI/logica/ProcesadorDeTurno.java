package org.tp1equipoLAXI.logica;

import org.tp1equipoLAXI.modelo.*;

import java.util.List;

public class ProcesadorDeTurno {
    private final Juego juego;
    private final MotorDeColisiones motor;

    public ProcesadorDeTurno(Juego juego, MotorDeColisiones motor) {
        this.juego = juego;
        this.motor = motor;
    }

    public void procesarTurno(Direccion direccionJugador) {
        Jugador jugador = juego.getJugador();
        Tablero tablero = juego.getTablero();
        List<Robot> robots = juego.getRobots();

        if (direccionJugador != null) {
            jugador.moverJugador(direccionJugador, tablero);
        }

        motor.resolverColisionEntreJugadorYRecolectable(jugador, tablero.getRecolectables(), juego);

        if (tablero.getRecolectables().isEmpty()) {
            juego.avanzarNivel();
            return;
        }

        for (Robot robot : robots) {
            robot.moverHaciaJugador(jugador, tablero);
        }

        if (motor.hayColisionEntreJugadorYRobot(jugador, robots)) {
            juego.reiniciarJuego();
            return;
        }

        motor.resolverColisionEntreJugadorYIncendio(jugador, tablero.getIncendios());
        if (jugador.isMuerto()) {
            juego.reiniciarJuego();
            return;
        }

        List<Robot> robotsEnColision = motor.obtenerRobotsEnColision(robots);
        for (Robot robot : robotsEnColision) {
            tablero.agregarIncendio(new Incendio(robot.getX(), robot.getY()));
        }
        robots.removeAll(robotsEnColision);

        List<Robot> muertosPorFuego = motor.obtenerRobotsSobreIncendios(robots, tablero.getIncendios());
        robots.removeAll(muertosPorFuego);

        if (robots.isEmpty()) {
            juego.avanzarNivel();
        }
    }
}

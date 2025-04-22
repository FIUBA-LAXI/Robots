package org.tp1equipoLAXI.modelo;

import org.tp1equipoLAXI.logica.MotorDeColisiones;
import org.tp1equipoLAXI.logica.ValidadorDeMovimiento;
import org.tp1equipoLAXI.logica.GeneradorDeEntidades;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/*
 * Clase principal que orquesta la lógica del juego.
 * Administra el estado general: tablero, jugador, robots, nivel, y recursos recolectados.
 * Se encarga de procesar cada turno, manejar el avance de nivel,
 * verificar condiciones de fin del juego y reiniciar la partida.
 * También otorga teletransportaciones seguras al comenzar cada nivel.
 */
public class Juego {
    private Tablero tablero;
    private Jugador jugador;
    private ArrayList<Robot> robots;
    private int nivelActual;
    private int recursosRecolectados;
    private final MotorDeColisiones motor;
    private final GeneradorDeEntidades generadorDeEntidades;

    //Agregar 4 recolectables
    public Juego(int filas, int columnas, int numRobots) {
        this.tablero = new Tablero(filas, columnas);
        this.motor = new MotorDeColisiones();
        this.generadorDeEntidades = new GeneradorDeEntidades(filas, columnas);
        int[] centro = tablero.obtenerCentro();
        this.jugador = new Jugador(centro[0], centro[1]); // Posición inicial del jugador
        this.robots = (ArrayList<Robot>) generadorDeEntidades.generarRobots(numRobots, jugador); // Ejemplo: 5 robots
        this.nivelActual = 0;
        this.recursosRecolectados = 0;

        tablero.agregarRecolectables(generadorDeEntidades.generarRecolectables(4, jugador, robots, tablero.getIncendios()));
    }

    public void procesarTurno(Direccion direccionJugador, int numRobots) {
        jugador.moverJugador(direccionJugador, tablero);

        recolectarRecursos();

        //Avanzar nivel si ya se recolectaron todos los recursos
        if (tablero.getRecolectables().isEmpty()) {
            avanzarNivel(numRobots);
        }

        for (Robot robot : robots) {
            robot.moverHaciaJugador(jugador, tablero);
        }
        // Jugador chocó con un robot?
        if (motor.hayColisionEntreJugadorYRobot(jugador, robots)) {
            // Si hay colisión, el jugador pierde o el juego reinicia
            reiniciarJuego(numRobots);
            return;
        }

        //Revisar colision Jugador - Incendios
        if (motor.hayColisionEntreJugadorYIncendio(jugador, tablero.getIncendios())) {
            // Si hay colisión, el jugador pierde o el juego reinicia
            reiniciarJuego(numRobots);
            return;
        }

        //Resolver colisiones entre robots puede generar incendios
        if (motor.hayColisionEntreRobots(robots)) {
            resolverColisionesEntreRobots(); //Ver de mejorar. Se recorre robots dos veces cuando se podria hacer en una
        }

        //Verificamos robots que pisan incendios
        if (motor.hayColisionEntreCualquierRobotYIncendio(robots, tablero.getIncendios()))  {
            eliminarRobotsSobreIncendios();
        }
    }

    private void recolectarRecursos() {
        Iterator<Recolectable> it = tablero.getRecolectables().iterator();
        while (it.hasNext()) {
            Recolectable r = it.next();
            if (jugador.getPosicion().esIgualA(r.getPosicion())) {
                jugador.aumentarPuntos(10);
                recursosRecolectados++;
                it.remove(); // elimina el recolectable del tablero
            }
        }
    }

    private void resolverColisionesEntreRobots() {
        List<Robot> robotsMuertos = new ArrayList<>();
        for (int i = 0; i < robots.size(); i++) {
            for (int j = i + 1; j < robots.size(); j++) {
                if (robots.get(i).getPosicion().esIgualA(robots.get(j).getPosicion())) {
                    // Agregar incendio en esa posición
                    tablero.agregarIncendio(new Incendio(robots.get(i).getX(), robots.get(i).getY()));
                    robotsMuertos.add(robots.get(i));
                    robotsMuertos.add(robots.get(j));
                }
            }
        }
        robots.removeAll(robotsMuertos);
    }

    private void eliminarRobotsSobreIncendios() {
        List<Robot> muertosPorFuego = new ArrayList<>();
        for (Robot robot : robots) {
            if (motor.hayColisionEntreRobotYIncendio(robot, tablero.getIncendios())) {
                muertosPorFuego.add(robot);
            }
        }
        robots.removeAll(muertosPorFuego);
    }

    public void avanzarNivel(int numRobots) {
        nivelActual++;
        recursosRecolectados = 0;
        jugador.aumentarUsosTeletransportacion();

        // Se puede resetear el tablero o mantenerlo
        this.tablero = new Tablero(tablero.getFilas(), tablero.getColumnas());
        this.robots.clear();
        this.robots = (ArrayList<Robot>) generadorDeEntidades.generarRobots(numRobots, jugador); // Aumentar dificultad con el nivel

        int[] centro = tablero.obtenerCentro();
        jugador.actualizarPosicion(centro[0], centro[1]);

        tablero.agregarRecolectables(generadorDeEntidades.generarRecolectables(4, jugador, robots, tablero.getIncendios()));
    }

    public void reiniciarJuego(int numRobots) {
        this.nivelActual = 1;
        this.recursosRecolectados = 0;
        int[] centro = tablero.obtenerCentro();
        jugador = new Jugador(centro[0], centro[1]);
        robots.clear();
        this.robots = (ArrayList<Robot>) generadorDeEntidades.generarRobots(numRobots, jugador); // cantidad inicial
        tablero.agregarRecolectables(generadorDeEntidades.generarRecolectables(4, jugador, robots, tablero.getIncendios()));
    }
    // consultar: que se reinicie el juego implica que el jugador tenga q volver seleccionar el tablero y todo eso, o simplemente usamos el mismo tablero y reiniciamos todos los puntos obtenidos y etc?
}

package org.tp1equipoLAXI.modelo;

import org.tp1equipoLAXI.logica.MotorDeColisiones;
import org.tp1equipoLAXI.logica.ValidadorDeMovimiento;
import org.tp1equipoLAXI.logica.GeneradorDeEntidades;
import org.tp1equipoLAXI.vista.MensajesListener;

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
    private final int numRobotsInicial;
    private ArrayList<Robot> robots;
    private int nivelActual;
    private int recursosRecolectados;
    private final MotorDeColisiones motor;
    private final GeneradorDeEntidades generadorDeEntidades;
    private final ValidadorDeMovimiento validadorDeMovimiento;
    private MensajesListener mensajelistener;

    public void setMensajesListener(MensajesListener listener) {
        this.mensajelistener = listener;
    }

    //Agregar 4 recolectables
    public Juego(int filas, int columnas) {
        this.tablero = new Tablero(filas, columnas);
        this.numRobotsInicial = calcularCantidadDeRobots(filas, columnas);
        this.motor = new MotorDeColisiones();
        this.generadorDeEntidades = new GeneradorDeEntidades(filas, columnas);
        int[] centro = tablero.obtenerCentro();
        this.jugador = new Jugador(centro[1], centro[0]); // Posición inicial del jugador
        this.nivelActual = 0;
        this.recursosRecolectados = 0;

        tablero.agregarRecolectables(generadorDeEntidades.generarRecolectables(4, jugador));

        this.robots = (ArrayList<Robot>) generadorDeEntidades.generarRobots(numRobotsInicial, jugador, nivelActual, tablero.getRecolectables());

        eliminarRobotsSobreIncendios();

        this.validadorDeMovimiento = new ValidadorDeMovimiento();
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public List<Robot> getRobots() {
        return robots;
    }

    public int getNivelActual() {
        return nivelActual;
    }

    public int getRecursosRecolectados() {
        return recursosRecolectados;
    }

    public ValidadorDeMovimiento getValidadorDeMovimiento() {
        return validadorDeMovimiento;
    }

    public void aumentarRecursosRecolectados() {
        this.recursosRecolectados ++;
    }

    public boolean perdio() {
        // Jugador chocó con un robot?
        if (motor.hayColisionEntreJugadorYRobot(jugador, robots)) {
            return true;
        }

        motor.resolverColisionEntreJugadorYIncendio(jugador, tablero.getIncendios());
        return jugador.isMuerto();
    }

    public void procesarTurno(Direccion direccionJugador) {
        if (direccionJugador != null) {
            jugador.moverJugador(direccionJugador, tablero);
        }

        recolectarRecursos();

        //Avanzar nivel si ya se recolectaron todos los recursos
        if (tablero.getRecolectables().isEmpty()) {
            avanzarNivel();
        }

        for (Robot robot : robots) {
            robot.moverHaciaJugador(jugador, tablero);
        }

        //chequeo si perdio el jugador
        if (perdio()) {
            reiniciarJuego();
        }

        //Resolver colisiones entre robots puede generar incendios
        if (motor.hayColisionEntreRobots(robots)) {
            resolverColisionesEntreRobots(); //Ver de mejorar. Se recorre robots dos veces cuando se podria hacer en una
        }

        //Verificamos robots que pisan incendios
        if (motor.hayColisionEntreCualquierRobotYIncendio(robots, tablero.getIncendios()))  {
            eliminarRobotsSobreIncendios();
        }

        if (robots.isEmpty()) {
            avanzarNivel();
        }
    }

    private void recolectarRecursos() {
        Iterator<Recolectable> it = tablero.getRecolectables().iterator();
        while (it.hasNext()) {
            Recolectable r = it.next();
            if (jugador.getPosicion().esIgualA(r.getPosicion())) {
                r.interactuar(this, jugador); // Interactuamos con el recolectable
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

    private int calcularCantidadDeRobots(int filas, int columnas) {
        int totalCeldas = filas * columnas;

        // Limitar al 30% de ocupación como máximo
        int maxRobots = (int) (totalCeldas * 0.3);

        // Fórmula de crecimiento: robotsBase + nivel * 2
        int cantidadCalculada = (int) ((totalCeldas * 0.02) + nivelActual * 2);

        return Math.min(cantidadCalculada, maxRobots);
    }

    private void cambiarNivel(int nuevoNivel, boolean resetearJugador) {
        tablero.vaciarRecolectables();
        tablero.vaciarIncendios();
        this.nivelActual = nuevoNivel;
        this.recursosRecolectados = 0;

        int[] centro = tablero.obtenerCentro();
        if (resetearJugador) {
            jugador = new Jugador(centro[1], centro[0]);
        } else {
            jugador.actualizarPosicion(centro[0], centro[1]);
            jugador.aumentarUsosTeletransportacion();
        }

        this.tablero = new Tablero(tablero.getFilas(), tablero.getColumnas());

        int numRobots = nuevoNivel == 0 ? numRobotsInicial
                : calcularCantidadDeRobots(tablero.getFilas(), tablero.getColumnas());

        robots.clear();

        tablero.agregarRecolectables(generadorDeEntidades.generarRecolectables(4, jugador));

        this.robots = (ArrayList<Robot>) generadorDeEntidades.generarRobots(numRobots, jugador, nuevoNivel, tablero.getRecolectables());
        eliminarRobotsSobreIncendios();
    }

    public void avanzarNivel() {
        cambiarNivel(nivelActual+1, false);
        if (mensajelistener != null) {
            mensajelistener.onNivelCompletado(nivelActual); // le digo a la vista que se avanzó de nivel
        }
    }

    public void reiniciarJuego() {
        cambiarNivel(0, true);
        if (mensajelistener != null) {
            mensajelistener.onDerrota(); // le digo a la vista q se perdio
        }
    }
}
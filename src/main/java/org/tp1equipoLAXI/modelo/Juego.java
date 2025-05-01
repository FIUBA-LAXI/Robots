package org.tp1equipoLAXI.modelo;

import org.tp1equipoLAXI.logica.MotorDeColisiones;
import org.tp1equipoLAXI.logica.ProcesadorDeTurno;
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
    private List<Robot> robots;
    private int nivelActual;
    private int recursosRecolectados;
    private final MotorDeColisiones motor;
    private final GeneradorDeEntidades generadorDeEntidades;
    private final ValidadorDeMovimiento validadorDeMovimiento;
    private final ProcesadorDeTurno procesadorDeTurno;
    private MensajesListener mensajelistener;

    public void setMensajesListener(MensajesListener listener) {
        this.mensajelistener = listener;
    }

    public Juego(int filas, int columnas) {
        this.tablero = new Tablero(filas, columnas);
        this.numRobotsInicial = calcularCantidadDeRobots(filas, columnas);
        this.motor = new MotorDeColisiones();
        this.generadorDeEntidades = new GeneradorDeEntidades(filas, columnas);
        int[] centro = tablero.obtenerCentro();
        this.jugador = new Jugador(centro[1], centro[0]); // Posición inicial del jugador
        this.nivelActual = 0;
        this.recursosRecolectados = 0;
        this.validadorDeMovimiento = new ValidadorDeMovimiento();
        this.robots = inicializarEntidadesParaNivel(numRobotsInicial);
        this.procesadorDeTurno = new ProcesadorDeTurno(this, motor);
        if (robots.isEmpty()) {
            avanzarNivel();
        }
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

    public ValidadorDeMovimiento getValidadorDeMovimiento() {
        return validadorDeMovimiento;
    }

    public void aumentarRecursosRecolectados() {
        this.recursosRecolectados ++;
    }

    public void procesarTurno(Direccion direccionJugador) {
        procesadorDeTurno.procesarTurno(direccionJugador);
    }

    private List<Robot> inicializarEntidadesParaNivel(int cantidadRobots) {
        tablero.agregarRecolectables(generadorDeEntidades.generarRecolectables(4, jugador));
        List<Robot> nuevosRobots = generadorDeEntidades.generarRobots(cantidadRobots, jugador, nivelActual, tablero.getRecolectables());
        nuevosRobots.removeAll(motor.obtenerRobotsEnColision(nuevosRobots));
        return nuevosRobots;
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
        this.tablero = new Tablero(tablero.getFilas(), tablero.getColumnas());
        this.nivelActual = nuevoNivel;
        this.recursosRecolectados = 0;

        int[] centro = tablero.obtenerCentro();
        if (resetearJugador) {
            jugador = new Jugador(centro[1], centro[0]);
        } else {
            jugador.actualizarPosicion(centro[0], centro[1]);
            jugador.aumentarUsosTeletransportacion();
        }

        int numRobots = nuevoNivel == 0 ? numRobotsInicial
                : calcularCantidadDeRobots(tablero.getFilas(), tablero.getColumnas());

        this.robots = inicializarEntidadesParaNivel(numRobots);

        if (robots.isEmpty()) {
            avanzarNivel();
        }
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
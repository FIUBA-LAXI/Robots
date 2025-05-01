package org.tp1equipoLAXI.modelo;
import org.tp1equipoLAXI.logica.ValidadorDeMovimiento;

import java.util.ArrayList;
import java.util.List;

/*
 * Representa el tablero del juego, una grilla bidimensional de NxM celdas.
 * Se encarga de administrar la ubicación de las entidades (jugador, robots, recursos),
 * validar movimientos y calcular distancias.
 * También contiene la lógica para inicializar cada nivel con nuevas posiciones
 * y recursos aleatorios, manteniendo las reglas de distancia mínima entre recursos.
 */
public class Tablero {
    private final int filas;
    private final int columnas;
    private List<Recolectable> recolectables;
    private List<Incendio> incendios;
    private ValidadorDeMovimiento validador;

    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.recolectables = new ArrayList<>();
        this.incendios = new ArrayList<>();
        this.validador = new ValidadorDeMovimiento();
    }

    public int getFilas() {
        return filas;
    }
    public int getColumnas() {
        return columnas;
    }

    public List<Recolectable> getRecolectables() {
        return recolectables;
    }

    public List <Incendio> getIncendios() {
        return incendios;
    }

    public void eliminarRecolectable(Recolectable recolectable) {
        recolectables.remove(recolectable);
    }

    public void eliminarIncendio(Incendio incendio) {
        incendios.remove(incendio);
    }

    public int getSizeRecolectables() {
        return recolectables.size();
    }

    public void vaciarRecolectables() {
        recolectables.clear();
    }

    public void vaciarIncendios() {
        incendios.clear();
    }

    public void agregarRecolectables(List<Recolectable> recolectable) {
        recolectables.addAll(recolectable);
    }

    public void agregarIncendio(Incendio incendio) {
        incendios.add(incendio);
    }

    public boolean estaDentroDelTablero(int x, int y) {
        return (x >= 0 && x < columnas && y >= 0 && y < filas);
    }

    public int[] obtenerCentro() {
        return new int[]{filas / 2, columnas / 2};
    }
}


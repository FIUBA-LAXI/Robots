package org.tp1equipoLAXI.modelo;
/*
 * Representa el tablero del juego, una grilla bidimensional de NxM celdas.
 * Se encarga de administrar la ubicación de las entidades (jugador, robots, recursos),
 * validar movimientos y calcular distancias.
 * También contiene la lógica para inicializar cada nivel con nuevas posiciones
 * y recursos aleatorios, manteniendo las reglas de distancia mínima entre recursos.
 */
public class Tablero {
    private Celda[][] celdas;  // privado, decimos q el trablero es una matriz de celdas!!
    private int filas;
    private int columnas;

    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        celdas = new Celda[filas][columnas];

        inicializarCeldas();  // método !!
    }
    private void inicializarCeldas() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                celdas[i][j] = new Celda();  // inicializamos cada celda
            }
        }
    }
    public Celda getCelda(int fila, int columna) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            throw new IndexOutOfBoundsException("Índices fuera de rango");
        }
        return celdas[fila][columna];  // devolvemos la celda
    }
    public int getFilas() {
        return filas;  // devolvemos la cantidad de filas
    }
    public int getColumnas() {
        return columnas;  // devolvemos la cantidad de columnas
    }
    public void agregarObjecto(int fila, int columna, Objecto objecto) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            throw new IndexOutOfBoundsException("Índices fuera de rango");
        }
        celdas[fila][columna].agregarObjecto(objecto);  // meto el objecto en la celda
    }
    public void eliminarObjecto(int fila, int columna, Objecto objecto) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            throw new IndexOutOfBoundsException("Índices fuera de rango");
        }
        celdas[fila][columna].eliminarObjecto(objecto);  // saco el objecto de la celda
    }
    //VER SI ESTE DE ABAJO QUEDA ASI O NO !!!!!!!! pero creo q si jajaj
    public void moverObjecto(int filaOrigen, int columnaOrigen, int filaDestino, int columnaDestino) {
        if (filaOrigen < 0 || filaOrigen >= filas || columnaOrigen < 0 || columnaOrigen >= columnas ||
            filaDestino < 0 || filaDestino >= filas || columnaDestino < 0 || columnaDestino >= columnas) {
            throw new IndexOutOfBoundsException("Índices fuera de rango");
        }
        Objecto objecto = celdas[filaOrigen][columnaOrigen].getObjecto();  // obtengo el objecto de la celda origen
        celdas[filaOrigen][columnaOrigen].eliminarObjecto(objecto);  // lo saco de la celda origen
        celdas[filaDestino][columnaDestino].agregarObjecto(objecto);  // lo agrego a la celda destino
    }
    public void reiniciar() {
        inicializarCeldas();  // reinicio el tablero
    }
}


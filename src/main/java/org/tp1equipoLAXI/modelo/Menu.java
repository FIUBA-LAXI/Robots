package org.tp1equipoLAXI.modelo;

public class Menu {
    private final String nombre;
    private final String descripcion;
    private final String[] opciones;

    public Menu(String nombre, String descripcion, String[] opciones) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.opciones = opciones;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String[] getOpciones() {
        return opciones;
    }
}

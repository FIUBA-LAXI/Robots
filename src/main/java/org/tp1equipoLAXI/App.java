package org.tp1equipoLAXI;

import javafx.application.Application;
import javafx.stage.Stage;
import org.tp1equipoLAXI.controlador.Controlador;
import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.Vista;

public class App extends Application {

    @Override
    public void start(Stage escenario) {
        // 1. Crear y preparar el modelo
        Juego juego = new Juego(10, 10, 5);

        // 2. Crear la vista
        Vista vista = new Vista(escenario, juego);

        // 3. Crear el controlador y registrar eventos
        Controlador controlador = new Controlador(juego, vista);
        vista.registrarEventos(controlador);

        // 4. Render inicial
        vista.actualizar(juego);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
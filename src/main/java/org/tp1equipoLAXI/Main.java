package org.tp1equipoLAXI;

import javafx.application.Application;
import javafx.stage.Stage;
import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.VistaJuego;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        System.out.println("Arrancó el juego!");
        Juego juego = new Juego(10, 10, 5);
        //juego.iniciarJuego();

        VistaJuego vista = new VistaJuego(juego);
        vista.mostrar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

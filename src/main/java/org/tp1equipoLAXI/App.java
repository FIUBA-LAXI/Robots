package org.tp1equipoLAXI;
import javafx.application.Application;
import javafx.stage.Stage;
import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.Vista;


public class App extends Application {
    @Override
    public void start(Stage escenario) {
        Juego juego = new Juego(10, 10, 5); //es nuestro modelo!!
        //juego.iniciarJuego();

        Vista Vista = new Vista(escenario, juego);
        //vista.mostrar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

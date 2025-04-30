package org.tp1equipoLAXI.vista;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.tp1equipoLAXI.controlador.Controlador;
import org.tp1equipoLAXI.modelo.Juego;

public class Vista {
    private final VistaTopBar topBar;
    private final VistaBottomBar bottomBar;
    private final VistaTablero tablero;

    private final Scene escena;
    private final BorderPane root;

    public Vista(Stage escenario, Juego juego, int filas, int columnas) {
        //me traigo las vistas q modularicé
        topBar = new VistaTopBar(juego.getTablero().getSizeRecolectables(), juego.getJugador().getUsosTeletransportacionSegura());
        bottomBar = new VistaBottomBar();
        tablero = new VistaTablero(filas, columnas);

        root = new BorderPane();
        root.setTop(topBar.obtenerContenedor());
        root.setBottom(bottomBar.obtenerContenedor());
        root.setCenter(tablero.obtenerContenedor());

        BorderPane.setAlignment(tablero.obtenerContenedor(), Pos.CENTER);

        escena = new Scene(root);
        escenario.setTitle("Juego Robots");
        escenario.setScene(escena);
        escenario.sizeToScene(); // ajusta el tamaño automáticamente
        escenario.centerOnScreen();
        escenario.show();
    }

    public void actualizar(Juego juego) {
        topBar.actualizar(juego.getJugador().getPuntaje(), juego.getNivelActual(), juego.getTablero().getSizeRecolectables(), juego.getJugador().getUsosTeletransportacionSegura());
        tablero.actualizar(juego);
    }

    public void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void mostrarMensajeNivelCompletado(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Nivel Completado");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void registrarEventos(Controlador controlador) {
        bottomBar.setEventos(
                controlador::teleportRandom,
                controlador::teleportSafe,
                controlador::saltearTurno
        );
    }

    public void setOnCeldaClickListener(OnCeldaClickListener listener) {
        tablero.setClickListener(listener);
    }

    public void setModoTeleportSafe(boolean modo) {
        tablero.setModoTeleportSafe(modo);
    }

    public boolean getModoTeleportSafe() {
        return tablero.getModoTeleportSafe();
    }

    public Scene obtenerEscena() {
        return escena;
    }
}
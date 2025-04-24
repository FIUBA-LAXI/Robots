package org.tp1equipoLAXI.vista;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class VistaTopBar {
    private final Label scoreLabel;
    private final Label levelLabel;
    private final HBox contenedor;

    public VistaTopBar() {
        scoreLabel = new Label("Score: 0");
        levelLabel = new Label("Level: 1");

        contenedor = new HBox(20, levelLabel, scoreLabel);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: #336699; -fx-padding: 10;");
    }

    public void actualizar(int puntaje, int nivel) {
        scoreLabel.setText("Score: " + puntaje);
        levelLabel.setText("Level: " + nivel);
    }

    public HBox obtenerContenedor() {
        return contenedor;
    }
}
package org.tp1equipoLAXI.vista;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class VistaTopBar {
    private final Label scoreLabel;
    private final Label levelLabel;
    private final Label recolectablesLabel;
    private final Label teleportLabel;
    private final HBox contenedor;

    public VistaTopBar(int recolectables, int teleport) {
        scoreLabel = new Label("Score: 0");
        levelLabel = new Label("Level: 1");
        recolectablesLabel = new Label("Rec: " + recolectables);
        teleportLabel = new Label("Teleport: " + teleport);

        contenedor = new HBox(20, levelLabel, scoreLabel, recolectablesLabel, teleportLabel);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: #336699; -fx-padding: 10;");
    }

    public void actualizar(int puntaje, int nivel, int recolectables, int teleport) {
        scoreLabel.setText("Score: " + puntaje);
        levelLabel.setText("Level: " + nivel);
        recolectablesLabel.setText("Rec: " + recolectables);
        teleportLabel.setText("Teleport: " + teleport);
    }

    public HBox obtenerContenedor() {
        return contenedor;
    }
}
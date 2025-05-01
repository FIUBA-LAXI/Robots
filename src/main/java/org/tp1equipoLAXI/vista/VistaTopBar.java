package org.tp1equipoLAXI.vista;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class VistaTopBar {
    private final Label scoreLabel;
    private final Label levelLabel;
    private final Label recolectablesLabel;
    private final Label teleportLabel;
    private final VBox contenedor;


    public VistaTopBar(int recolectables, int teleport) {
        // Logo
        ImageView logo = new ImageView(new Image(getClass().getResourceAsStream("/images/titulo.png")));
        logo.setFitWidth(500);
        logo.setPreserveRatio(true);
        HBox barraTitulo = new HBox(logo);
        barraTitulo.setAlignment(Pos.CENTER);
        barraTitulo.setStyle("-fx-background-color: #eeeeee; -fx-padding: 10;");

        // Labels
        scoreLabel = new Label("Score: 0");
        levelLabel = new Label("Level: 1");
        recolectablesLabel = new Label("Rec: " + recolectables);
        teleportLabel = new Label("Teleport: " + teleport);

        // estilizandoooo los labels corte hooot
        Font boldFont = Font.font("System", FontWeight.BOLD, 14);
        scoreLabel.setFont(boldFont);
        levelLabel.setFont(boldFont);
        recolectablesLabel.setFont(boldFont);
        teleportLabel.setFont(boldFont);

        HBox barraInfo = new HBox(20, levelLabel, scoreLabel, recolectablesLabel, teleportLabel);
        barraInfo.setAlignment(Pos.CENTER);
        barraInfo.setStyle("-fx-background-color: #99ccee; -fx-padding: 10;");


        contenedor = new VBox(barraTitulo, barraInfo);
    }


    public void actualizar(int puntaje, int nivel, int recolectables, int teleport) {
        scoreLabel.setText("Score: " + puntaje);
        levelLabel.setText("Level: " + nivel);
        recolectablesLabel.setText("Rec: " + recolectables);
        teleportLabel.setText("Teleport: " + teleport);
    }

    public VBox obtenerContenedor() {
        return contenedor;
    }
}
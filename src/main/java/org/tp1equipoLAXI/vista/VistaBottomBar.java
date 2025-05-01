package org.tp1equipoLAXI.vista;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

import javafx.geometry.Insets;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class VistaBottomBar {
    private final Button botonTeleporte1;
    private final Button botonTeleporte2;
    private final Button saltearTurno;
    private final VBox contenedor;

    public VistaBottomBar() {
        botonTeleporte1 = new Button("Teleport Random");
        botonTeleporte2 = new Button("Teleport Seguro");
        saltearTurno = new Button("Saltear Turno");

        HBox botones = new HBox(20, botonTeleporte1, botonTeleporte2, saltearTurno);
        botones.setAlignment(Pos.CENTER);

        //ROBOT 1
        ImageView imagenRobot1 = VistaElementos.robot1();
        Text descripcionRobot1 = new Text("Se mueve de a uno");
        descripcionRobot1.setStyle("-fx-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        HBox infoRobot1 = new HBox(10, imagenRobot1, descripcionRobot1);
        infoRobot1.setAlignment(Pos.CENTER_LEFT);

        //ROBOT 2
        ImageView imagenRobot2 = VistaElementos.robot2();
        Text descripcionRobot2 = new Text("Se mueve de a dos");
        descripcionRobot2.setStyle("-fx-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        HBox infoRobot2 = new HBox(10, imagenRobot2, descripcionRobot2);
        infoRobot2.setAlignment(Pos.CENTER_LEFT);

        //Contenedor completo
        VBox infoPersonajes = new VBox(10, infoRobot1, infoRobot2);
        infoPersonajes.setAlignment(Pos.CENTER);
        infoPersonajes.setPadding(new Insets(0, 0, 0, 20));

        contenedor = new VBox(20, botones, infoPersonajes);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: #333333; -fx-padding: 10;");
    }

    public VBox obtenerContenedor() {
        return contenedor;
    }

    public void setEventos(
            Runnable onTeleportRandom,
            Runnable onTeleportSeguro,
            Runnable onSaltearTurno
    ) {
        botonTeleporte1.setOnAction(e -> onTeleportRandom.run());
        botonTeleporte2.setOnAction(e -> onTeleportSeguro.run());
        saltearTurno.setOnAction(e -> onSaltearTurno.run());
    }
}
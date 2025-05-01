package org.tp1equipoLAXI.vista;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

import javafx.geometry.Insets;
import javafx.scene.image.Image;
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


        // 📄 Texto descriptivo
        Text descripcion = new Text(
                "Robot 1: se mueve de a uno\n" +
                        "Robot 2: se mueve de a dos\n"
        );
        descripcion.setStyle("-fx-fill: white;");

        HBox infoPersonajes = new HBox(5, descripcion);
        infoPersonajes.setAlignment(Pos.CENTER_LEFT);
        infoPersonajes.setPadding(new Insets(0, 0, 0, 20));

        contenedor = new VBox(50, botones, infoPersonajes);
        contenedor.setAlignment(Pos.CENTER_LEFT);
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
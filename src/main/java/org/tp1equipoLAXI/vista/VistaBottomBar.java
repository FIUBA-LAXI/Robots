package org.tp1equipoLAXI.vista;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class VistaBottomBar {
    private final Button botonTeleporte1;
    private final Button botonTeleporte2;
    private final Button saltearTurno;
    private final HBox contenedor;

    public VistaBottomBar() {
        botonTeleporte1 = new Button("Teleport Random");
        botonTeleporte2 = new Button("Teleport Seguro");
        saltearTurno = new Button("Saltear Turno");

        contenedor = new HBox(20, botonTeleporte1, botonTeleporte2, saltearTurno);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: #333333; -fx-padding: 10;");
    }

    public HBox obtenerContenedor() {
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
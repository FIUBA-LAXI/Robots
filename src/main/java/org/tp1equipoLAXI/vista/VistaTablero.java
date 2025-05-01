package org.tp1equipoLAXI.vista;

import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.image.ImageView;
import org.tp1equipoLAXI.modelo.*;

public class VistaTablero {
    private final GridPane grilla;
    private final StackPane[][] celdas;
    private boolean modoTeleportSafe = false;
    private OnCeldaClickListener clickListener;

    public VistaTablero(int filas, int columnas) {
        grilla = new GridPane();
        celdas = new StackPane[filas][columnas];

        for (int i = 0; i < columnas; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(100.0 / columnas); // distribuir ancho en %
            cc.setHgrow(Priority.ALWAYS);
            grilla.getColumnConstraints().add(cc);
        }

        for (int i = 0; i < filas; i++) {
            RowConstraints rc = new RowConstraints();
            rc.setPercentHeight(100.0 / filas); // distribuir alto en %
            rc.setVgrow(Priority.ALWAYS);
            grilla.getRowConstraints().add(rc);
        }

        for (int y = 0; y < filas; y++) {
            for (int x = 0; x < columnas; x++) {
                StackPane celda = getStackPane(x, y);

                grilla.add(celda, x, y);
                celdas[y][x] = celda;
            }
        }

        grilla.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        int celdaSize = 25;
        grilla.setPrefWidth(columnas * celdaSize);
        grilla.setPrefHeight(filas * celdaSize);
    }

    private StackPane getStackPane(int x, int y) {
        StackPane celda = new StackPane();
        Color colorFondo = ((x + y) % 2 == 0) ? Color.LIGHTGRAY : Color.DARKGRAY;
        celda.setBackground(new Background(new BackgroundFill(colorFondo, CornerRadii.EMPTY, Insets.EMPTY)));
        celda.setStyle("-fx-border-color: #000000;");
        final int cx = x, cy = y;

        celda.setOnMouseEntered(e -> {
            if (modoTeleportSafe)
                celda.setBackground(new Background(new BackgroundFill(Color.rgb(0, 255, 0, 0.3), CornerRadii.EMPTY, Insets.EMPTY)));
        });

        celda.setOnMouseExited(e -> {
            if (modoTeleportSafe)
                celda.setBackground(Background.EMPTY);
        });

        celda.setOnMouseClicked(e -> {
            if (modoTeleportSafe && clickListener != null)
                clickListener.onCeldaClick(cx, cy);
        });
        return celda;
    }

    public GridPane obtenerContenedor() {
        return grilla;
    }

    public void actualizar(Juego juego) {
        for (StackPane[] fila : celdas)
            for (StackPane celda : fila)
                celda.getChildren().clear();

        for (Recolectable r : juego.getTablero().getRecolectables())
            celdas[r.getY()][r.getX()].getChildren().add(VistaElementos.diamante());

        for (Incendio i : juego.getTablero().getIncendios())
            celdas[i.getY()][i.getX()].getChildren().add(VistaElementos.explosion());

        for (Robot robot : juego.getRobots()) {
            ImageView img = (robot.getTipo() == 1) ? VistaElementos.robot1() : VistaElementos.robot2();
            celdas[robot.getY()][robot.getX()].getChildren().add(img);
        }

        Jugador j = juego.getJugador();
        celdas[j.getY()][j.getX()].getChildren().add(VistaElementos.jugador());
    }

    public void setModoTeleportSafe(boolean modo) {
        this.modoTeleportSafe = modo;
        if (!modo)
            for (StackPane[] fila : celdas)
                for (StackPane celda : fila)
                    celda.setBackground(Background.EMPTY);
    }

    public boolean getModoTeleportSafe() {
        return modoTeleportSafe;
    }

    public void setClickListener(OnCeldaClickListener listener) {
        this.clickListener = listener;
    }
}
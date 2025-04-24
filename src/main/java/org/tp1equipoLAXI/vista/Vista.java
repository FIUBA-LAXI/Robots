package org.tp1equipoLAXI.vista;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.tp1equipoLAXI.controlador.Controlador;
import org.tp1equipoLAXI.modelo.*;

public class Vista {
    private final GridPane grilla;
    private final Scene escena;
    private final Button botonTeleporte1;
    private final Button botonTeleporte2;
    private final Button saltearTurno;
    private final Label scoreLabel;
    private final Label levelLabel;
    private final BorderPane root;
    private StackPane[][] celdas;
    private int[] celdaSeleccionada = null;
    private boolean modoTeleportSafe = false;

    private OnCeldaClickListener celdaClickListener;

    /** Permite al Controlador suscribirse al click sobre celdas */
    public void setOnCeldaClickListener(OnCeldaClickListener listener) {
        this.celdaClickListener = listener;
    }

    public Vista(Stage escenario, Juego juego) {
        // Root
        root = new BorderPane();

        // ––––– Top bar (info) –––––
        scoreLabel = new Label("Score: " + juego.getJugador().getPuntaje());
        levelLabel = new Label("Level: " + juego.getNivelActual());
        HBox topBar = new HBox(20, levelLabel, scoreLabel);
        topBar.setAlignment(Pos.CENTER);
        topBar.setStyle("-fx-background-color: #336699; -fx-padding: 10;");

        root.setTop(topBar);

        // ––––– Center (grilla) –––––
        int filas = juego.getTablero().getFilas();
        int columnas = juego.getTablero().getColumnas();
        grilla = new GridPane();
        celdas = new StackPane[filas][columnas];

        // Definir tamaño fijo para columnas y filas
        for (int i = 0; i < columnas; i++) {
            ColumnConstraints col = new ColumnConstraints(40);
            col.setPrefWidth(40);
            col.setMinWidth(40);
            col.setMaxWidth(40);
            grilla.getColumnConstraints().add(col);
        }
        for (int i = 0; i < filas; i++) {
            RowConstraints row = new RowConstraints(40);
            row.setPrefHeight(40);
            row.setMinHeight(40);
            row.setMaxHeight(40);
            grilla.getRowConstraints().add(row);
        }

        for (int y = 0; y < filas; y++) {
            for (int x = 0; x < columnas; x++) {
                StackPane celda = new StackPane();
                celda.setStyle("-fx-border-color: #000000; -fx-background-color: #FFFFFF;");
                final int cx = x, cy = y;  // capturar para el lambda
                // Hover: solo en modo teleporte seguro
                celda.setOnMouseEntered(e -> {
                    if (modoTeleportSafe) {
                        celda.setBackground(new Background(new BackgroundFill(
                                Color.rgb(0, 255, 0, 0.3),
                                CornerRadii.EMPTY,
                                Insets.EMPTY
                        )));
                    }
                });
                celda.setOnMouseExited(e -> {
                    if (modoTeleportSafe) {
                        celda.setBackground(Background.EMPTY); // vuelve al estilo por defecto
                    }
                });

                // Click
                celda.setOnMouseClicked(e -> {
                    if (!modoTeleportSafe || celdaClickListener == null) return;
                    celdaClickListener.onCeldaClick(cx, cy);
                });

                grilla.add(celda, x, y);
                celdas[y][x] = celda;
            }
        }
        root.setCenter(grilla);

        // ––––– Bottom bar (controles) –––––
        botonTeleporte1 = new Button("Teleport Random");
        botonTeleporte2 = new Button("Teleport Seguro ");
        saltearTurno   = new Button("Saltear Turno");
        HBox bottomBar = new HBox(20, botonTeleporte1, botonTeleporte2, saltearTurno);
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setStyle("-fx-background-color: #333333; -fx-padding: 10;");


        root.setBottom(bottomBar);

        // Construir escena y mostrar
        escena = new Scene(root, columnas * 40, filas * 40 + 80);
        escenario.setTitle("Juego Robots");
        escenario.setResizable(false);
        escenario.setScene(escena);
        escenario.show();
    }

    /** Permite al Controlador suscribirse a los botones */
    public void registrarEventos(Controlador controlador) {
        botonTeleporte1.setOnAction(e -> controlador.teleportRandom());
        botonTeleporte2.setOnAction(e -> {
            controlador.teleportSafe();
        });
        saltearTurno.setOnAction(e -> controlador.saltearTurno());
    }

    /** Actualiza la vista según el estado de Juego: limpia la grilla y vuelve a dibujar */
    public void actualizar(Juego juego) {
        // Actualizar labels
        scoreLabel.setText("Score: " + juego.getJugador().getPuntaje());
        levelLabel.setText("Level: " + juego.getNivelActual());

        // Dibujar recolectables
        // Vaciar:
        for (int y = 0; y < celdas.length; y++)
            for (int x = 0; x < celdas[y].length; x++)
                celdas[y][x].getChildren().clear();

        // Dibujar recolectables, incendios, robots, jugador:
        for (Recolectable r : juego.getTablero().getRecolectables())
            celdas[r.getY()][r.getX()].getChildren().add(VistaElementos.diamante());

        // Dibujar incendios
        for (Incendio i : juego.getTablero().getIncendios()) {
            celdas[i.getY()][i.getX()].getChildren().add(VistaElementos.explosion());
            //celdas[i.getY()][i.getX()].getChildren().add(VistaElementos.incendio());
        }
        // Dibujar robots
        for (Robot robot : juego.getRobots()) {
            ImageView robotSprite = (robot.getTipo() == 1) ? VistaElementos.robot1() : VistaElementos.robot2();
            celdas[robot.getY()][robot.getX()].getChildren().add(robotSprite);
        }
        // Dibujar jugador por último
        Jugador j = juego.getJugador();
        celdas[j.getY()][j.getX()].getChildren().add(VistaElementos.jugador());
    }

    /** Añade el nodo sobre la celda (x,y) */
    private void colocarEnGrilla(int x, int y, Label contenido) {
        for (Node node : grilla.getChildren()) {
            if (GridPane.getColumnIndex(node) == x && GridPane.getRowIndex(node) == y) {
                ((StackPane) node).getChildren().add(contenido);
                return;
            }
        }
    }

    public void mostrarError(String mensaje) {
        // Mostrar error en la interfaz gráfica usando un alert
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /** Despinta cualquier celda que esté pintada como hover */
    private void limpiarEstilosDeCeldas() {
        for (int i = 0; i < celdas.length; i++)
            for (int j = 0; j < celdas[i].length; j++)
                celdas[i][j].setBackground(Background.EMPTY); // vuelve al estilo por defecto
    }

    public void setModoTeleportSafe(boolean modo) {
        this.modoTeleportSafe = modo;
        if (!modo) limpiarEstilosDeCeldas();
    }

    public void setCeldaSeleccionada(int[] celdaSeleccionada) {
        this.celdaSeleccionada = celdaSeleccionada;
    }
}

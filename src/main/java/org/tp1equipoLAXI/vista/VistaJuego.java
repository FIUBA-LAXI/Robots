package org.tp1equipoLAXI.vista;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.tp1equipoLAXI.modelo.*;

public class VistaJuego {
    private GridPane grilla;
    private Label recursosLabel;
    private Juego juego;

    public VistaJuego(Juego juego) {
        this.juego = juego;
    }

    public void mostrar(Stage stage) {
        BorderPane root = new BorderPane();

        grilla = new GridPane();
        grilla.setAlignment(Pos.CENTER);
        root.setCenter(grilla);

        recursosLabel = new Label("Recursos restantes: 0");
        Button reiniciarBtn = new Button("Reiniciar");
        reiniciarBtn.setOnAction(e -> reiniciarJuego());

        HBox topBar = new HBox(20, recursosLabel, reiniciarBtn);
        topBar.setAlignment(Pos.CENTER);
        root.setTop(topBar);

        Scene escena = getScene(stage, root);

        stage.setTitle("Juego Robots");
        stage.setScene(escena);
        stage.show();
    }

    private Scene getScene(Stage stage, BorderPane root) {
        Scene escena = new Scene(root, 800, 800);

        // 🎮 Aquí se agregan los controles por teclado
        escena.setOnKeyPressed(event -> {
            Direccion direccion = null;

            switch (event.getCode()) {
                case UP:
                    direccion = Direccion.ARRIBA;
                    break;
                case DOWN:
                    direccion = Direccion.ABAJO;
                    break;
                case LEFT:
                    direccion = Direccion.IZQUIERDA;
                    break;
                case RIGHT:
                    direccion = Direccion.DERECHA;
                    break;
                case W:
                    direccion = Direccion.DIAGONAL_ARRIBA_IZQUIERDA;
                    break;
                case S:
                    direccion = Direccion.DIAGONAL_ABAJO_IZQUIERDA;
                    break;
                case A:
                    direccion = Direccion.DIAGONAL_ABAJO_DERECHA;
                    break;
                case D:
                    direccion = Direccion.DIAGONAL_ARRIBA_DERECHA;
                    break;
            }

            if (direccion != null) {
                juego.procesarTurno(direccion);
                actualizarVista(juego);

                if (juego.perdio()) {
                    mostrarPantallaDerrota(stage);
                }
            }
        });
        return escena;
    }

    private void mostrarPantallaDerrota(Stage stage) {
        BorderPane derrotaRoot = new BorderPane();
        Label mensaje = new Label("¡Has perdido! 😵");
        Button reiniciar = new Button("Reiniciar");
        reiniciar.setOnAction(e -> {
            reiniciarJuego();
            mostrar(stage);
        });

        VBox box = new VBox(20, mensaje, reiniciar);
        box.setAlignment(Pos.CENTER);
        derrotaRoot.setCenter(box);

        Scene escenaDerrota = new Scene(derrotaRoot, 400, 200);
        stage.setScene(escenaDerrota);
    }

    public void actualizarVista(Juego juego) {
        this.juego = juego;
        grilla.getChildren().clear();

        for (Robot robot : juego.getRobots()) {
            colocarEnGrilla(robot.getX(), robot.getY(), "🤖"); // o imagen
        }
        for (Recolectable r : juego.getTablero().getRecolectables()) {
            colocarEnGrilla(r.getX(), r.getY(), "💎");
        }
        for (Incendio i : juego.getTablero().getIncendios()) {
            colocarEnGrilla(i.getX(), i.getY(), "🔥");
        }
        Jugador jugador = juego.getJugador();
        colocarEnGrilla(jugador.getX(), jugador.getY(), "🧍");

        recursosLabel.setText("Recursos restantes: " +
                (juego.getTablero().getRecolectables().size() - juego.getRecursosRecolectados()));
    }

    private void colocarEnGrilla(int x, int y, String emoji) {
        Label l = new Label(emoji);
        grilla.add(l, x, y);
    }

    private void reiniciarJuego() {
        juego.reiniciarJuego();
        actualizarVista(juego);
    }
}

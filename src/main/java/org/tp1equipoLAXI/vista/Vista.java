package org.tp1equipoLAXI.vista;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.tp1equipoLAXI.modelo.*;
import org.tp1equipoLAXI.controlador.Controlador;
import javafx.scene.control.Label;

public class Vista {
    private GridPane grilla;
    private Scene escena;
    private Button botonTeleporte1;
    private Button botonTeleporte2;
    private Button saltearTurno;
    private FlowPane gestorLayout;
    private Label scoreLabel;
    private Label levelLabel;
    private BorderPane root;

    public Vista(Stage escenario, Juego juego){

        BorderPane root = new BorderPane();

        scoreLabel = new Label("Score: " + juego.getJugador().getPuntaje());
        levelLabel = new Label("Level: " + juego.getNivelActual());

        botonTeleporte1 = new Button("Teleporte 1");
        botonTeleporte2 = new Button("Teleporte 2");
        saltearTurno = new Button("Saltear Turno");
        gestorLayout = new FlowPane();

        HBox topBar = new HBox(20,levelLabel, scoreLabel);

        topBar.setAlignment(Pos.CENTER);
        topBar.setSpacing(20);
        topBar.setStyle("-fx-background-color: #336699; -fx-padding: 10;");
        topBar.setPrefHeight(50);
        topBar.setPrefWidth(800);

        gestorLayout.getChildren().add(topBar);


        HBox bottomBar = new HBox(20, botonTeleporte1, botonTeleporte2, saltearTurno);
        gestorLayout.getChildren().add(bottomBar);
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setSpacing(20);
        bottomBar.setPrefHeight(50);
        bottomBar.setPrefWidth(800);

        escena = new Scene(gestorLayout);
        // Configuramos el escenario, es decir, la pantalla del juego
        escenario.setWidth(800);
        escenario.setHeight(800);
        escenario.setTitle("Juego Robots");
        escenario.setResizable(false); //ver si cambiar!

        escenario.setScene(escena);
        escenario.show();
    }
    public void registrarEventos(Controlador controlador){
        botonTeleporte1.setOnAction(e -> controlador.teleportRandom());
        //botonTeleporte2.setOnAction(e -> controlador.teleportSafe());
        //saltearTurno.setOnAction(e -> controlador.saltearTurno());
    }

}

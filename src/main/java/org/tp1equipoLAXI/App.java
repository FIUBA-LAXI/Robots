package org.tp1equipoLAXI;

import javafx.application.Application;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;
import org.tp1equipoLAXI.controlador.Controlador;
import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.Vista;

import java.util.Optional;

public class App extends Application {

    @Override
    public void start(Stage escenario) {
        // 1. Pedir dimensiones al usuario
        int filas = pedirEntero("Ingrese la cantidad de filas del tablero:");
        int columnas = pedirEntero("Ingrese la cantidad de columnas del tablero:");

        // 2. Crear el modelo con las dimensiones ingresadas
        Juego juego = new Juego(filas, columnas, 5);

        // 3. Crear la vista con dimensiones también
        Vista vista = new Vista(escenario, juego, filas, columnas);

        // 4. Crear el controlador y registrar eventos
        Controlador controlador = new Controlador(juego, vista);
        vista.registrarEventos(controlador);

        // 5. Render inicial
        vista.actualizar(juego);
    }

    private int pedirEntero(String mensaje) {
        while (true) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Configuración del tablero");
            dialog.setHeaderText(null);
            dialog.setContentText(mensaje);

            Optional<String> resultado = dialog.showAndWait();
            if (resultado.isPresent()) {
                try {
                    int valor = Integer.parseInt(resultado.get());
                    if (valor >= 10 && valor <= 20) {
                        return valor; // Ok
                    } else {
                        mostrarError("El valor debe estar entre 10 y 20.");
                    }
                } catch (NumberFormatException e) {
                    mostrarError("Debe ingresar un número válido.");
                }
            } else {
                System.exit(0); // Cierra si cancela
            }
        }
    }


    private void mostrarError(String mensaje) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
        alert.setTitle("Entrada inválida");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
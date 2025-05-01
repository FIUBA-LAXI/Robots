package org.tp1equipoLAXI.controlador;

import javafx.scene.input.KeyCode;
import org.tp1equipoLAXI.modelo.Direccion;
import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.MensajesListener;
import org.tp1equipoLAXI.vista.Vista;
import org.tp1equipoLAXI.vista.OnCeldaClickListener;

public class Controlador {
    private final Juego juego;
    private final Vista vista;

    public Controlador(Juego juego, Vista vista) {
        this.juego = juego;
        this.vista = vista;

        juego.setMensajesListener(new MensajesListener() {
            @Override
            public void onDerrota() {
                vista.mostrarError("¡Perdiste! Reiniciando...");
            }

            @Override
            public void onNivelCompletado(int nuevoNivel) {
                vista.mostrarMensajeNivelCompletado("¡Felicitaciones! Nivel " + nuevoNivel + " completado.");
            }
        });

        // Suscribimos el listener de celda click para teleport seguro
        vista.setOnCeldaClickListener(new OnCeldaClickListener() {
            @Override
            public void onCeldaClick(int x, int y) {
                // Intentamos teletransportar
                boolean ok = juego.getJugador().teletransportarSegura(
                        x, y,
                        juego.getTablero(),
                        juego.getValidadorDeMovimiento(),
                        juego.getRobots()
                );

                if (!ok) {
                    // Si falla, mostramos error y dejamos el modo teleport safe activo
                    vista.mostrarError("Esa posición no es segura. Elija otra.");
                    vista.setModoTeleportSafe(false);
                } else {
                    // Si funciona, actualizamos y salimos del modo teleport safe
                    juego.procesarTurno(null);
                    vista.actualizar(juego);
                    vista.setModoTeleportSafe(false);
                }
            }
        });
        // Movimiento con teclado
        vista.obtenerEscena().setOnKeyPressed(e -> {
            KeyCode code = e.getCode();
            switch (code) {
                case W :
                    moverJugador(Direccion.ARRIBA);
                    break;
                case S:
                    moverJugador(Direccion.ABAJO);
                    break;
                case A:
                    moverJugador(Direccion.IZQUIERDA);
                    break;
                case D:
                    moverJugador(Direccion.DERECHA);
                    break;
                case Q:
                    moverJugador(Direccion.DIAGONAL_ARRIBA_IZQUIERDA);
                    break;
                case E:
                    moverJugador(Direccion.DIAGONAL_ARRIBA_DERECHA);
                    break;
                case Z:
                    moverJugador(Direccion.DIAGONAL_ABAJO_IZQUIERDA);
                    break;
                case C:
                    moverJugador(Direccion.DIAGONAL_ABAJO_DERECHA);
                    break;
            }
        });
    }

    public void teleportRandom() {
        if (vista.getModoTeleportSafe()) {
            vista.setModoTeleportSafe(false);
            return;
        }
        juego.getJugador().teletransportarAleatorio(
                juego.getTablero(),
                juego.getValidadorDeMovimiento()
        );
        juego.procesarTurno(null);
        vista.actualizar(juego);
    }

    public void teleportSafe() {
        if (vista.getModoTeleportSafe()) {
            vista.setModoTeleportSafe(false);
            return;
        }
        if (juego.getJugador().getUsosTeletransportacionSegura() == 0) {
            vista.mostrarError("No tiene usos de teletransportación segura.");
            return;
        }
        vista.setModoTeleportSafe(true);
    }

    public void saltearTurno() {
        if (vista.getModoTeleportSafe()) {
            vista.setModoTeleportSafe(false);
            return;
        }
        juego.procesarTurno(null);
        vista.actualizar(juego);
    }

    private void moverJugador(Direccion direccion) {
        if (vista.getModoTeleportSafe()) return;

        juego.getJugador().moverJugador(direccion, juego.getTablero());
        juego.procesarTurno(null);
        vista.actualizar(juego);
    }


}
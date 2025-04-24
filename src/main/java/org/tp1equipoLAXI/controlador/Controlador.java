package org.tp1equipoLAXI.controlador;

import org.tp1equipoLAXI.modelo.Juego;
import org.tp1equipoLAXI.vista.Vista;
import org.tp1equipoLAXI.vista.OnCeldaClickListener;

public class Controlador {
    private final Juego juego;
    private final Vista vista;

    public Controlador(Juego juego, Vista vista) {
        this.juego = juego;
        this.vista = vista;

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
                    // Si falla, mostramos error y dejamos el modo activo
                    vista.mostrarError("Esa posición no es segura. Elija otra.");
                    vista.setModoTeleportSafe(false);
                } else {
                    // Si funciona, actualizamos y salimos del modo
                    juego.procesarTurno(null);
                    vista.actualizar(juego);
                    vista.setModoTeleportSafe(false);
                }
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

    // Métodos para mover con teclado u otros eventos...
}
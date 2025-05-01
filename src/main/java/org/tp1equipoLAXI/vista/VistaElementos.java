package org.tp1equipoLAXI.vista;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class VistaElementos {

    private static final int SPRITE_WIDTH = 32;
    private static final int SPRITE_HEIGHT = 32;
    private static final Image spriteSheet = new Image(
            VistaElementos.class.getResourceAsStream("/images/robots_con_diamante.png")
    );

    /**
     * Devuelve una ImageView con el sprite deseado (por índice, de 0 a 14).
     */
    private static ImageView getSprite(int index) {
        ImageView view = new ImageView(spriteSheet);
        view.setViewport(new javafx.geometry.Rectangle2D(
                index * SPRITE_WIDTH, 0, SPRITE_WIDTH, SPRITE_HEIGHT));
        view.setFitWidth(22);
        view.setFitHeight(22);
        return view;
    }

    public static ImageView jugador() {
        return getSprite(0); // Primer sprite
    }

    public static ImageView robot1() {
        return getSprite(5); // Sexto sprite (index 5)
    }

    public static ImageView robot2() {
        return getSprite(9); // Décimo sprite (index 9)
    }

    public static ImageView explosion() {
        return getSprite(13); // Estallido (index 13)
    }

    public static ImageView diamante() {
        return getSprite(14); // Último sprite (index 14)
    }
}

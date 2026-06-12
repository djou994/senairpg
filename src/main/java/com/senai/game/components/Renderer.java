package com.senai.game.components;

import com.senai.game.NPC;
import com.senai.game.Player;
import com.senai.game.maps.MainMap;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Renderer {
    private GraphicsContext gc;

    public Renderer(GraphicsContext gc) {
        this.gc = gc;
    }

    public void drawMap(MainMap mainMap) {
        gc.drawImage(
            mainMap.getMapImage(), 0, 40, 960, 600);
    }

    public void drawNPCs(NPC professor) {
       gc.drawImage(professor.getSprite(), 
                professor.getX() - 10, 
                professor.getY() - 20, 48, 58);
    }

    public void drawPlayer(Player player) {
        if(player.isFlipped()) {
            gc.save();
            gc.scale(-1, 1);
            gc.drawImage(player.getSprite(), 
                -(player.getX() + player.getSprite().getWidth()), 
                player.getY());
            gc.restore();
        } else {
            gc.drawImage(player.getSprite(), 
                player.getX(), 
                player.getY());
        }
    }

    public void drawHUD(Player player) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, 960, 40);
        gc.setFill(Color.WHITE);
        gc.fillText("Vida: 100", 20, 25);
        gc.fillText("Energia: 100", 150, 25);
        gc.fillText("Tile: (" + player.getTileColumn() + "," + player.getTileRow() + ")", 300, 25);
        gc.fillText("Posição: (" + player.getX() + "," + player.getY() + ")", 450, 25);
    }

    public void drawGrid() {
        gc.setGlobalAlpha(0.3);
        for(int x = 0; x <= 960; x += 32) {
            gc.strokeLine(x, 40, x, 640);
        }
        for(int y = 40; y <= 640; y += 32) {
            gc.strokeLine(0, y, 960, y);
        }
        gc.setGlobalAlpha(1.0);
    }

    public void drawCollisionDebug(MainMap mainMap) {
        gc.setGlobalAlpha(0.3);

        gc.setFill(Color.RED);

        for(int row = 0; row < 18; row++) {

            for(int col = 0; col < 30; col++) {

                if(mainMap.getCollisionMap()[row][col] == 1) {

                    gc.fillRect(
                        col * 32,
                        row * 32 + 40,
                        32,
                        32
                    );
                }
            }
        }

        gc.setGlobalAlpha(1.0);
    }

    public void drawDialog(DialogBox dialogBox) {
        gc.setFill(Color.BLACK);
        gc.fillRect(40, 450, 880, 140);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(40,450,880,140);
        gc.setFill(Color.WHITE);
        gc.fillText(dialogBox.getSpeaker(),60,480);
        gc.fillText(dialogBox.getMessage(),60,520);
        gc.fillText("[E] Continuar",60,560);
    }
}

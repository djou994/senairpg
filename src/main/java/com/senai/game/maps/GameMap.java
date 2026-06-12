package com.senai.game.maps;

import javafx.scene.image.Image;

public abstract class GameMap {
    protected Image mapImage;
    protected int[][] collisionMap;

    public Image getMapImage() {
        return mapImage;
    }

    public int[][] getCollisionMap() {
        return collisionMap;
    }

    public void printCollisionMap() {

        System.out.println();

        System.out.println("int[][] collisionMap = {");

        for(int row = 0; row < collisionMap.length; row++) {

            System.out.print("    {");

            for(int col = 0; col < collisionMap[row].length; col++) {

                System.out.print(collisionMap[row][col]);

                if(col < collisionMap[row].length - 1) {
                    System.out.print(",");
                }
            }

            System.out.print("}");

            if(row < collisionMap.length - 1) {
                System.out.println(",");
            } else {
                System.out.println();
            }
        }

        System.out.println("};");
        System.out.println();
    }

    public boolean isBlocked(double x, double y) {
        int col = (int) (x / 32);
        int row = (int) (y - 40) / 32;
        if (col < 0 || col >= collisionMap[0].length || row < 0 || row >= collisionMap.length) {
            return true; // Fora dos limites
        }
        return collisionMap[row][col] == 1; // Bloqueado se for 1
    }

    public void paintCollision(double mouseX, double mouseY, boolean leftButton) {
        int col = (int) (mouseX / 32);
        int row = (int) (mouseY - 40) / 32;
        if (col < 0 || col >= collisionMap[0].length || row < 0 || row >= collisionMap.length) {
            return; // Fora dos limites
        }
        collisionMap[row][col] = leftButton ? 1 : 0; // Esquerdo para bloquear, direito para liberar

    }
}

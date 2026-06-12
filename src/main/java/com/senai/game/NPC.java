package com.senai.game;

import com.senai.game.components.Entity;
import com.senai.game.components.Interactable;

import javafx.scene.image.Image;

public class NPC extends Entity implements Interactable  {
    private String message;
    private Image sprite;

    public NPC(
            double x,
            double y,
            String message,
            Image sprite) {

        super(x, y);
        this.message = message;
        this.sprite = sprite;
    }

    @Override
    public void interact() {
        System.out.println(message);
    }

    public String getMessage() {
        return message;
    }

    public Image getSprite() {
        return sprite;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void setSprite(Image sprite) {
        this.sprite = sprite;
    }
    
}

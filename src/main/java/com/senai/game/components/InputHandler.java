package com.senai.game.components;

import java.util.HashSet;
import java.util.Set;

import javafx.scene.input.KeyCode;

public class InputHandler {
    private Set<KeyCode> keys = new HashSet<>();

    public void keyPressed(KeyCode code) {
        keys.add(code);
    }

    public void keyReleased(KeyCode code) {
        keys.remove(code);
    }

    public boolean isPressed(KeyCode code) {
        return keys.contains(code);
    }
}

package com.senai.game.components;

public class DialogBox {

    private boolean visible;

    private String speaker;

    private String[] messages;

    private int currentMessage;

    public void show(
            String speaker,
            String[] messages) {

        this.speaker = speaker;
        this.messages = messages;
        this.currentMessage = 0;
        this.visible = true;
    }

    public void hide() {
        visible = false;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSpeaker() {
        return speaker;
    }

    public String getMessage() {
        return messages[currentMessage];
    }

    public boolean nextMessage() {
        currentMessage++;

        if(currentMessage >= messages.length) {
            hide();
            return false;
        }

        return true;
    }
}
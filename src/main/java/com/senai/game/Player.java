package com.senai.game;

import java.util.List;
import java.util.stream.IntStream;

import com.senai.game.components.Entity;
import com.senai.game.components.InputHandler;
import com.senai.game.maps.MainMap;

import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class Player extends Entity {
    private static final int HUD_HEIGHT = 40;
    private static final int SCREEN_WIDTH = 960;
    private static final int SCREEN_HEIGHT = 640;
    private double speed = 3;
    private Image sprite;
    private MainMap mainMap;
    private boolean flipped = false;

    private static final Image IDLE_SPRITE = new Image(
        Player.class.getResourceAsStream("/sprites/player.png"));
    private static final List<Image> WALKING_FRAMES = IntStream.rangeClosed(1, 7)
        .mapToObj(i -> new Image(Player.class.getResourceAsStream(
                String.format("/sprites/walk_%02d.png", i))))
        .toList();

    private int walkFrame = 0;
    private int frameTimer = 0;
    private static final int FRAMES_PER_STEP = 8; // ajuste a velocidade da animação
    private static final int FRAMES_PER_STEP_DOWN = 10; // ajuste a velocidade da animação
    private static final Image WALKING_UP = new Image(
        Player.class.getResourceAsStream("/sprites/walk_08.png"));

    public Player(MainMap mainMap){
        super(10 * 32, (3 * 32) + HUD_HEIGHT);
        this.mainMap = mainMap;
        sprite = IDLE_SPRITE;
    }

    public Image getSprite() {
        return sprite;
    }
    
    public boolean isFlipped() {
        return flipped;
    }

    public int getTileColumn() {
        return (int)(x / 32);
    }

    public int getTileRow() {
        return (int)((y - 40) / 32);
    }

    public void update(InputHandler input) {
        if (input.isPressed(KeyCode.W)) {   
            double nextY = y - speed;
            if(!mainMap.isBlocked(x, nextY)) {
                advanceDownWalk(WALKING_UP);
                y -= speed;
            }
        }
        if (input.isPressed(KeyCode.S)) {   
            double nextY = y + speed;
            if(!mainMap.isBlocked(x, nextY)) {
                advanceDownWalk(IDLE_SPRITE);
                y += speed;
            }
        }
        if (input.isPressed(KeyCode.A)) {
            double nextX = x - speed;
            if(!mainMap.isBlocked(nextX, y)) {
                advanceWalkFrame();
                flipped = true; 
                x -= speed;
            }
        }
        if (input.isPressed(KeyCode.D)) {
            double nextX = x + speed;
            if(!mainMap.isBlocked(nextX, y)) {
                advanceWalkFrame();
                flipped = false;
                x += speed;
            }
        }

        checkBounds();
    }

    

    private void advanceWalkFrame() {
        frameTimer++;
        if (frameTimer >= FRAMES_PER_STEP) {
            frameTimer = 0;
            walkFrame = (walkFrame + 1) % WALKING_FRAMES.size();
        }
        sprite = WALKING_FRAMES.get(walkFrame);
    }

    private int downTimer = 0; // Crie essa variável na classe se ainda não existir

    private void advanceDownWalk(Image idleSprite) {
        downTimer++;

        // Usa a mesma regra de tempo do FRAMES_PER_STEP
        if (downTimer >= FRAMES_PER_STEP_DOWN) {
            downTimer = 0;
            // Alterna entre true e false para criar o efeito de balanço
            flipped = !flipped;
        }

        // O sprite é fixo, apenas o flipped muda
        sprite = idleSprite;
    }

    private void checkBounds() {
        if (x < 0) x = 0;
        if (y < HUD_HEIGHT) y = HUD_HEIGHT;
        if (x > SCREEN_WIDTH - sprite.getWidth()) x = SCREEN_WIDTH - sprite.getWidth();
        if (y > SCREEN_HEIGHT - sprite.getHeight()) y = SCREEN_HEIGHT - sprite.getHeight();
    }
}

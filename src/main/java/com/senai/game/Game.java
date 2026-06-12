package com.senai.game;

import com.senai.game.components.DialogBox;
import com.senai.game.components.InputHandler;
import com.senai.game.components.Renderer;
import com.senai.game.maps.MainMap;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;

public class Game {
    private static final Image TEACHER_1 = new Image(
        Player.class.getResourceAsStream("/sprites/teacher.png"));
    public static final int SCREEN_WIDTH = 960;
    public static final int SCREEN_HEIGHT = 640;
    private Renderer renderer;
    private Pane root;
    private Canvas canvas;
    private GraphicsContext gc;
    private Player player;
    private MainMap mainMap;
    private InputHandler input;
    private NPC professor;
    private boolean ePressed = false;
    DialogBox dialogBox = new DialogBox();

    public Game() {
        root = new Pane();
        canvas = new Canvas(SCREEN_WIDTH, SCREEN_HEIGHT);

        gc = canvas.getGraphicsContext2D();
        root.getChildren().add(canvas);

        renderer = new Renderer(gc);
        mainMap = new MainMap();
        player = new Player(mainMap);
        input = new InputHandler();
        professor = new NPC(
            479,
            505,
            "Bem-vindo ao SENAI!"
            ,TEACHER_1
        );
        dialogBox = new DialogBox();

    }

    public Pane getRoot() {
        return root;
    }

    public void start() {
        // Game loop
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                render();

                if(input.isPressed(KeyCode.E)) {
                    if(!ePressed) {
                        ePressed = true;
                        if(dialogBox.isVisible()) {
                            dialogBox.nextMessage();
                        } else {
                            verificarInteracoes();
                        }
                    }
                } else {
                    ePressed = false;
                }
            }
        };
        timer.start();
    }

    private void render() {
        gc.clearRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
        renderer.drawMap(mainMap);
        renderer.drawNPCs(professor);
        //renderer.drawGrid();
        //renderer.drawCollisionDebug();
        renderer.drawPlayer(player);
        renderer.drawHUD(player);
        if(dialogBox.isVisible()) {
            renderer.drawDialog(dialogBox);
        }
    }

    private void verificarInteracoes() {
        double dx = player.getX() - professor.getX();
        double dy = player.getY() - professor.getY();
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if(distancia < 50) {
            dialogBox.show(
                "Professor",
                new String[] {
                    "Bem-vindo ao SENAI!",
                    "Aqui você aprenderá Java.",
                    "Procure o laboratório."
                }
            );
        }
    }

    private void update() {
        if(!dialogBox.isVisible()) {
            player.update(input);
        }
    }

    public InputHandler getInput() {
        return input;
    }


    public void handleMouseClick(double mouseX, double mouseY, boolean leftButton) {

        mainMap.paintCollision(
            mouseX,
            mouseY,
            leftButton
        );
    }

    public void printCollisionMap() {
        mainMap.printCollisionMap();
    }
    
}

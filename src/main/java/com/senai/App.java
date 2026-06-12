package com.senai;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.senai.game.Game;

/**
 * JavaFX App
 */
public class App extends Application {


    @Override
    public void start(Stage stage) {
        Game game = new Game();
        Scene scene = new Scene(game.getRoot());
        stage.setTitle("SENAI RPG");
        stage.setScene(scene);
        stage.show();

        scene.setOnKeyPressed(e -> game.getInput().keyPressed(e.getCode()));
        scene.setOnKeyReleased(e -> game.getInput().keyReleased(e.getCode()));
        // scene.setOnMousePressed(e -> {
        //     game.handleMouseClick(
        //         e.getX(),
        //         e.getY(),
        //         e.isPrimaryButtonDown()
        //     );
        // });
        // scene.setOnKeyPressed(e -> {
        //     game.getInput().keyPressed(e.getCode());

        //     if(e.getCode() == KeyCode.F5) {
        //         game.printCollisionMap();
        //     }
        // });
        game.start();
    }

    public static void main(String[] args) {
        launch();
    }

}
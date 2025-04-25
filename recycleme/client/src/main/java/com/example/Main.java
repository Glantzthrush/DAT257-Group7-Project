package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.util.Objects;

public class Main extends Application {
    private static Scene mainScene;

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/MainView.fxml"));
        mainScene = new Scene(root);
        mainScene.getStylesheets().clear();
        mainScene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/lightMode.css")).toExternalForm());


        // Icon
        Image icon = new Image(Objects.requireNonNull(getClass().getResource("/images/main/logo.png")).toExternalForm());
        primaryStage.getIcons().add(icon);

        primaryStage.setTitle("RecycleMe");
        primaryStage.setScene(mainScene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }
    public static Scene getMainScene() {
        return mainScene;
    }
    public static void main(String[] args) {
        launch(args);
    }
}
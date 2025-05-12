package com.example;

import java.util.Objects;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {
    private static Scene mainScene;

    @Override
    public void start(Stage primaryStage) throws Exception {

        Parent root = FXMLLoader.load(getClass().getResource("/com/example/MainView.fxml"));
        mainScene = new Scene(root);
        mainScene.getStylesheets().clear();
      mainScene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/lightMode.css")).toExternalForm());


      // style.css filen
     // mainScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());


        // Icon
        Image icon = new Image(Objects.requireNonNull(getClass().getResource("/images/main/logo.png")).toExternalForm());
        primaryStage.getIcons().add(icon);
        primaryStage.setTitle("RecycleMe");
        primaryStage.setScene(mainScene);
        primaryStage.setMaximized(true);
        primaryStage.setMinWidth(1200);
        primaryStage.setMinHeight(800);
        primaryStage.setFullScreen(true);
        primaryStage.show();

    }
    public static Scene getMainScene() {
        return mainScene;
    }
    public static void main(String[] args) {
        launch(args);
    }
}

package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/MainView.fxml"));
        Scene scene = new Scene(root);

        // css file
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());


        // Icon
        Image icon = new Image(getClass().getResource("/images/main/logo.png").toExternalForm());
        primaryStage.getIcons().add(icon);

        primaryStage.setTitle("RecycleMe");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

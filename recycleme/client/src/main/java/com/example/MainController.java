package com.example;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.Node;
import javafx.scene.control.TitledPane;
import javafx.scene.web.WebView;

public class MainController {


    @FXML private Button closeButton;
    @FXML private HBox navHome;
    @FXML private HBox navMap;
    @FXML private HBox navQuiz;
    @FXML private HBox navGuide;
    @FXML private TitledPane titledPane;
    
    private HBox currentlyActive = null;
    private boolean isDarkTheme = false;

    public void initialize() {
        closeButton.setOnAction(e -> Platform.exit());
        navHome.setOnMouseClicked(e -> handleNavClick(navHome));
        navMap.setOnMouseClicked(e -> handleNavClick(navMap));
        navGuide.setOnMouseClicked(e -> handleNavClick(navGuide));
        navQuiz.setOnMouseClicked(e -> handleNavClick(navQuiz));

        handleNavClick(navHome);
        setContent("/com/example/HomeView.fxml", "Home");

    }
    @FXML
    private void toggleTheme() {
        Scene scene = Main.getMainScene();
        scene.getStylesheets().clear(); // Clear existing stylesheets

        if (isDarkTheme) {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/lightMode.css")).toExternalForm());

        } else {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/darkMode.css")).toExternalForm());
        }

        isDarkTheme = !isDarkTheme;
    }

    @FXML
    private void handleNavClick(HBox clicked) {
        if (currentlyActive != null) {
            currentlyActive.getStyleClass().remove("nav-item-active");
        }

        clicked.getStyleClass().add("nav-item-active");
        currentlyActive = clicked;

        switch (clicked.getId()) {
            case "navHome":
                setContent("/com/example/HomeView.fxml", "Home");
                break;
            case "navQuiz":
                setContent("/com/example/QuizView.fxml", "Quiz");
                break;
            case "navGuide":
                setContent("/com/example/GuideView.fxml", "Guide");
                break;
            case "navMap":
                setContent("/com/example/MapView.fxml", "Map");
                break;
            default:
                break;
        }
    }




    private void setContent(String fxmlPath, String title) {
        try {
            Node newContent = FXMLLoader.load(getClass().getResource(fxmlPath));
            titledPane.setContent(newContent);
            titledPane.setText(title);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
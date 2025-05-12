package com.example;

import java.awt.*;
import java.io.IOException;
import java.util.Objects;

import com.example.quiz.QuizController;
import com.example.quiz.QuizStartPageController;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import javafx.scene.control.TitledPane;
import javafx.scene.layout.HBox;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.Node;
import javafx.scene.control.TitledPane;
import javafx.scene.web.WebView;
import javafx.scene.image.ImageView;



public class MainController {


    @FXML private Button closeButton;
    @FXML private HBox navHome;
    @FXML private HBox navMap;
    @FXML private HBox navQuiz;
    @FXML private HBox navGuide;
    @FXML private TitledPane titledPane;
    @FXML private ImageView ThemeIcon;
    
    private HBox currentlyActive = null;
    private boolean isDarkTheme = false;


    public void initialize() {
        closeButton.setOnAction(e -> Platform.exit());
        navHome.setOnMouseClicked(e -> handleNavClick(navHome));
        navGuide.setOnMouseClicked(e -> handleNavClick(navGuide));
        navQuiz.setOnMouseClicked(e -> handleNavClick(navQuiz));

        ThemeIcon.setImage(new Image(
                Objects.requireNonNull(getClass().getResource("/images/main/moonicon.png")).toExternalForm()
        ));

        handleNavClick(navHome);
        setContent("/com/example/HomeView.fxml", "Home");


    }
    @FXML
    private void toggleTheme() {
        Scene scene = Main.getMainScene();
        scene.getStylesheets().clear(); // Clear existing stylesheets

        if (isDarkTheme) {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/lightMode.css")).toExternalForm());
            ThemeIcon.setImage(new Image(getClass().getResource("/images/main/moonicon.png").toExternalForm()));

        } else {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/darkMode.css")).toExternalForm());
            ThemeIcon.setImage(new Image(getClass().getResource("/images/main/sunicon.png").toExternalForm()));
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
                setContent("/com/example/QuizStartPageView.fxml", "Quiz");
                break;
            case "navGuide":
                setContent("/com/example/GuideView.fxml", "Guide");
                break;
            default:
                break;
        }
    }


    public void setContent(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Node newContent = loader.load();

            Object controller = loader.getController();

            if (controller instanceof QuizStartPageController) {
                 ((QuizStartPageController) controller).setMainController(this);

            }else if (controller instanceof QuizController) {
                System.out.println("QuizController" + controller);
                ((QuizController) controller).setMainController(this);
            }

            titledPane.setContent(newContent);
            titledPane.setText(title);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void showQuizStartPage(int score){
        try {   
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/QuizStartPageView.fxml"));
            Node newContent = loader.load();


            Object controller = loader.getController();
            ((QuizStartPageController) controller).setScore(score);
            ((QuizStartPageController) controller).setMainController(this);


            titledPane.setContent(newContent);
            titledPane.setText("Quiz");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
package com.example.quiz;

import com.example.MainController;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;

public class QuizStartPageController {
    
    @FXML private ImageView quizImageView;
    @FXML private Text score;

    private MainController mainController;


    public void initialize() {
        quizImageView.setOnMouseClicked(e -> handleStartQuiz());

    }


    @FXML
    private void handleStartQuiz() {
        mainController.setContent("/com/example/QuizView.fxml", "Quiz");

    }

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    @FXML
    public void setScore(int finalScore) {
        System.out.println("Final score: " + finalScore);
        this.score.setText("Score: " + finalScore);
    }

}

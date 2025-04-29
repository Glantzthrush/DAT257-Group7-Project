package com.example.guide;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class GuideCardController {

    @FXML private Label GuideCardTitle;
    @FXML private Label GuideCardDescription;
    @FXML private ImageView GuideCardImage;

    public void setCardData(String title, String description, String imagePath) {
        GuideCardTitle.setText(title);
        GuideCardDescription.setText(description);
        GuideCardImage.setImage(new Image(getClass().getResourceAsStream(imagePath)));
    }
}

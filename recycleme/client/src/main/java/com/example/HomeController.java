package com.example;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.web.WebView;

import java.net.URL;

public class HomeController {

    @FXML
    private AnchorPane mapPane ;

    public void initialize() {
        loadMap();
    }


 private void loadMap() {
        WebView webView = new WebView();
     Platform.runLater(() -> {
         URL mapURL = getClass().getResource("/HTMLfile.html");
         if (mapURL != null) {
             webView.getEngine().load(mapURL.toExternalForm());
         } else {
             webView.getEngine().loadContent("<h1>Map not found</h1>");
         }
         AnchorPane.setTopAnchor(webView, 0.0);
         AnchorPane.setBottomAnchor(webView, 0.0);
         AnchorPane.setLeftAnchor(webView, 0.0);
         AnchorPane.setRightAnchor(webView, 0.0);

// Add the WebView to your contentArea
         mapPane.getChildren().add(webView);
     });
    }




}

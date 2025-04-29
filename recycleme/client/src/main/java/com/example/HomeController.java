package com.example;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Flow;

public class HomeController{



    @FXML
    private AnchorPane mapPane ;
    @FXML
    private FlowPane pinListPane;

    public void initialize() {
        loadMap();
    }

 private void loadMap() {
        WebView webView = new WebView();
        WebEngine webEngine = webView.getEngine();
     Platform.runLater(() -> {
         URL mapURL = getClass().getResource("/HTMLfile.html");
         if (mapURL != null) {
             webView.getEngine().load(mapURL.toExternalForm());
         } else {
             webView.getEngine().loadContent("<h1>Map not found</h1>");
         }
         webEngine.documentProperty().addListener((obs, oldDoc, newDoc) -> {
             if (newDoc != null) {
                 JSObject window = (JSObject) webEngine.executeScript("window");
                 window.setMember("java", new BridgeAPI());
             }
            });

         AnchorPane.setTopAnchor(webView, 0.0);
         AnchorPane.setBottomAnchor(webView, 0.0);
         AnchorPane.setLeftAnchor(webView, 0.0);
         AnchorPane.setRightAnchor(webView, 0.0);

// Add the WebView to your contentArea
         mapPane.getChildren().add(webView);
         Label testLabel = new Label("Test Label");
         pinListPane.getChildren().add(testLabel);
         PinListItemController testItem = new PinListItemController();
         testItem.setPinListItemName("Test Name");
         testItem.setPinListItemAddress("Test Address");
         pinListPane.getChildren().add(testItem);

     });
    }
    public void updateNearestPins() {
        pinListPane.getChildren().clear();
        // Implement the logic to update the nearest pins on the map
        // This could involve calling a JavaScript function in the WebView
        // or updating the data source for the map.

        List<AVS> pins = BridgeAPI.getAVSList();

        for (AVS i : pins){
            PinListItemController pinlist = new PinListItemController();
            pinlist.setPinListItemName((i.getName()));
            pinlist.setPinListItemAddress((i.getAddress()));
            pinListPane.getChildren().add(pinlist);
        }
    }

 }


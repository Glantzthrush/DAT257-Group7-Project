package com.example;

import com.example.guide.GuideCardController;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;


import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Flow;

public class HomeController {

    private static HomeController instance;
    private final PinListItemController pinlistitemcontroller = new PinListItemController();
    @FXML
    private AnchorPane mapPane ;
    @FXML
    private FlowPane pinListPane;

    public static HomeController getInstance() {return instance;}

    public void initialize() {
        instance = this;
        loadMap();
    }

    public AnchorPane createPinlistItem(String name, String address) throws IOException {
        try{FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/PinListItem.fxml"));
            AnchorPane pane = loader.load();

        PinListItemController controller = loader.getController();
        AnchorPane card = loader.load();

        //controller.setPinListItemName(name);
        //controller.setPinListItemAddress(address);

        return pane;
        }catch (IOException e){
            throw new RuntimeException(e);
        }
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
     });
    }

    public void updateNearestPins() {
        List<AVS> pins = BridgeAPI.getAVSList();
        for (AVS i : pins){
            System.out.println(i.getName() + " " + i.getAddress());
            pinListPane.getChildren().add(pinlistitemcontroller.createPinListItem(i.getName(), i.getAddress()));
        }
    }

 }


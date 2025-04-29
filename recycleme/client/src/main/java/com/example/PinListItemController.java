package com.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;



public class PinListItemController extends AnchorPane {

    @FXML
    private Label pinListItemName;
    @FXML
    private Label pinListAddress;

    public PinListItemController() {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PinListItem.fxml"));
        try {
            fxmlLoader.load();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println("Loading PinListItem.fxml...");
    }
    public void setPinListItemName(String name) {
        pinListItemName.setText(name);
    }
    public void setPinListItemAddress(String address) {
        pinListAddress.setText(address);
    }





}

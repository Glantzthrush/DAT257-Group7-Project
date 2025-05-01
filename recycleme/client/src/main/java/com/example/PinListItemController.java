package com.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import java.io.IOException;


public class PinListItemController  {

    @FXML
    private Label pinListItemName;
    @FXML
    private Label pinListAddress;

    @FXML
    private FlowPane pinListPane;



    public void  setPinListItem(String name, String address) {
        pinListItemName.setText(name);
        pinListAddress.setText(address);
    }

    public AnchorPane createPinListItem(String name, String address) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/PinListItem.fxml"));
            AnchorPane item = loader.load();

            PinListItemController controller = loader.getController();
            controller. setPinListItem(name, address);

            return item;
        } catch (IOException e) {
            e.printStackTrace();
            return new AnchorPane();
        }
    }



}

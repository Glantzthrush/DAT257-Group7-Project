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
    private AnchorPane pinListItem;

    private static PinListItemController selectedItem;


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
    @FXML
    private void SelectListItem(){
        if (selectedItem != null && selectedItem != this) {
            selectedItem.pinListItem.getStyleClass().remove("selected");
        }

        if (!pinListItem.getStyleClass().contains("selected")) {
            pinListItem.getStyleClass().add("selected");
        }
        selectedItem = this;
        //HomeController homeController = HomeController.getInstance();
        //homeController.selectCity(HomeController.getMap().get(LabelCities.getText().toLowerCase()));
    }


}

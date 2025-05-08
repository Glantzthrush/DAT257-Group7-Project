package com.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;

import java.io.IOException;

public class CitiesListItemController {

    @FXML
    private Label LabelCities;
    @FXML
    private AnchorPane rootPane;

    @FXML
    private FlowPane pinListPane;
    private static CitiesListItemController selectedItem;

 public void selectCity() {
        if (selectedItem != null && selectedItem != this) {
            selectedItem.rootPane.getStyleClass().remove("selected");
        }

        if (!rootPane.getStyleClass().contains("selected")) {
            rootPane.getStyleClass().add("selected");
        }
        selectedItem = this;
        HomeController homeController = HomeController.getInstance();
        homeController.selectCity( HomeController.getMap().get(LabelCities.getText().toLowerCase()));
    }

    public void  setCitiesListItem(String name) {
        LabelCities.setText(name);
    }

    public AnchorPane createCitiesListItem(String name) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/CitiesListItem.fxml"));
            AnchorPane item = loader.load();

           CitiesListItemController controller = loader.getController();
            controller.setCitiesListItem(name);

            return item;
        } catch (IOException e) {
            e.printStackTrace();
            return new AnchorPane();
        }
    }




}

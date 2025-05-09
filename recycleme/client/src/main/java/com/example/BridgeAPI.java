package com.example;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.application.Platform;
import javafx.scene.web.WebEngine;


import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BridgeAPI extends AVS{

    private final List<AVS> listPins = new ArrayList<>();
    private final Gson gson = new Gson();

    private BridgeAPI(){
        // Private constructor to prevent instantiation
    }

    private static BridgeAPI  instance;

    public static BridgeAPI getInstance() {
        if (instance == null) {
            instance = new BridgeAPI();
        }
        return instance;
    }



    public void receiveData(String data) {
            Type listType = new TypeToken<List<AVS>>() {}.getType();
            List<AVS> received  = gson.fromJson(data, listType);
            listPins.clear();
            listPins.addAll(received);

            Platform.runLater(() -> {
                HomeController controller = HomeController.getInstance();
                    controller.updateNearestPins();
            });
        }

    public List<AVS> getAVSList(){
            return listPins;
        }


    public void sendData(String municipality, WebEngine webEngine) {
        if (webEngine.getDocument() != null) {
            webEngine.executeScript("getPosition('" + municipality + "')");
            //System.out.println("Sent municipality code: " + municipality);
        } else {
            System.out.println("webEngine is NULL");
        }
    }

    public void selectPin(AVS pin, WebEngine webEngine) {
        if (webEngine.getDocument() != null) {
            webEngine.executeScript("jumpToMarker('" + pin.getName() + "')");
        } else {
            System.out.println("webEngine is NULL");
        }
    }


}

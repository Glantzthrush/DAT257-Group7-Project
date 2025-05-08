package com.example;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.application.Platform;
import javafx.scene.web.WebEngine;


import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BridgeAPI extends AVS{

    private static final List<AVS> listPins = new ArrayList<>();
    private final Gson gson = new Gson();



    public void receiveData(String data) {

            Type listType = new TypeToken<List<AVS>>() {}.getType();
            List<AVS> received  = gson.fromJson(data, listType);
            //System.out.println("Received data: " + data);
            listPins.clear();
            listPins.addAll(received);
            //System.out.println("print list" + listPins)
            Platform.runLater(() -> {
                HomeController controller = HomeController.getInstance();
                    controller.updateNearestPins();
            });
        }

    public static List<AVS> getAVSList(){
            return listPins;
        }


    public static void sendData(String municipality, WebEngine webEngine) {
        if (webEngine.getDocument() != null){
            webEngine.executeScript("getPosition(" + municipality + ")");
            System.out.println("Sent municipality code: " + municipality);
            }else {
                System.out.println("webEngine is NULL");
                }
        }




}

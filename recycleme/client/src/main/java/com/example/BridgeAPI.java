package com.example;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BridgeAPI extends AVS{

    private static final List<AVS> listPins = new ArrayList<>();
    private final Gson gson = new Gson();


        public void receiveData(String data) {

            Type listType = new TypeToken<List<AVS>>() {}.getType();
            List<AVS> listPins  = gson.fromJson(data, listType);

               // System.out.println("print list" + listPins);

        }

        public static List<AVS> getAVSList(){
            return listPins;
        }







}

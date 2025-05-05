package com.example.clientnetwork;


import java.io.ObjectInputStream;

import com.example.quiz.model.Item;
import com.example.quiz.model.ItemList;
import com.example.quiz.ObservableMap;


public class ClientRunnable implements Runnable {

    private ObjectInputStream ois;
    private ObservableMap oMap;

    public ClientRunnable(ObjectInputStream ois) {
        this.ois = ois;
        oMap = new ObservableMap();
    }
    
 

    @Override
    public void run() {
        try {
            while (true) {
                Object receivedObject = ois.readObject();
                System.out.println("Received object: " + receivedObject);

                 if (receivedObject instanceof ItemList) {
                       
                    ItemList itemList = (ItemList) receivedObject;

                    for ( Item item : itemList.getItems()) {
                        System.out.println(item.toString());
                        }


                    oMap.notify("itemlist", itemList);
                        
                }else {
                    System.out.println("Received unkownobject: " + receivedObject);
                  }
            
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ObservableMap getObservableMap(){
        return oMap;
    }

    


}



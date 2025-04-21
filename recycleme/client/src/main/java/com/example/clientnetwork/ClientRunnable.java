package com.example.clientnetwork;


import java.io.ObjectInputStream;

import com.example.model.Item;
import com.example.model.ItemList;


public class ClientRunnable implements Runnable {

    private ObjectInputStream ois;

    public ClientRunnable(ObjectInputStream ois) {
        this.ois = ois;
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
                        
                }else {
                    System.out.println("Received unkownobject: " + receivedObject);
                  }
            
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}



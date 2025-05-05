package com.example.server;

import java.util.List;

import com.example.db.PortalConnection;
import com.example.quiz.model.Item;
import com.example.quiz.model.ItemList;

public class ItemListHandler {

    ImageHandler imageHandler = new ImageHandler();

    public ItemListHandler() {
    }

    public ItemList ItemListRequest(){

        try {

            List<Item> itemList = PortalConnection.getInstance().getItems();
            
            for (Item item : itemList) {
                item.setImage(imageHandler.loadImageFromResource(item.getImageAddress()));
                System.out.println(item.toString());
            }
            
            return new ItemList(itemList);


        } catch (Exception e) {
            System.err.println("Couldnt get items from PortalConnection");
            e.printStackTrace();
        }
        return null;

    }

}

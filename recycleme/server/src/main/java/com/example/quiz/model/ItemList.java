package com.example.quiz.model;

import java.io.Serializable;
import java.util.List;

public class ItemList implements Serializable, Visitable {
    List<Item> items;
    
    public ItemList(List<Item> items) {
        this.items = items;
    }
    public ItemList() {
    }

    public List<Item> getItems() {
        return items;
    }
    public void setItems(List<Item> items) {
        this.items = items;
    }
    public void addItem(Item item) {
        items.add(item);
    }
    public void removeItem(Item item) {
        items.remove(item);
    }

    public int getTotalItems() {
        return items.size();
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

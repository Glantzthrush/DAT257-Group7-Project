package com.example.quiz;

import java.util.*;

public class ObservableMap {
    
    private HashMap<String, List<Observer>> observerMap;
    private List<Observer> observers;

    public ObservableMap() {
        observerMap = new HashMap<>();
    }

    public void addSubscriber(String key, Observer obs) {

        List<Observer> observers = observerMap.get(key);
        if(observers == null) {
            observers = new LinkedList<>();
            observerMap.put(key, observers);
        }
        observers.add(obs);
    }

    public void removeSubscriber(String key, Observer obs) {
        observers = observerMap.get(key);
        if(observers != null) {
            observers.remove(obs);
        }
    }

    public void notify(String key, Object obj) {
        observers = observerMap.get(key);
        if(observers != null) {
            for(Observer obs : observers) {
                obs.update(obj);
            }
        }
    }

}




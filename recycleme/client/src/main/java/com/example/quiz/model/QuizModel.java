package com.example.quiz.model;

import java.util.List;
import com.example.quiz.BinType;

public class QuizModel {

    private List<Item> wasteItems;
    private int score = 0;
    private int currentIndex = 0;


    //Konstruktorn. Instansen skapas med en lista av avfall
    public QuizModel(List<Item> wasteItems) {
        this.wasteItems = wasteItems;
        
    }


    // Retunerar namnet på itemet som index pekar på.
    public String getCurrentItemName() {
        return getCurrentWasteItem().getName();
    }

    public String getCurrentItemHint() {
        return getCurrentWasteItem().getInfo();
    }
 
    // Hur många objekt finns totalt
    public int getTotalItems() {
        return wasteItems.size();
    }


    // Vilken “nummer” av antalet items
    public int getItemNumber() {
        return currentIndex + 1;
    }


    //retunerar det aktuella itemet som ska slängas
    public Item getCurrentWasteItem() {
        return wasteItems.get(currentIndex);
    }


    // En hasNext metod som kontrollerar om det finns fler "waste" i arrayen
    public boolean hasNext() {
        return currentIndex < wasteItems.size() - 1;
    }


    //Ökar indexet för att få nästa item i listan
    public void increaseIndex() {
        if(hasNext()) {
            currentIndex++;
        }
    }


    // retunerar poängen
    public int getScore() {
        return score;
    }


    // ökar poängen
    public void increaseScore() {
        this.score++;
    }

    // Granskar svaret 
    /* 
    public void submitAnswer(BinType selectedBin) {
        Item current = getCurrentWasteItem();
        if (current.getBin().equalsIgnoreCase(selectedBin.name())) {
            increaseScore();
        }
        increaseIndex();
    }*/

    /**
 * Kollar svaret, uppdaterar score/index och returnerar true om rätt.
 */
public boolean submitAnswer(BinType selectedBin) {
    Item current = getCurrentWasteItem();
    boolean correct = current.getBin().equalsIgnoreCase(selectedBin.name());
    if (correct) {
        increaseScore();
    }
    increaseIndex();
    return correct;
}


}
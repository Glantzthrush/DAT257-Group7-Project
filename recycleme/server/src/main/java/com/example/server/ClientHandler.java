package com.example.server;

import java.io.IOException;
import java.io.ObjectOutputStream;

import com.example.quiz.model.Answer;
import com.example.quiz.model.Item;
import com.example.quiz.model.ItemList;
import com.example.quiz.model.Question;
import com.example.quiz.model.Visitor;

public class ClientHandler implements Visitor{
    private ObjectOutputStream oos;
    private ItemListHandler itemListHandler;

    public ClientHandler(ObjectOutputStream oos){
        this.oos = oos;
        this.itemListHandler = new ItemListHandler();
    }


    @Override
    public void visit(Item item) {

        System.out.println("Item: " + item.toString());
    }
    
    public void visit(ItemList itemList) {

        itemList = itemListHandler.ItemListRequest();

        for (Item item : itemList.getItems()) {
            System.out.println("Item: " + item.toString());
        }

        writeOutputStream(itemList);

    }
   
    public void visit(Question question) {
        System.out.println("Question: " + question.toString());
    }

    public void visit(Answer answer) {
        System.out.println("Answer: " + answer.toString());
    }



 private synchronized void writeOutputStream(Object obj){
        try {
            oos.writeObject(obj);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   /* 
    public void handleAnswerRequest(Answer a){

        try {
           Answer answer = PortalConnection.getInstance().getAnswer(a.getId());
           writeOutputStream(answer);

        } catch (Exception e) {
            System.err.println("Couldnt get Question");
        }

    }
*/


    /* 
    public void handleQuestionRequest(Question q){

        try {


            Question question = PortalConnection.getInstance().getQuestion(q.getId());
            System.out.println(question.toString());
         
            writeOutputStream(question);

        } catch (Exception e) {
            System.err.println("Couldnt get Question");
            e.printStackTrace();
        }

    }
    */

  
}

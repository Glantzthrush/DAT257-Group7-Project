package com.example;

import java.sql.SQLException;

import com.example.db.PortalConnection;
import com.example.model.Answer;
import com.example.model.Question;

public class App {
    public static void main(String[] args) {
        try {
            PortalConnection portal = PortalConnection.getInstance();
            
            Question question = portal.getQuestion(1);
            Answer answer = portal.getAnswer(1);
            
            if (question == null) {
                System.out.println("Hittade ingen fråga med id 1.");
                return;
            }
            
            System.out.println("Fråga: " + question.getQuestion());
            System.out.println("Beskrivning: " + question.getDescription());
            System.out.println("Bildadress: " + question.getImage_address()); // eller getImage_adress() beroende på din implementation
            
            if (answer != null) {
                System.out.println("Svar: " + answer.getAnswer());
            } else {
                System.out.println("Hittade inget svar för fråga med id 1.");
            }
        } catch (SQLException e) {
            System.err.println("Databasfel uppstod: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

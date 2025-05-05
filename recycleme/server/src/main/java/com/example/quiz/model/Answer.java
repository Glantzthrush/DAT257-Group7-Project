
package com.example.quiz.model;

import java.io.Serializable;


public class Answer implements Serializable, Visitable {
    
    private String answer;
    private boolean isCorrect;
    private int id;

    public Answer(int id, String answer) {
        this.answer = answer;
        this.id = id;
    }
    public String getAnswer() {
        return answer;
    }
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    public boolean isCorrect() {
        return isCorrect;
    }
    public void setCorrect(boolean isCorrect) {
        this.isCorrect = isCorrect;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    

    @Override
    public String toString() {
        return "Answers{" +
                "answer='" + answer + '\'' +
                ", isCorrect=" + isCorrect +
                ", id=" + id +
                '}';
    }


    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

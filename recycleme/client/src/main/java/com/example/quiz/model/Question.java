
package com.example.quiz.model;

import java.io.Serializable;

public class Question implements Serializable, Visitable{
    private String question;
    private int id;
    private String description;
    private String image_address;
    private byte[] image;

    public Question(String question, int id, String description, String image_address) {
        this.question = question;
        this.id = id;
        this.description = description;
        this.image_address = image_address;
    }
    public String getQuestion() {
        return question;
    } 
    public void setQuestion(String question) {
        this.question = question;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public byte[] getImage() {
        return image;
    }
    public void setImage(byte[] image) {
        this.image = image;
    }
    public String getImageAddress() {
        return image_address;
    }
    
    public void setImageAddress(String image_adress) {
        this.image_address = image_adress;
    }
    
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Questions{" +
                "question='" + question + '\'' +
                ", id=" + id +
                ", description='" + description + '\'' +
                ", image=" + image +
                '}';
    }

}

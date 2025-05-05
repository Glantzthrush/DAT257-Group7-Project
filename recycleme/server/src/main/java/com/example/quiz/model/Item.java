package com.example.quiz.model;

import java.io.Serializable;



public class Item implements Serializable, Visitable {
    private String name;
    private byte[] image;
    private String imageAddress;
    private String bin;
    private String info;

    public Item(String name, String imageAddress, String bin, String info){
        this.name = name;
        this.imageAddress = imageAddress;
        this.bin = bin;
        this.info = info;
    }
    
    public Item(String name){
        this.name = name;
    }

  


    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }
    
    public byte[] getImage(){
        return image;
    }
    public void setImage(byte[] image){
        this.image = image;
    }
    public String getImageAddress(){
        return imageAddress;
    }
    public void setImageAddress(String imageAddress){
        this.imageAddress = imageAddress;
    }

    public String getBin(){
        return bin;
    }
    public void setBin(String bin){
        this.bin = bin;
    }
    public String getInfo(){
        return info;
    }
    public void setInfo(String info){
        this.info = info;
    }
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "item{" +
                "name='" + name + '\'' +
                ", image=" + image +
                ", imageAdress='" + imageAddress + '\'' +
                ", bin='" + bin + '\'' +
                ", info='" + info + '\'' +
                '}';
    }
    


}

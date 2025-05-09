package com.example;

public class AVS{
    private String Name;
    private String Address;

    // Getters (needed for Label display)
    public String getName() { return Name; }
    public String getAddress() { return Address; }

    @Override
    public String toString() {
        return "AVS{Name='" + Name + "', Address='" + Address + "'}";
    }
}
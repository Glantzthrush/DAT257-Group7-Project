package com.example.server;

import java.io.IOException;
import java.io.InputStream;

public class ImageHandler {


     public byte[] loadImageFromResource(String imagePath) {
    try (InputStream is = getClass().getClassLoader().getResourceAsStream(imagePath)) {
         if (is == null) {
             System.err.println("Couldnt find picture: " + imagePath);
             return new byte[0];
         }
         return is.readAllBytes();
    } catch (IOException e) {
         e.printStackTrace();
         return new byte[0];
    }
}

    
}

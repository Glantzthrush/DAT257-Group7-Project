package com.example.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.example.quiz.model.Visitable;
import com.example.quiz.model.Visitor;

public class ServerRunnable implements Runnable{

    private Socket socket;

    public ServerRunnable(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            Visitor visitor = new ClientHandler(oos);

            while (true){ 
             
                Object receivedObject = ois.readObject();

                System.out.println("receivedObject" + receivedObject);
                
                if(receivedObject instanceof Visitable) {
                    ( (Visitable) receivedObject).accept(visitor);
                 }
            
            }
        }catch (IOException | ClassNotFoundException e){
                System.err.println(e);
                System.out.println("Client disconnected");
        }
        
    
    }
    
}

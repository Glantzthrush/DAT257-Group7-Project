package com.example.server;

import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer {
    

    public SocketServer() {
        ServerSocket ss = null;
        try {
            ss = new ServerSocket(6666);
            System.out.println("Waiting for a client connection request...");   

            while(true) {
                Socket s = ss.accept();
                System.out.println("Client connected");


                ServerRunnable serverRunnable = new ServerRunnable(s);
                new Thread(serverRunnable).start();
            }

        } catch (Exception e) {
            System.err.println(e);
        } finally {
            try {
                if (ss != null) {
                    ss.close();
                    System.out.println("Server socket closed.");
                }
            } catch (Exception e) {
                System.out.println("Error closing server socket: " + e.getMessage());
            }
        }
    }


      public static void main(String[] args) {
         new SocketServer();
    }


}

package com.example.clientnetwork;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.example.quiz.model.Answer;
import com.example.quiz.model.ItemList;
import com.example.quiz.model.Question;

public final class ClientNetwork {

    private static ClientNetwork instance;
    private ObjectOutputStream oos;
    private ObjectInputStream ois;
    private ClientRunnable clientRunnable;

    private ClientNetwork() {
        try {
            System.out.println("Client started");
            Socket socket = new Socket("localhost", 6666);

            oos = new ObjectOutputStream(socket.getOutputStream());
            oos.flush();

            ois = new ObjectInputStream(socket.getInputStream());

            clientRunnable = new ClientRunnable(ois);

            new Thread(clientRunnable).start();

        } catch (Exception e) {
            System.err.println(e);
        }
    }


    public void getQuestion(Question q) {
        try {
            oos.writeObject(q);
            oos.flush();
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void getAnswer(Answer a) {
        try {
            oos.writeObject(a);
            oos.flush();
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void getItemList(ItemList i) {
        try {
            oos.writeObject(i);
            oos.flush();
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public static ClientNetwork getInstance() {
        if (instance == null) {
            instance = new ClientNetwork();
        }
        return instance;
    }

    public ClientRunnable getClientRunnable() {
        return clientRunnable;
    }


}

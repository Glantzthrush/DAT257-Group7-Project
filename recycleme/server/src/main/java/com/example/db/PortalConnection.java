package com.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.example.quiz.model.Answer;
import com.example.quiz.model.Item;
import com.example.quiz.model.Question;


public final class PortalConnection {
    private static PortalConnection instance;

    static final String DBNAME = "postgres";
    static final String DATABASE = "jdbc:postgresql://localhost/" + DBNAME;
    static final String USERNAME = "postgres";
    static final String PASSWORD = "postgres";

    private Connection conn;

    public PortalConnection() throws SQLException, ClassNotFoundException {
        this(DATABASE, USERNAME, PASSWORD);
    }

    public PortalConnection(String db, String user, String pwd) throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        Properties props = new Properties();
        props.setProperty("user", user);
        props.setProperty("password", pwd);
        conn = DriverManager.getConnection(db, props);
    }

    public Question getQuestion(int id) throws SQLException {
        String sql = "SELECT * FROM questions WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Question(
                        rs.getString("question"),
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getString("image_address")
                    );
                }
            }
        }
        return null;
    }

    public Answer getAnswer(int questionId) throws SQLException {
        String sql = "SELECT * FROM answers WHERE question_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, questionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Answer(
                        rs.getInt("id"),
                        rs.getString("answer")
                    );
                }
            }
        }
        return null;
    }


    public List<Item> getItems() throws SQLException {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                items.add(new Item(
                    rs.getString("name"),
                    rs.getString("image_address"),
                    rs.getString("bin"),
                    rs.getString("info")
                ));
            }
        }
        return items;
    }

    public static PortalConnection getInstance() {
        if (instance == null) {
            try {
                instance = new PortalConnection();
            } catch (ClassNotFoundException e) {
                System.err.println("ERROR!\nYou do not have the Postgres JDBC driver (e.g. postgresql-42.5.1.jar) in your runtime classpath!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return conn;
    }
}

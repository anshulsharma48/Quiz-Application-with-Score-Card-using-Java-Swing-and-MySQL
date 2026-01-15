package com.quizapp.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    private DB() {}

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/quizdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
            "anshul",
            "anshuljims"
        );
    }
}

package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBConnectionDemo {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/college_db", "root",
                "Lavanya@28005");
        System.out.println("Connected Established.....!!!!");


    }
}
package com.jdbc;

import java.sql.*;

public class JDBCInsertDemo {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.
                getConnection("jdbc:mysql://localhost:3306/college_db",
                        "root",
                        "Lavanya@28005");
        System.out.println("Connection Established...!!!");
        int id = 7;
        String name = "Lavanya";
        int age = 20;
        String course = "CSE";
        int marks = 85;
        PreparedStatement ps = connection.
                prepareStatement("INSERT INTO student values(?,?,?,?,?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, course);
        ps.setInt(5, marks);
    }
}
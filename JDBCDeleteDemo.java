package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCDeleteDemo {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.
                getConnection("jdbc:mysql://localhost:3306/college_db",
                        "root",
                        "Lavanya@28005");
        System.out.println("Connection Established...!!!");
        String name ="Sanjay";
        PreparedStatement ps = connection.
                prepareStatement("DELETE FROM student Where name=?");
        ps.setString(1, name);
        int i = ps.executeUpdate();
        if(i>0){
            System.out.println("Student Deleted Successfully...!!!");
        }else{
            System.out.println("Student Deleted Failed...!!!");
        }
        ps.close();
        connection.close();
    }
}
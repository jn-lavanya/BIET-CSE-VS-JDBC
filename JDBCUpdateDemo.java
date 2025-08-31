package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCUpdateDemo {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.
                getConnection("jdbc:mysql://localhost:3306/college_db",
                        "root",
                        "Lavanya@28005");
        System.out.println("Connected Established...!!!!");
        String name = "Sanjay";
        String course = "CSE";
        PreparedStatement ps = connection.
                prepareStatement("UPDATE student set course = ? WHERE name = ?" );
        ps.setString(1, course);
        ps.setString(2, name);
        int i = ps.executeUpdate();
        if(i>0){
            System.out.println("Update Successful");
        }else{
            System.out.println("Update Failed");
        }
        ps.close();
        connection.close();
    }
}

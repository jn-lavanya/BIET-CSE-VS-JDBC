package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCReadDemo {
    public static void main (String[] args) throws Exception{
        Class.forName(
                "com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.
                getConnection("jdbc:mysql://localhost:3306/college_db", "root", "Lavanya@28005");
        System.out.println("Established Connection");
        Statement statement = connection.createStatement();
        ResultSet rs = statement.
                executeQuery("SELECT * FROM student");
        while (rs.next()) {
            System.out.println(rs.getInt(1) +"\t"+
                    rs.getString(2)
                    + "\t"+ rs.getInt(3)
                    +"\t"+ rs.getString(4)
                    + "\t"+ rs.getInt(5));
        }
        rs.close();
        statement.close();
        connection.close();
    }
}
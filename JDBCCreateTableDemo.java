package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCCreateTableDemo {
    public static void main(String[] args) {
        String url= "jdbc:mysql://localhost:3306/college_db";
        String username="root";
        String password="Lavanya@28005";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.
                    getConnection(url,username,password);
            Statement statement = connection.createStatement();
            String createTableQuery = "CREATE TABLE teacher(" +
                    "id  INT PRIMARY KEY AUTO_INCREMENT , " +
                    "name VARCHAR(50)," +
                    "age INT, " +
                    "salary DOUBLE)";
            statement.execute(createTableQuery);
            System.out.println("Table Created...!!!!");
        }catch(SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }
}

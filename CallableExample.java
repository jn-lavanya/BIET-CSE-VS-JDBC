package com.jdbc;

import java.sql.*;

public class CallableExample {
    public static void main(String[] args){
        String url= "jdbc:mysql://localhost:3306/college_db";
        String username="root";
        String password="Lavanya@28005";
        try{
            Connection connection = DriverManager.
                    getConnection(url,username,password);
            CallableStatement cs = connection.
                    prepareCall("{call getStudentName(?,?)}");
            cs.setInt(1,1);
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            String studentName=cs.getString(2);
            System.out.println("Student Name: " +studentName);
        }catch(Exception e){
            e.printStackTrace();}
    }
}
package com.payroll;

import com.payroll.util.DBConnection;
import java.sql.Connection;

public class TestDB {
    public static void main(String[] args){
        Connection conn = DBConnection.getConnection();
        if(conn != null){
            System.out.println("Database connected successfully!");
        } else {
            System.out.println("Database connection failed.");
        }
    }
}

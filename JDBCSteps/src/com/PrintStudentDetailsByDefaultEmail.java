package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PrintStudentDetailsByDefaultEmail {
    public static void main(String[] args) {
       
        String select = "SELECT * FROM student_details WHERE Stu_Emailid='sunday@gmail.com'";

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/m16_advance_java?user=root&password=Root@123"
            );

            // 3. Create Statement
            Statement st = connection.createStatement();

            // 4. Execute Query
            ResultSet res = st.executeQuery(select);

            // 5. Check and Print Results
            if (res.isBeforeFirst()) {
                while (res.next()) {
                    System.out.println("Student ID    : " + res.getInt("Stu_Id"));
                    System.out.println("Student Name  : " + res.getString("Stu_Name"));
                    System.out.println("Student Email : " + res.getString("Stu_Emailid"));
                    System.out.println("Student Mobile: " + res.getLong("Stu_Mobileno"));
                    System.out.println("Student %     : " + res.getDouble("Stu_Percentage"));
                    
                }
            } else {
                System.out.println("No Data Found for email: sunday@gmail.com");
            }

           

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}

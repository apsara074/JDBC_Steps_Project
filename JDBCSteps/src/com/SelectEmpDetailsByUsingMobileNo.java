package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SelectEmpDetailsByUsingMobileNo {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Employee Mobile Number : ");
	long emobile=sc.nextLong();
	String select="select * from employee_details where Emp_Mobile_No=?";
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/m16_advance_java?user=root&password=Root@123");
		PreparedStatement preparedStat=connection.prepareStatement(select);
		System.out.println("Before Setters : "+preparedStat);
		preparedStat.setLong(1, emobile);
		System.out.println("After Setters : "+preparedStat); 
                //		complete query
		ResultSet res=preparedStat.executeQuery();
		
			if(res.next()) {
				System.out.println("Employee Name : "+res.getString("Emp_Name"));
			}
			else {
				System.out.println("No data found");
			}
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}

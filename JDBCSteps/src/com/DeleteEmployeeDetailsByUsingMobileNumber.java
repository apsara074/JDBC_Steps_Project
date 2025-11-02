package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteEmployeeDetailsByUsingMobileNumber {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Employee Mobile Number : ");
	long emobile=sc.nextLong();
	System.out.println("Enter Employee Email-Id");
	String email=sc.next();
	String delete="DELETE FROM employee_details WHERE Emp_Mobile_No=? AND Emp_Emailid=?";
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/m16_advance_java?user=root&password=Root@123");
		PreparedStatement preparedStat=connection.prepareStatement(delete);
		System.out.println("Before Setters : "+preparedStat);
		preparedStat.setLong(1, emobile);
		preparedStat.setString(2,email );
		System.out.println("After Setters : "+preparedStat); 
                //		complete query
		int res=preparedStat.executeUpdate();
		
			if(res>0) {
				System.out.println("Employee Details are Deleted");
			}
			else {
				System.out.println("Employee Details are Not Deleted");
			}
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}

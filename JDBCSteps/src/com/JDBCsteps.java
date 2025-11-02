package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCsteps {
public static void main(String[] args) {
	String insert="insert into m16_advance_java.employee_details( Emp_Name, Emp_Salary, Emp_Mobile_No, Emp_Deptno, Emp_Emailid) values('Ayesha',65000,9762418907,20,'ayesha@gmail.com')";
	try {
       //1) Load the Driver Class	
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Class Loaded");
      //2) Establish the Connection 	
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=Root@123");
		System.out.println("Connection Established Between Java Application to MySql Application");
		
      //3) Create The Platform	
		Statement st =connection.createStatement();
		
		System.out.println("Platform Created");
      //4) Execution of Queries
		int res=st.executeUpdate(insert);
		System.out.println(res);
      //5)Resultant Data		
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}

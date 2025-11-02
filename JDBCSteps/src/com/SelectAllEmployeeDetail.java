package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllEmployeeDetail {
public static void main(String[] args) {
	String select="Select * from m16_advance_java.employee_details";  
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=Root@123");
		Statement st=connection.createStatement();
	    ResultSet resultSet	=st.executeQuery(select);
      //1) Checking the data	    
	    while(resultSet.next())
	    {
	    	 //2)Getting the data from resultset or from buffer memory	  
	    	String ename=resultSet.getString("Emp_Name");
	    	int edeptno=resultSet.getInt("Emp_Deptno");
	    	Double esal=resultSet.getDouble("Emp_Salary");
	    	Long emobileno=resultSet.getLong("Emp_Mobile_No");
	    	String email=resultSet.getString("Emp_Emailid");
	    	int eId=resultSet.getInt("Emp_ID");
	    	System.out.println("Employee Name : "+ename);
	    	System.out.println("Employee Department Number : "+edeptno);
	    	System.out.println("Employee Salary : "+esal);
	    	System.out.println("Employee Mobile Number : "+emobileno);
	    	System.out.println("Employee Email id : "+email);
	    	System.out.println("Employee Id Number : "+eId);
	    	System.out.println("-----------------------------");
     	
	    }
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}

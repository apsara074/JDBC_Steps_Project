package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectEmployeeDetailsByUsingDeptNo {
    public static void main(String[] args) {
    	String select="select * from employee_details where Emp_Deptno=100";
       try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/m16_advance_java?user=root&password=Root@123");
		Statement st=connection.createStatement();
		ResultSet res=st.executeQuery(select);
		if(res.isBeforeFirst())
		{
		while(res.next())
		{
			System.out.println("Employee Name : "+res.getString("Emp_Name"));
			System.out.println("Employee Salary : "+res.getDouble("Emp_Salary"));
		}
	   }
		else
		{
		System.out.println("No Data Found");
		}
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
}

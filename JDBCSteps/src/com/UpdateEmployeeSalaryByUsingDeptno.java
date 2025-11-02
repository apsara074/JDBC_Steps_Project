package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateEmployeeSalaryByUsingDeptno {
	
    public static void main(String[] args) {
	String update="update m16_advance_java.employee_details set Emp_Salary=95000 where Emp_Deptno=7";
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=  DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=Root@123");
		Statement st=connection.createStatement();
		int res=st.executeUpdate(update);
		System.out.println(res);
		if(res>0)
		{
			System.out.println("Employee Salary is Updated Successfully...");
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

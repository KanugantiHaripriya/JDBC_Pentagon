package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Student {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		
		Connection con=null;
		Statement st;
		
		String query= "INSERT INTO STUDENT VALUES(2,'Yathi',0987612345,'yathi123@gmail.com','ECE','Bengaluru','yathi123',SYSDATE())";
			
		try {
			//load and register the Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Load and register the driver");
			
			//Establish the connection between java and database
			con = DriverManager.getConnection(url,user,password);
			System.out.println("Connection estabilished");
			
			//Create a platform to execute sql queries
			st = con.createStatement();
			System.out.println("Platform created");
			
			//execute sql queries
			int res=st.executeUpdate(query);//execute(): return false for dml queries and true for dql queries 
			System.out.println(res);
			
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
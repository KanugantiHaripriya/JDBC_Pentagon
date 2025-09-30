package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentUpdate {

	public static void main(String[] args) {
		
		String url= "jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		
		Connection con= null;
		Statement st =null;
		
		String query="UPDATE STUDENT SET NAME='ABHI' WHERE SID=1;";
		
		try {
			//load and register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, user, password);
			st=con.createStatement();
			int res= st.executeUpdate(query);
			
			System.out.println(res);
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

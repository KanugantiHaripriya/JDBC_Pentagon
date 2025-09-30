package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDelete {

	public static void main(String[] args) {
		
		String url= "jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		
		
		Connection con =null;
		Statement st= null;
		
		String query = "DELETE FROM STUDENT WHERE SID=2";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			st=con.createStatement();
			int res = st.executeUpdate(query);
			System.out.println(res);
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

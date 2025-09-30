package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentRetrieval {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		Connection con=null;
		Statement st=null;
		String query="SELECT * FROM STUDENT";
		ResultSet rs=null;
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			st=con.createStatement();
			rs=st.executeQuery(query);
			
			while(rs.next()){
				
				System.out.println(rs.getString("name"));
				System.out.println(rs.getInt("sid"));
			}
				
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

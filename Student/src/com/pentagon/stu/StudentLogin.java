package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner; 

public class StudentLogin {
	public static void main(String[] args) {
			
		Scanner sc = new Scanner(System.in);
			
		String url="jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		Connection con=null; 
		PreparedStatement ps=null;
		ResultSet rs=null;
			
		String query ="SELECT * FROM STUDENT WHERE EMAIL=? AND PASSWORD=?";
			
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			ps=con.prepareStatement(query);
			
			System.out.println("Enter your Email_ID: ");
			String email=sc.next();
			System.out.println("Enter your password: ");
			String pass=sc.next();
			
			
			ps.setString(1,email);
			ps.setString(2,pass);
			
			rs=ps.executeQuery();
			
			while(rs.next()) {
				int id=rs.getInt("SID");
				System.out.println("Welcome  User! ");
				System.out.println(id);
				String name=rs.getString("NAME");
				System.out.println(name);
				
			}
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
}

//syedsuhel@pentagonspace.in


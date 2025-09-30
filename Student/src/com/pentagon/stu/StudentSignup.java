package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentSignup {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		Connection con=null; 
		PreparedStatement ps=null;
		String query ="INSERT INTO STUDENT VALUES(0,?,?,?,?,?,?,SYSDATE())";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			ps=con.prepareStatement(query);
			
			System.out.println("Enter name: ");
			String name=sc.next();
			System.out.println("Enter your phone number: ");
			long ph= sc.nextLong();
			System.out.println("Enter your Email: ");
			String email=sc.next();
			System.out.println("Enter your branch: ");
			String branch = sc.next();
			System.out.println("Enter your location: ");
			String loc=sc.next();
			System.out.println("Enter your password: ");
			String pass=sc.next();
			
			ps.setString(1,name);
			ps.setLong(2, ph);
			ps.setString(3,email);
			ps.setString(4, branch);
			ps.setString(5,loc);
			ps.setString(6,pass);
			
			int res= ps.executeUpdate();
			System.out.println(res);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

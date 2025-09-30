package com.pentagon.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentDynamic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String url = "jdbc:mysql://localhost:3306/student";
		String user="root";
		String password="root";
		
		Connection con=null;
		Statement st;
		
		for(int i=1;i<=4;i++) {
			try {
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
				String query= "INSERT INTO STUDENT VALUES(0,"+name+","+ph+","+email+","+branch+","+loc+","+pass+","+"SYSDATE())";

				Class.forName("com.mysql.cj.jdbc.Driver");
				con = DriverManager.getConnection(url,user,password);
				st = con.createStatement();
				int rs=st.executeUpdate(query);
				System.out.println(rs);
			} catch (ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}			
		}		
	}
}
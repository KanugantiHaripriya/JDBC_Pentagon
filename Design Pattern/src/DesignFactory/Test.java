package DesignFactory;

import java.util.Scanner;

//Customer Utilization Logic
public class Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("macha enter the engine type");
		String type = sc.next();
		Engine e =Car.getEngine(type);
		
		if(e!=null) {
			e.start();
		}
	}
}

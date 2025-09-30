package payment;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the ride ");
		String type = sc.next();
		Ride r = UserRide.getRide(type);
		
		if(r!=null) {
			r.booking();
		}
	}

}

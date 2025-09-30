package payment;

public class UserRide {
	
	public static Ride getRide(String RideType) {
		
		if(RideType.equalsIgnoreCase("Ola")) {
			return new Ola();
		}
		else if(RideType.equalsIgnoreCase("Rapido")) {
			return new Rapido();
		}
		else if(RideType.equalsIgnoreCase("uber")) {
			return new Uber();
		}
		else {
			System.out.println("No such ride present");
			return null;
		}
	}
}

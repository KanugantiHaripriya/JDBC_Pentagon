package DesignFactory;

//Factory class or helper class
public class Car {
	public static Engine getEngine(String engineType) {
		
		if(engineType.equalsIgnoreCase("Petrol")){
			return new Petrol();
		}
		else if(engineType.equalsIgnoreCase("Diesel")){
			return new Diesel();
		}
		else if(engineType.equalsIgnoreCase("CNG")){
			return new CNG();
		}
		else {
			System.err.println("No such engine are present ");
			return null;
		}
	}
}

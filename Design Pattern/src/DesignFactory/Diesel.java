package DesignFactory;

//implementation classes
public class Diesel implements Engine{

	@Override
	public void start() {
		System.out.println("Car starts with Deisel Engine");
	}
	
}
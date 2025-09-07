class Vehicle{
	
	void displaySpeed(){
		System.out.println("Vehicle speed unknown");
	}
}

class Car extends Vehicle{
	
	@Override
	void displaySpeed(){
		System.out.println("Car speed 120 km/hr");
	}
}

class Bike extends Vehicle{
	
	@Override
	void displaySpeed(){
		System.out.println("Bike speed 80 km/h");
	}
}

public class VehicleDriver17{
	public static void main(String[] args){
		Vehicle car = new Car();
		car.displaySpeed();
		
		Vehicle bike = new Bike();
		bike.displaySpeed();
	}
}
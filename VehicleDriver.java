class Vehicle{
	String brand;
	int speed;
	
	Vehicle(String brand, int speed){
		this.brand = brand;
		this.speed = speed;
	}
	
	void displayDetails(){
		System.out.println("brand = " + brand + ", speed = " + speed);
	}
}

class Car extends Vehicle{
	String modelType;
	
	Car(String brand, int speed, String modelType){
		super(brand, speed);
		this.modelType = modelType;
	}
	
	@Override
	void displayDetails(){
		System.out.println("Car -> brand = " + brand + " " + modelType + ", speed = " + speed);
	}
}

class Bike extends Car{
	
	Bike(String brand, int speed, String modelType){
		super(brand, speed, modelType);
	}
	
	@Override
	void displayDetails(){
		System.out.println("Bike -> brand = " + brand + " " + modelType + ", speed = " + speed);
	}
}

class VehicleDriver{
	public static void main(String[] args){
		Vehicle v1 = new Car("Honda", 180, "Civic");
		v1.displayDetails();
		
		Vehicle v2 = new Bike("Yamaha", 120, "R15");
		v2.displayDetails();
	}
}
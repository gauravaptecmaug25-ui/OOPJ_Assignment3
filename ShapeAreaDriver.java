class ShapeArea{
	
	void calculateArea(int side){
		int area = side * side;
		System.out.println("Square Area = " + area);
	}
	
	void calculateArea(int length, int breadth){
		int area = length * breadth;
		System.out.println("Rectangle Area = " + area);
	}
	
	void calculateArea(double radius){
		double area = 3.14 * radius * radius;
		System.out.printf("Circle Area = %.2f",  area);
	}
}

public class ShapeAreaDriver{
	public static void main(String[] args){
		ShapeArea s1 = new ShapeArea();
		s1.calculateArea(5);
		
		ShapeArea s2 = new ShapeArea();
		s2.calculateArea(4, 6);
		
		ShapeArea s3 = new ShapeArea();
		s3.calculateArea(3.0);
	}
}

interface Shape{
	void calculateArea();
}

class Rectangle implements Shape{
	int length;
	int breadth;
	
	Rectangle(int length, int breadth){
		this.length = length;
		this.breadth = breadth;
	}
	
	@Override
	public void calculateArea(){
		int area = length*breadth;
		System.out.println("Rectangle Area = " + area);
	}
}

class Circle implements Shape{
	int radius;
	
	Circle(int radius){
		this.radius = radius;
	}
	
	@Override
	public void calculateArea(){
		double area = 3.14 * radius * radius;
		System.out.println("Circle Area = " + area);
	}
}

class Square implements Shape{
	int side;
	
	Square(int side){
		this.side = side;
	}
	
	@Override
	public void calculateArea(){
		int area = side * side;
		System.out.println("Square Area = " + area);
	}
}

public class Main{
	public static void main(String[] args){
		Circle c1 = new Circle(5);
		c1.calculateArea();
		
		Rectangle r1 = new Rectangle(10, 5);
		r1.calculateArea();
		
		Square s1 = new Square(4);
		s1.calculateArea();
	}
}
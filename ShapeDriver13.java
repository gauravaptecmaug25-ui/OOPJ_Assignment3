abstract class Shape{
	abstract void draw();
}

class Circle extends Shape{
	int radius;
	
	Circle(int radius){
		this.radius = radius;
	}
	
	@Override
	void draw(){
		System.out.println("Drawing Circle of radius " + radius);
	}
}

class Rectangle extends Shape{
	int length;
	int breadth;
	
	Rectangle(int length, int breadth){
		this.length = length;
		this.breadth = breadth;
	}
	
	@Override
	void draw(){
		System.out.println("Drawing Rectangle of length " + length + " and breadth " + breadth);
	}
}

public class ShapeDriver13{
	public static void main(String[] args){
		Shape s1 = new Circle(7);
		s1.draw();
		
		Shape s2 = new Rectangle(5, 10);
		s2.draw();
	}
}
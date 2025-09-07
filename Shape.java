abstract class Shape{
	abstract void area();
}
class Rectangle extends Shape{
	int length;
	int breadth;
	
	Rectangle(int length, int breadth){
		this.length = length;
		this.breadth = breadth;
	}
	
	@Override
	void area(){
		System.out.println("Rectangle Area = " + (length*breadth));
	}
}

class Circle extends Shape{
	int radius;
	final double pi = 3.14;
	
	Circle(int radius){
		this.radius = radius;
	}
	
	@Override
	void area(){
		System.out.println("Circle Area = " + (pi*radius*radius));
	}
}

class ShapeDriver{
	public static void main(String[] args){
		Shape rect = new Rectangle(5, 10);
		rect.area();
		
		Shape circle = new Circle(7);
		circle.area();
		
	}
}
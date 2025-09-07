abstract class Animal{
	abstract void makeSound();
}

class Dog extends Animal{
	@Override
	void makeSound(){
		System.out.println("Dog -> Bark");
	}
}

class Cat extends Animal{
	@Override
	void makeSound(){
		System.out.println("Cat -> Meow");
	}
}

public class AnimalDriver{
	public static void main(String[] args){
		Animal dog = new Dog();
		dog.makeSound();
		
		Animal cat = new Cat();
		cat.makeSound();
	}
}
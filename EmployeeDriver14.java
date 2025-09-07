abstract class Employee{
	String name;
	int salary;
	
	Employee(String name, int salary){
		this.name = name;
		this.salary = salary;
	}
	
	abstract void calculateBonus();
}

class Manager extends Employee{
	double bonus;
	
	Manager(String name, int salary){
		super(name, salary);
		this.bonus = 0.2;
	}
	
	@Override
	void calculateBonus(){
		bonus = salary * bonus;
		System.out.println(name + " Bonus = " + (int)bonus);
	}
}

class Developer extends Employee{
	double bonus;
	
	Developer(String name, int salary){
		super(name, salary);
		this.bonus = 0.1;
	}
	
	@Override
	void calculateBonus(){
		bonus = salary * bonus;
		System.out.println(name + " Bonus = " + (int)bonus);
	}
}

public class EmployeeDriver14{
	public static void main(String[] args){
		Employee e1 = new Manager("Anita", 50000);
		e1.calculateBonus();
		
		Employee e2 = new Developer("Rohit", 40000);
		e2.calculateBonus();
	}
}
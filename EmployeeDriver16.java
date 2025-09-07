class Employee{
	String name;
	int salary;
	
	Employee(String name, int salary){
		this.name = name;
		this.salary = salary;
	}
	void displaySalary(){
		System.out.println(salary);
	}
}

class Manager extends Employee{
	
	Manager(String name, int salary){
		super(name, salary);
	}
	
	@Override
	void displaySalary(){
		System.out.println(name + " Total Salary = " + salary);
	}
}

class Developer extends Employee{
	
	Developer(String name, int salary){
		super(name, salary);
	}
	
	@Override
	void displaySalary(){
		System.out.println(name + " Total Salary = " + salary);
	}
}

public class EmployeeDriver16{
	public static void main(String[] args){
		Employee e1 = new Manager("Anita", 60000);
		e1.displaySalary();
		
		Employee e2 = new Developer("Rohit", 44000);
		e2.displaySalary();
	}
}
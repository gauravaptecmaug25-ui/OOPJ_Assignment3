abstract class Employee{
	String name;
	int id;
	
	Employee(String name) {
        this.name = name;
    }
	
	abstract int calculateSalary();
}

class PermanentEmployee extends Employee implements BonusEligible{
	int basicSalary;
	int hra;
	int bonus;
	
	PermanentEmployee(String name, int basicSalary, int hra){
		super(name);
		this.basicSalary = basicSalary;
		this.hra = hra;
	}
	
	@Override
	public double calculateBonus(){
		return calculateSalary() * 0.10;
	}
	
	@Override
	public int calculateSalary(){
		return basicSalary+hra;
	}
}

class ContractEmployee extends Employee{
	int hourlyRate;
	int hoursWorked;
	
	ContractEmployee(String name, int hourlyRate, int hoursWorked){
		super(name);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}
	
	@Override
	public int calculateSalary(){
		return hourlyRate*hoursWorked;
	}
}

interface BonusEligible{
	double calculateBonus();
}

public class EmployeeDriver29{
	public static void main(String[] args){
		PermanentEmployee p1 = new PermanentEmployee("Amit", 50000, 5000);
		System.out.println(p1.name + " Salary=" + p1.calculateSalary() + ", Bonus=" + (int)p1.calculateBonus());
		
		ContractEmployee c1 = new ContractEmployee("Neha", 300, 100);
		System.out.println(c1.name + " Salary=" + c1.calculateSalary());
		
	}
}
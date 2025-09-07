class Employee{
	String name;
	double basicSalary;
	
	Employee(String name, double basicSalary){
		this.name = name;
		this.basicSalary = basicSalary;
	}
	
	void displayNetSalary(){
		System.out.println(name + "Net Salary = " + basicSalary);
	}
}

class RegularEmployee extends Employee{
	double hra;
	
	RegularEmployee(String name, double basicSalary, double hra){
		super(name, basicSalary);
		this.hra = hra;
	}
	
	@Override
	void displayNetSalary(){
		double netSalary = basicSalary + (basicSalary * hra);
		System.out.println(name + " Net Salary = " + netSalary);
	}
}

class ContractEmployee extends Employee{
	double allowance;
	
	ContractEmployee(String name, double basicSalary, double allowance){
		super(name, basicSalary);
		this.allowance = allowance;
	}
	
	@Override
	void displayNetSalary(){
		double netSalary = basicSalary + (basicSalary * allowance);
		System.out.println(name + "Net Salary = "  + netSalary);
	}
}

class EmployeeDriver{
	public static void main(String[] args){
		Employee e1 = new RegularEmployee("Rahul", 20000, 0.1);
		e1.displayNetSalary();
		
		Employee e2 = new ContractEmployee("Riya", 15000, 0.05);
		e2.displayNetSalary();
		
	}
}
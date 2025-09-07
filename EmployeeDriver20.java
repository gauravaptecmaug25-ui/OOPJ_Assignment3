class Employee{
	String name;
	int salary;
	
	Employee(String name, int salary){
		this.name = name;
		this.salary = salary;
	}
	
	void displaySalary(){
		System.out.println();
	}
}

class TeachingStaff extends Employee{
	String subject;
	
	TeachingStaff(String name, int salary, String subject){
		super(name, salary);
		this.subject = subject;
	}
	
	@Override
	void displaySalary(){}
}

class Professor extends TeachingStaff{
	String specialization;
	
	Professor(String name, String subject, String specialization, int salary){
		super(name, salary, subject);
		this.specialization = specialization;
	}
	
	@Override
	void displaySalary(){
		System.out.println(name + " -> Subject=" + subject + ", Specialization=" +  specialization + " Salary=" + salary);
	}
}

class Lecturer extends TeachingStaff{
	String department;
	
	Lecturer(String name, String subject, String department, int salary){
		super(name, salary, subject);
		this.department = department;
	}
	
	@Override
	void displaySalary(){
		System.out.println(name + " -> Subject=" + subject + ", Department=" + department + ", Salary=" + salary);
	}
}

public class EmployeeDriver20{
	public static void main(String[] args){
		TeachingStaff t1 = new Professor("Dr. Sharma", "Math", "Algebra", 80000);
		t1.displaySalary();
		
		TeachingStaff t2 = new Lecturer("Ms. Mehta", "Physics", "Science", 50000);
		t2.displaySalary();
	}
}
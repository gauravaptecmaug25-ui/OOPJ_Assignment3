class Staff{
	String name;
	int salary;
	
	Staff(String name, int salary){
		this.name = name;
		this.salary = salary;
	}
	
	void displayDetails(){
		System.out.println();
	}
}

class TeachingStaff extends Staff{
	String subject;
	
	TeachingStaff(String name, int salary, String subject){
		super(name, salary);
		this.subject = subject;
	}
	
	@Override
	void displayDetails(){
		System.out.println(name + " -> " + subject + ", " + salary);
	}
}

class NonTeachingStaff extends Staff{
	String department;
	
	NonTeachingStaff(String name, int salary, String department){
		super(name, salary);
		this.department = department;
	}
	
	@Override
	void displayDetails(){
		System.out.println(name + " -> " + department + ", " + salary);
	}
}

public class StaffDriver{
	public static void main(String[] args){
		Staff s1 = new TeachingStaff("Anita", 50000, "Math");
		s1.displayDetails();
		
		Staff s2 = new NonTeachingStaff("Ramesh", 40000, "Admin");
		s2.displayDetails();
	}
}
class Members{
	String name;
	int id;
	
	Members(String name, int id){
		this.name = name;
		this.id = id;
	}
	
	void displayInfo(){
		System.out.println();
	}
}

class Teachers extends Members{
	String subject;
	
	Teachers(String name, int id, String subject){
		super(name, id);
		this.subject = subject;
	}
	
	@Override
	void displayInfo(){
		System.out.println(name + " -> ID=" + id + ", Subject=" + subject);
	}
}

class Students extends Members{
	int grade;
	
	Students(String name, int id, int grade){
		super(name, id);
		this.grade = grade;
	}
	
	@Override
	void displayInfo(){
		System.out.println(name + " -> ID=" + id + ", Grade=" + grade);
	}
}

class Staff extends Members{
	String department;
	
	Staff(String name, int id, String department){
		super(name, id);
		this.department = department;
	}
	
	@Override
	void displayInfo(){
		System.out.println(name + " -> ID=" + id + ", Department=" + department);
	}
}

public class MembersDriver{
	public static void main(String[] args){
		Members m1 = new Teachers("Mr. Kumar", 101, "English");
		m1.displayInfo();
		
		Members m2 = new Students("Riya", 201, 10);
		m2.displayInfo();
		
		Members m3 = new Staff("Mr. Das", 301, "Maintenance");
		m3.displayInfo();
	}
}
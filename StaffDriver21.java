class Staff{
	String name;
	int staffId;
	
	Staff(String name, int staffId){
		this.name = name;
		this.staffId = staffId;
	}
	
	void displayDetails(){
		System.out.println();
	}
}

class Doctors extends Staff{
	String specialization;
	
	Doctors(String name, int staffId, String specialization){
		super(name, staffId);
		this.specialization = specialization;
	}
	
	@Override
	void displayDetails(){
		System.out.println(name + " -> Staff ID=" + staffId + ", Specialization=" + specialization);
	}
}

class Nurse extends Staff{
	String shift;
	
	Nurse(String name, int staffId, String shift){
		super(name, staffId);
		this.shift = shift;
	}
	
	@Override
	void displayDetails(){
		System.out.println(name + " -> Staff ID=" + staffId + ", Shift=" + shift);
	}
}

public class StaffDriver21{
	public static void main(String[] args){
		Staff s1 = new Doctors("Mr. Reddy", 101, "Cardiology");
		s1.displayDetails();
		
		Staff s2 = new Nurse("Nisha", 102, "Night");
		s2.displayDetails();
	}
}
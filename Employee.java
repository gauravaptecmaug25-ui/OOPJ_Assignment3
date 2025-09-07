class Employee{
	private int age;
	
	int getAge(){
		return age;
	}
	void setAge(int age){
		if(age >= 18){
			this.age = age;
		}else{
			System.out.println("Invalid Age!");
		}
	}
	
	public static void main(String[] args){
		Employee e1 = new Employee();
		e1.setAge(17);
		
		e1.getAge();
	}
}
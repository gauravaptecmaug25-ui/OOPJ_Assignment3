class Student{
	private int marks;
	
	int getMarks(){
		return marks;
	}
	void setMarks(int marks){
		if(marks >= 0 && marks <=100){
			this.marks = marks;
		}else{
			System.out.println("Invalid Marks!");
		}
	}
	
	public static void main(String[] args){
		Student s1 = new Student();
		s1.setMarks(85);
		
		System.out.print("Marks = " + s1.getMarks());
	}
	
}
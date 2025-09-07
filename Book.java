class Book{
	private int copiesAvailable;
	
	int getCopiesAvailable(){
		return copiesAvailable;
	}
	void setCopiesAvailable(int copiesAvailable){
		this.copiesAvailable = copiesAvailable;
	}
	
	int addCopies(int n){
		if(n > 0){
			copiesAvailable += n;
		}else{
			System.out.println("Invalid number to add copies!");
		}
		return copiesAvailable;
	}
	
	int removeCopies(int n){
		if(n > 0 && n <= copiesAvailable){
			copiesAvailable -= n;
		}else{
			System.out.println("Not enough copies to remove!");
		}
		return copiesAvailable;
	}
	
	public static void main(String[] args){
		Book b1 = new Book();
		b1.addCopies(3);
		
		b1.removeCopies(1);
		
		System.out.println("Copies Available = " + b1.getCopiesAvailable());
	}
} 
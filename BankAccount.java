class BankAccount{
	private double balance;
	
	double getBalance(){
		return balance;		
	}
	
	void withdraw(double amount){
		if(amount < balance){
			balance -= amount;
		}else{
			System.out.println("Insufficient Balance!");
		}
	}
	
	void deposit(double amount){
		balance += amount;
	}
	
	public static void main(String[] args){
		BankAccount c1 = new BankAccount();
		c1.deposit(5000);
		c1.withdraw(2000);
		System.out.print("Updated Balance = " + (int)c1.getBalance());
	}
	
}
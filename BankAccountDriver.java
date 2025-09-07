class BankAccount{
	static int accountNumber=100;
	{
		accountNumber++;
	}
	String accountHolder;
	int balance;
	
	BankAccount(String accountHolder, int balance){
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	
	void displayBalance(){
		System.out.println(balance);
	}
}

class SavingsAccount extends BankAccount{
	double interestRate;
	
	SavingsAccount(String accountHolder, int balance, double interestRate){
		super(accountHolder, balance);
		this.interestRate = interestRate;
	}
	
	void calculateInterest(){
		double interest = balance * interestRate;
		System.out.println(accountHolder + " -> Balance=" + balance + ", Interest=" + (int)interest);
	}
}

class CurrentAccount extends BankAccount{
	double overdraftLimit;
	
	CurrentAccount(String accountHolder, int balance, double overdraftLimit){
		super(accountHolder, balance);
		this.overdraftLimit = overdraftLimit;
	}
	
	void checkOverdraft(){
		System.out.println(accountHolder + " -> Balance=" + balance + ", Overdraft Limit=" + (int)overdraftLimit);
	}
}

public class BankAccountDriver{
	public static void main(String[] args){
		SavingsAccount acc1 = new SavingsAccount("Ramesh", 5000, 0.05);
		acc1.calculateInterest();
		
		CurrentAccount acc2 = new CurrentAccount("Anita", 2000, 1000);
		acc2.checkOverdraft();
	}
}
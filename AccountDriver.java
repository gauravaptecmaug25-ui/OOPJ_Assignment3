class Account{
	int accountNo;
	int balance;
	
	Account(int accountNo, int balance){
		this.accountNo = accountNo;
		this.balance = balance;
	}
	
	void displayAccountDetails(){
		System.out.println();
	}
}

class SavingAccount extends Account{
	int interestRate;
	
	SavingAccount(int accountNo, int balance, int interestRate){
		super(accountNo, balance);
		this.interestRate = interestRate;
	}
	
	@Override
	void displayAccountDetails(){
		System.out.println("Saving -> " + accountNo + ", Balance = " + balance + ", Interest = " + interestRate + "%");
	}
}

class CurrentAccount extends Account{
	int overdraftLimit;
	
	CurrentAccount(int accountNo, int balance, int overdraftLimit){
		super(accountNo, balance);
		this.overdraftLimit = overdraftLimit;
	}
	
	@Override
	void displayAccountDetails(){
		System.out.println("Current -> " + accountNo + ", Balance = " + balance + ", Overdraft = " + overdraftLimit);
	}
}

public class AccountDriver{
	public static void main(String[] args){
		Account acc1 = new SavingAccount(101, 5000, 5);
		acc1.displayAccountDetails();
		
		Account acc2 = new CurrentAccount(102, 10000, 2000);
		acc2.displayAccountDetails();
	}
}
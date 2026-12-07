package procedural;

import ooppack.BankAccount;

public class BankOperations {
	
		public static BankAccount createAccount(String name, double initialDeposit) {
		return new BankAccount(name, initialDeposit);
		}

		public static void displayAccountDetails(BankAccount account) 
		{
		System.out.println("Account Owner's name : " + account.getAccountOwnerName());
		System.out.println("Current Balance: $" + account.getBalance());
		}

		public static void depositMoney(BankAccount account, double amount) 
		{
		account.deposit(amount);
		 System.out.println("Deposited $" + amount + ". New Balance: $" + account.getBalance());
		 }

		 public static void withdrawMoney(BankAccount account, double amount) {
		account.withdraw(amount);
		System.out.println("Withdrew $" + amount + ". New Balance: $" + account.getBalance());
		 }
		public static BankAccount findAccountByName(BankAccount[] accounts, String accountOwner)  //linear search
		 {
		for (int i = 0; i < accounts.length; i++) {
		BankAccount account = accounts[i];
		if (account != null && account.getAccountOwnerName().equals(accountOwner)) {
		return account;
		 }
			    }
			    return null; 
			

}
	}

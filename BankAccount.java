package ooppack;

public class BankAccount {
     private String accountOwner;
     private  double balance;

 public BankAccount(String accountOwner, double initialDeposit) //constructor
 {
this.accountOwner = accountOwner;
this.balance = initialDeposit; 
 }
 
 public String getAccountOwnerName() { //return type  no parameters "getter"
     return accountOwner;
 }
 public double  getBalance()  // return type  no parameters  "getter"
 {
     return balance;
 }
 public void deposit(double amount) //returns nothing with parameters 
 {
	 balance+=amount;      //add to the balance 
 }

public boolean withdraw(double amount) {  //returns with parameters
if (amount <= balance) {
balance -= amount;  //return true if amount you want to withdraw < balance
return true; 
} 
else 
{
return false;
}
}
public static void welcome() {    //no parameters no return type
    System.out.println("Welcome to Masa's Bank!");
}

 public void deposit() {   //overload  
     deposit(); 
 }


 public void withdraw() {  //overload
     withdraw(); 
}
}


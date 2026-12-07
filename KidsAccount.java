package ooppack;

public class KidsAccount extends BankAccount {
    public KidsAccount() {
        super("Kid", 10.0); 
    }

    public KidsAccount(String accountOwner, double initialDeposit) {
        super(accountOwner, initialDeposit);
    }
    
    public static void main(String[] args) {
        KidsAccount kidAccount = new KidsAccount(); 
        System.out.println("Kid's Account Owner: " + kidAccount.getAccountOwnerName());
        System.out.println("Kid's Balance: $" + kidAccount.getBalance());
    }
    public String getAccountOwnerName() {
        return "Kid's Account";
}
}

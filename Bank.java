class Bank {

    private String accountHolder;
    private double balance;


    protected int accountNumber;

    String branchName = "Coimbatore";

    
    public String bankName = "Indian Bank";

    Bank(String name, int number, double amount) {
        accountHolder = name;
        accountNumber = number;
        balance = amount;
    }


    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    
    public void setAccountHolder(String name) {
        accountHolder = name;
    }

    public void setBalance(double amount) {
        balance = amount;
    }

    
    public void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Branch: " + branchName);
    }


    public static void main(String[] args) {

        Bank b = new Bank("Dinesh", 12345, 5000);
        System.out.println("BANKING MANAGEMENT");

        
        b.display();

        
        b.setBalance(10000);
        b.setAccountHolder("Kumar");

        System.out.println("\nAfter Updating Details:");

    
        System.out.println("Account Holder: " +b.getAccountHolder());

        System.out.println("Updated Balance: " +b.getBalance());
    }

}
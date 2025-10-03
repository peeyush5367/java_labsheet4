class Account {
    private double balance;

    public void deposit(double amount) { if (amount > 0) balance += amount; }
    public void withdraw(double amount) { if (amount > 0 && amount <= balance) balance -= amount; }
    public double getBalance() { return balance; }
}

class SavingsAccount extends Account {
    private double interestRate;
    public SavingsAccount(double rate) { this.interestRate = rate; }
    public void addInterest() { deposit(getBalance() * interestRate / 100); }
}

public class SavingsAccountDemo {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(5);
        sa.deposit(1000);
        sa.addInterest();
        System.out.println("Balance with interest: " + sa.getBalance());
    }
}

public class BankAccount {

    private String owner;
    private double balance;

    public BankAccount(String owner) {
        this.owner = owner;
        this.balance = 0;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if(amount <= balance)
        {
            balance -= amount;
        }
        else
        {
            System.out.println("Insufficient funds.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public boolean isLowBalance(double threshold) {
    return balance < threshold;
    }

    public String getOwner() {
        return owner;
    }

    public void applyInterest(double rate) {
balance += balance * rate;
}
}

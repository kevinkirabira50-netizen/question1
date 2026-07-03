public interface Statement {
    String generateStatement();
}

abstract class qn1 implements Statement {
    protected String accountNumber;
    protected double balance;

    public qn1(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public abstract void withdraw(double amount);
    public abstract void addInterest();

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String generateStatement() {
        return "Account Number: " + accountNumber + " | Current Balance: $" + balance;
    }
}

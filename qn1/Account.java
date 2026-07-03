/**
 * Account
 */
public class Account {

    private double balance;
    private static final double INTEREST_RATE = 0.01;

    public Account() {
        this(0.0);
    }

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public void addInterest() {
        balance += balance * INTEREST_RATE;
    }

    public double getBalance() {
        return balance;
    }

}

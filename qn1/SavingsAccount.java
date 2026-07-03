public class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNumber, double balance, double rate) {
        super();
        this.rate = rate;
    }

    public void withdraw(double amount) {
        if (rate - amount >= 0) {
            rate -= amount;
        } else {
            System.out.println("Withdrawal refused. Insufficient funds or requested amount exceeds balance.");
        }
    }

    @Override
    public void addInterest() {
        rate += rate * (rate / 100);
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super();
        this.overdraftLimit = overdraftLimit;
    }

    public void withdraw(double amount) {
        if (overdraftLimit - amount >= -overdraftLimit) {
        } else {
            System.out.println("Withdrawal refused. Exceeds overdraft limit.");
        }
    }

    public void addInterest() {
        // Current accounts usually do not accrue standard interest
    }
}

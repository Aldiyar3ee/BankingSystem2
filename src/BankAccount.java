// PARENT class. SavingsAccount and CheckingAccount inherit from it.
public class BankAccount {
    private final String accountNumber;   // final: never changes after creation
    private double balance;               // invariant: balance is never negative

    public BankAccount(String accountNumber, double startBalance) {
        this.accountNumber = accountNumber;
        if (startBalance > 0) {
            this.balance = startBalance;
        }
    }

    // getters only: no setBalance(), money changes only through deposit/withdraw
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit must be positive.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        System.out.println("Withdrawal of " + amount + " from " + accountNumber + " refused.");
        return false;
    }

    // POLYMORPHISM: each child class gives its own version of these two methods
    public String getType() { return "Basic"; }

    public void monthlyUpdate() {
        // a basic account has no interest and no fee
    }

    @Override
    public String toString() {
        return getType() + " account " + accountNumber + ", balance = " + balance;
    }

    // Two accounts are EQUAL if they have the same account number
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                       // same object
        if (!(o instanceof BankAccount)) return false;    // not an account at all
        BankAccount other = (BankAccount) o;
        return accountNumber.equals(other.accountNumber);
    }

    // equal objects must have the same hashCode, so it uses the same field as equals
    @Override
    public int hashCode() {
        return accountNumber.hashCode();
    }
}

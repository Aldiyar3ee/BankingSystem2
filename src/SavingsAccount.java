// INHERITANCE: a SavingsAccount IS A BankAccount, plus an interest rate
public class SavingsAccount extends BankAccount {
    private double interestRate;   // percent per month

    public SavingsAccount(String accountNumber, double startBalance, double interestRate) {
        super(accountNumber, startBalance);    // the parent constructor sets number and balance
        setInterestRate(interestRate);
    }

    public double getInterestRate() { return interestRate; }

    public void setInterestRate(double interestRate) {
        if (interestRate >= 0 && interestRate <= 10) {
            this.interestRate = interestRate;
        } else {
            System.out.println("Interest rate must be between 0 and 10.");
        }
    }

    @Override
    public String getType() { return "Savings"; }

    // savings accounts EARN interest every month
    @Override
    public void monthlyUpdate() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
    }

    @Override
    public String toString() {
        return super.toString() + ", interest = " + interestRate + "%";
    }
}

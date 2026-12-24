// INHERITANCE: a CheckingAccount IS A BankAccount, plus a monthly fee
public class CheckingAccount extends BankAccount {
    private double monthlyFee;

    public CheckingAccount(String accountNumber, double startBalance, double monthlyFee) {
        super(accountNumber, startBalance);
        setMonthlyFee(monthlyFee);
    }

    public double getMonthlyFee() { return monthlyFee; }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee >= 0) {
            this.monthlyFee = monthlyFee;
        } else {
            System.out.println("Fee cannot be negative.");
        }
    }

    @Override
    public String getType() { return "Checking"; }

    // checking accounts PAY a fee every month
    @Override
    public void monthlyUpdate() {
        withdraw(monthlyFee);
    }

    @Override
    public String toString() {
        return super.toString() + ", fee = " + monthlyFee;
    }
}

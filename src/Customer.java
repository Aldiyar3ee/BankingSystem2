import java.util.ArrayList;

public class Customer {
    private final int id;
    private String name;
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    // contains() uses our equals(), so the same account number can't be added twice
    public void addAccount(BankAccount account) {
        if (accounts.contains(account)) {
            System.out.println("Account " + account.getAccountNumber() + " already exists.");
        } else {
            accounts.add(account);
        }
    }

    // return a COPY, so nobody outside can change the real list
    public ArrayList<BankAccount> getAccounts() {
        return new ArrayList<>(accounts);
    }

    public double getTotalBalance() {
        double total = 0;
        for (BankAccount a : accounts) {
            total += a.getBalance();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Customer #" + id + " " + name + ", accounts = " + accounts.size()
                + ", total = " + getTotalBalance();
    }

    // Two customers are EQUAL if they have the same id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer other = (Customer) o;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}

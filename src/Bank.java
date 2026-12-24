import java.util.ArrayList;

// The Bank is the DATA POOL: it stores all customers and
// offers searching, filtering and sorting over their accounts
public class Bank {
    private final String name;
    private ArrayList<Customer> customers = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void addCustomer(Customer c) {
        if (customers.contains(c)) {
            System.out.println("Customer #" + c.getId() + " already exists.");
        } else {
            customers.add(c);
        }
    }

    // collects every account of every customer into one list
    public ArrayList<BankAccount> getAllAccounts() {
        ArrayList<BankAccount> all = new ArrayList<>();
        for (Customer c : customers) {
            all.addAll(c.getAccounts());
        }
        return all;
    }

    // ---------- SEARCHING ----------
    public BankAccount findAccount(String accountNumber) {
        for (BankAccount a : getAllAccounts()) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        return null;   // not found
    }

    public Customer findCustomerByName(String name) {
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    // ---------- FILTERING ----------
    public ArrayList<BankAccount> filterByMinBalance(double min) {
        ArrayList<BankAccount> result = new ArrayList<>();
        for (BankAccount a : getAllAccounts()) {
            if (a.getBalance() >= min) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<BankAccount> filterByType(String type) {
        ArrayList<BankAccount> result = new ArrayList<>();
        for (BankAccount a : getAllAccounts()) {
            if (a.getType().equals(type)) {
                result.add(a);
            }
        }
        return result;
    }

    // ---------- SORTING (bubble sort, richest account first) ----------
    public ArrayList<BankAccount> sortByBalance() {
        ArrayList<BankAccount> list = getAllAccounts();
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - 1 - i; j++) {
                if (list.get(j).getBalance() < list.get(j + 1).getBalance()) {
                    BankAccount temp = list.get(j);          // swap the two
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
        return list;
    }

    // POLYMORPHISM in action: the same call does different things
    public void runMonthlyUpdate() {
        for (BankAccount a : getAllAccounts()) {
            a.monthlyUpdate();
        }
    }

    public void printAll() {
        System.out.println(name);
        for (Customer c : customers) {
            System.out.println(c);
            for (BankAccount a : c.getAccounts()) {
                System.out.println("   " + a);
            }
        }
    }
}

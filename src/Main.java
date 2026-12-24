import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Create the data pool
        Bank bank = new Bank("Steppe Bank");

        Customer alice = new Customer(1, "Alice");
        Customer bob = new Customer(2, "Bob");
        Customer dana = new Customer(3, "Dana");

        alice.addAccount(new SavingsAccount("KZ001", 5000, 2));
        alice.addAccount(new CheckingAccount("KZ002", 1200, 300));
        bob.addAccount(new CheckingAccount("KZ003", 800, 300));
        bob.addAccount(new SavingsAccount("KZ004", 15000, 1.5));
        dana.addAccount(new SavingsAccount("KZ005", 300, 3));

        bank.addCustomer(alice);
        bank.addCustomer(bob);
        bank.addCustomer(dana);

        System.out.println("=== All data ===");
        bank.printAll();

        // 2. Searching
        System.out.println("\n=== Searching ===");
        System.out.println("Find KZ003: " + bank.findAccount("KZ003"));
        System.out.println("Find KZ999: " + bank.findAccount("KZ999"));
        System.out.println("Find customer 'bob': " + bank.findCustomerByName("bob"));

        // 3. Filtering
        System.out.println("\n=== Filtering ===");
        System.out.println("Accounts with at least 1000:");
        printList(bank.filterByMinBalance(1000));
        System.out.println("Only savings accounts:");
        printList(bank.filterByType("Savings"));

        // 4. Sorting
        System.out.println("\n=== Sorted by balance (high to low) ===");
        printList(bank.sortByBalance());

        // 5. Polymorphism: one method call, different behaviour
        System.out.println("\n=== After one month (interest added, fees taken) ===");
        bank.runMonthlyUpdate();
        printList(bank.getAllAccounts());

        // 6. equals() and hashCode()
        System.out.println("\n=== equals() and hashCode() ===");
        BankAccount x = new BankAccount("KZ777", 100);
        BankAccount y = new BankAccount("KZ777", 500);
        System.out.println("x == y:      " + (x == y));       // different objects
        System.out.println("x.equals(y): " + x.equals(y));    // same account number
        System.out.println("same hashCode: " + (x.hashCode() == y.hashCode()));

        System.out.println("Trying to add KZ001 to Alice again:");
        alice.addAccount(new SavingsAccount("KZ001", 99, 1));

        Customer aliceCopy = new Customer(1, "Alice Smith");
        System.out.println("alice.equals(aliceCopy): " + alice.equals(aliceCopy));
    }

    private static void printList(ArrayList<BankAccount> list) {
        for (BankAccount a : list) {
            System.out.println("   " + a);
        }
    }
}

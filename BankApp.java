import java.util.List;

public class BankApp {
    public static void main(String[] args) {
    
        BankAccount alice = new BankAccount("12345", "Alice", 1000.0, 500.0);
        BankAccount bob = new BankAccount("67890", "Bob", 500.0, 200.0);
        System.out.println("Initial Balances:");
        System.out.println(alice.getHolderName() + ": " + alice.getBalance());
        System.out.println(bob.getHolderName() + ": " + bob.getBalance());
        System.out.println();

       
        alice.deposit(300);
        bob.deposit(400);

        alice.withdraw(200);
        bob.withdraw(100);

    
        alice.transfer(bob, 400);

    
        alice.applyInterest(5); 
        bob.applyInterest(10);  

        System.out.println("Final Balances:");
        System.out.println(alice.getHolderName() + ": " + alice.getBalance());
        System.out.println(bob.getHolderName() + ": " + bob.getBalance());
        System.out.println();
        System.out.println("Alice Transactions:");
        printTransactions(alice.getTransactions());
        System.out.println("Bob Transactions:");
        printTransactions(bob.getTransactions());
    }

    private static void printTransactions(List<String> transactions) {
        for (String t : transactions) {
            System.out.println(t);
        }
        System.out.println();
    }
}


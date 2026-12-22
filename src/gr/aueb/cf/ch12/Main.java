package gr.aueb.cf.ch12;

public class Main {

    public static void main(String[] args) {
        Account account = new Account(1L, "GR12345", "Anna", "lambrou", "012345678", 1000.0);

        try {
            account.deposit(500.0);
            System.out.println("Deposit successful. New balance: " + account.getBalance());

            account.withdraw(200.0, "0123456789");
            System.out.println("Withdrawal successful. New balance: " + account.getBalance());
        } catch (Exception e) {

            // I/O
            System.out.println("Operation failed: " + e.getMessage());
        }
    }
}

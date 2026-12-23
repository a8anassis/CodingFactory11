package gr.aueb.cf.ch14.bankapp;

public class Main {

    public static void main(String[] args) {
        Account account = new Account(1, "GR123456789", "Anna", "Papadopoulou", "123456789", 1000.0);

        try {
            account.deposit(500.0);
            System.out.println("Deposit successful. New balance: " + account.getBalance());

            account.withdraw(200.0, "123456789");
            System.out.println("Withdrawal successful. New balance: " + account.getBalance());

            // Attempt to withdraw with an invalid tax number
            account.withdraw(100.0, "987654321");
        } catch (NegativeAmountException e) {
            System.out.println("The amount must be positive. ");
        } catch (TaxNumberNotValidException e) {
            System.out.println("The tax number is not valid. ");
        } catch (InsufficientBalanceException e) {
            System.out.println("Insufficient balance. ");
        }
    }
}

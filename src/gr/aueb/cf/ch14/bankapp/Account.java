package gr.aueb.cf.ch14.bankapp;

public class Account {
    private long id;
    private String iban;
    private String firstname;
    private String lastname;
    private String taxNumber;
    private double balance;

    public Account() {

    }

    public Account(long id, String iban, String firstname, String lastname,
                   String taxNumber, double balance) {
        this.id = id;
        this.iban = iban;
        this.firstname = firstname;
        this.lastname = lastname;
        this.taxNumber = taxNumber;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getTaxNumber() {
        return taxNumber;
    }

    public void setTaxNumber(String taxNumber) {
        this.taxNumber = taxNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Public API - Contract

    /**
     * Deposits a positive amount to the account balance.
     * If the amount is negative, an exception is thrown.
     *
     * @param amount        the amount to deposit.
     * @throws NegativeAmountException    if the amount is negative.
     */
    public void deposit(double amount) throws NegativeAmountException {
        try {
            if (amount <= 0) {
                throw new NegativeAmountException("The amount must be positive.");
            }
            balance += amount;
            // audit trail: who, when, what, balance
        } catch (NegativeAmountException e) {
            System.err.printf("Negative amount=%f is not allowed. %s", amount, e.getMessage());
            throw e;
        }
    }

    /**
     * Withdraws a positive amount from the account balance if the tax number matches.
     * If the amount is negative, the tax number does not match, or there are insufficient funds, an exception is thrown.
     *
     * @param amount        the amount to withdraw.
     * @param taxNumber     the tax number for verification.
     * @throws NegativeAmountException    if the amount is negative.
     * @throws TaxNumberNotValidException if the tax number does not match.
     * @throws InsufficientBalanceException if there are insufficient balance.
     */
    public void withdraw(double amount, String taxNumber)
            throws NegativeAmountException, TaxNumberNotValidException, InsufficientBalanceException {
        try {
            if (amount <= 0) {
                throw new NegativeAmountException("The amount must be positive.");
            }
            if (!isTaxNumberValid(taxNumber)) {
                throw new TaxNumberNotValidException("Tax number mismatch.");
            }
            if (balance < amount) {
                throw new InsufficientBalanceException("Insufficient balance.");
            }
            balance -= amount;
            // audit trail: who, when, what, balance
        } catch (NegativeAmountException | TaxNumberNotValidException | InsufficientBalanceException e) {
            System.err.printf("Withdrawal of amount=%f failed. %s\n", amount, e.getMessage());
            throw e;
        }
    }

    /**
     * Returns the current account balance.
     *
     * @return the current account balance.
     */
    public double getAccountBalance() {
        return balance;
    }

    private boolean isTaxNumberValid(String taxNumber) {
//        return this.taxNumber.equals(taxNumber);        // not null-safe
//        return Objects.equals(this.taxNumber, taxNumber);   // null-safe
        return this.taxNumber != null && this.taxNumber.equals(taxNumber);   // null-safe
    }
}

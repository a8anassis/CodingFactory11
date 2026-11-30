package gr.aueb.cf.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Η {@link BankApp} είναι παρέχει μία μόνο υπηρεσία,
 * την υπηρεσία κατάθεσης.
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("Εισάγετε το ποσό κατάθεσης:");
            amount = sc.nextDouble();

            deposit(amount);

            System.out.println("Η κατάθεση ολοκληρώθηκε. Το νέο υπόλοιπο είναι: " + balance);
        } catch (Exception e) {
            System.out.println("Η κατάθεση απέτυχε.");
        }
    }

    /**
     * Καταθέτει ένα ποσό στο υπόλοιπο του λογαριασμού.
     *
     * @param amount        Το ποσό που θα κατατεθεί. Πρέπει να είναι θετικός αριθμός.
     * @throws Exception    Αν το ποσό είναι αρνητικό, δημιουργείται μία εξαίρεση.
     */
    public static void deposit(double amount) throws Exception {            // checked exceptions
        try {
            if (amount < 0) throw new Exception("Tο ποσό κατάθεσης δεν μπορεί να είναι αρνητικό."); // custom exception
            balance += amount;     // balance = balance + amount
        } catch (Exception e) {
            System.err.println("Σφάλμα: " + e.getMessage());    // logging -κονσόλα με red
            throw e;                                            // rethrow
        }
    }
}

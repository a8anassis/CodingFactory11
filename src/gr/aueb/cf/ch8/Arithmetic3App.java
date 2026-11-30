package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Exception handling με state checking.
 * Το πρόγραμμα ζητάει από τον χρήστη να εισάγει δύο ακεραίους και στη συνέχεια
 * εκτελεί τη διαίρεση του πρώτου με το δεύτερο. Κάνουμε state checking για
 * να αποφύγουμε το ArithmeticException.
 */
public class Arithmetic3App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισάγετε δύο ακεραίους:");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        if (num2 == 0) {
            System.out.println("Σφάλμα: Δεν μπορεί να γίνει διαίρεση με το μηδέν.");
        } else {
            result = num1 / num2;
            System.out.println("Το αποτέλεσμα είναι: " + result);
        }
    }
}

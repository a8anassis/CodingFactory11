package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το πρόγραμμα ζητάει από τον χρήστη να εισάγει δύο ακεραίους και στη συνέχεια
 * εκτελεί τη διαίρεση του πρώτου με το δεύτερο. Αν ο δεύτερος ακέραιος είναι μηδέν,
 * τότε αποτυγχάνει η διαίρεση και δημιουργείται ένα {@link ArithmeticException}
 * χωρίς να το χειριστούμε.
 */
public class Arithmetic1App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισάγετε δύο ακεραίους:");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        result = num1 / num2;       // αν ο num2 είναι 0, τότε δημιουργείται ένα ArithmeticException

        System.out.println("Το αποτέλεσμα είναι: " + result);
    }
}

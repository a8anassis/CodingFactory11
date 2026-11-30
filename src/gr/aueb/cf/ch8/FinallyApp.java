package gr.aueb.cf.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Finally block.
 * Το finally block εκτελείται πάντα, ανεξάρτητα από το αν δημιουργήθηκε
 * ή όχι μια εξαίρεση. Χρησιμοποιείται για να καθαρίσει πόρους,
 * όπως το κλείσιμο αρχείων.
 */
public class FinallyApp {

    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
        int num = 0;

        // try-with-resources
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Εισάγετε έναν ακέραιο αριθμό:");
            num = sc.nextInt();
            System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
        } catch (InputMismatchException e) {
            System.out.println("Σφάλμα: Η είσοδος δεν είναι έγκυρος ακέραιος αριθμός" + e.getMessage());
        }


//        try {
//            System.out.println("Εισάγετε έναν ακέραιο αριθμό:");
//            num = sc.nextInt();
//            System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
//        } catch (InputMismatchException e) {
//            System.out.println("Σφάλμα: Η είσοδος δεν είναι έγκυρος ακέραιος αριθμός.");
//        } finally {
//            try {
//                if (sc != null) {
//                    sc.close();
//                    System.out.println("Ο Scanner έχει κλείσει.");
//                }
//            } catch (Exception e) {
//                System.out.println("Σφάλμα κατά το κλείσιμο του Scanner: " + e.getMessage());
//            }
//        }
    }
}

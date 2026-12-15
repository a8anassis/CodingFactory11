package gr.aueb.cf.review;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Διαβάζει από τον χρήστη ένα αρχείο που περιέχει ακεραίους από 1 έως 49 και
 * δημιουργεί όλες τις εξάδες αριθμών για το παιχνίδι του ΛΟΤΤΟ.
 * Κάθε εξάδα περάνει υπό τον έλεγχο μιας δειρά από φίλτρα που ελέγχουν
 * αν η εξάδα συμμορφώνεται με κάποιους κανόνες που έχουν τεθεί από τον χρήστη.
 *
 * Όπως, να μην περιέχει 3 ή περισσότερους ζυγούς αριθμούς,
 * ή 3 ή περισσότερους μονούς αριθμούς,
 * ή να μην περιέχει 3 ή περισσότερους συνεχόμενους αριθμούς,
 * ή 3 ή περισσότερους ίδιους λήγοντες
 * ή να μην περιέχει 3 ή περισσότερους αριθμούς στην ίδια δεκάδα.
 */
public class LottoApp {

    public static void main(String[] args) {
        final int LOTTO_SIZE = 6;
        final int MAX_NUMBER = 49;
        int[] inputNumbers = new int[MAX_NUMBER];
        int pivot = 0;
        int[] result = new int[LOTTO_SIZE];
        int num = 0;
        int window;

        try (Scanner sc = new Scanner(new File("C:/tmp/lotto-in.txt"));
            PrintStream ps = new PrintStream(new File("C:/tmp/lotto-out.txt"))) {

            while ((num = sc.nextInt()) != -1 && (pivot <= MAX_NUMBER - 1)) {
                inputNumbers[pivot++] = num;
            }

            int[] numbers = Arrays.copyOfRange(inputNumbers, 0, pivot);
            Arrays.sort(numbers);

            window = pivot - LOTTO_SIZE;
            for (int i = 0; i <= window; i++) {
                for (int j = i + 1; j <= window + 1; j++) {
                    for (int k = j + 1; k <= window + 2; k++) {
                        for (int l = k + 1; l <= window + 3; l++) {
                            for (int m = l + 1; m <= window + 4; m++) {
                                for (int n = m + 1; n <= window + 5; n++) {
                                    result[0] = numbers[i];
                                    result[1] = numbers[j];
                                    result[2] = numbers[k];
                                    result[3] = numbers[l];
                                    result[4] = numbers[m];
                                    result[5] = numbers[n];

                                   // filters
                                    if (!isEvenCounter(result, 3)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                        System.out.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    /**
     * Returns true if the number of evens is greater than or equal to a threshold limit.
     *
     * @param arr        the input array.
     * @param threshold  the upper limit of the constraint.
     * @return           true, if the number of evens is greater than or equal to a threshold limit, false otherwise.
     */
    public static boolean isEvenCounter(int[] arr, int threshold) {
        int evenCounter = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                evenCounter++;
            }
        }

        return evenCounter >= threshold;
    }

    /**
     * Returns true if the number of odds is greater than or
     * equal to a threshold limit.
     *
     * @param arr
     *          the input array.
     * @param threshold
     *          the upper limit of the constraint.
     * @return
     *          true, if the number of odds is greater
     *          than or equal to a threshold limit, false
     *          otherwise.
     */
    public static boolean isOddCountGE(int[] arr, int threshold) {
        int oddsCount = 0;

        for (int num : arr) {
            if (num % 2 != 0) oddsCount++;
        }

        return oddsCount >= threshold;
    }

    /**
     * Returns true if threshold or more numbers are in the
     * same decade.
     *
     * @param arr
     *      the input array.
     * @param threshold
     *      the threshold.
     * @return
     *      true, if GE (Greater or Equal) to threshold numbers
     *      are in the same decade.
     */
    public static boolean isSameDecade(int[] arr, int threshold) {
        int[] decades = new int[5];

        for (int num : arr) {
            decades[num / 10]++;
        }

        for (int count : decades) {
            if (count >= threshold) return true;
        }

        return false;
    }

    /**
     * Returns true if at least three numbers are consecutive.
     *
     * @param arr
     *      the input array.
     * @return
     *      true, if at least three numbers are consecutive.
     */
    public static boolean isConsecutive(int[] arr) {
        for (int i = 0; i <= 3; i++) {
            if (arr[i] == arr[i + 1] - 1 && arr[i] == arr[i + 2] - 2) {
                return  true;
            }
        }

        return false;
    }

    /**
     * Returns true if threshold or more numbers have the same last digit.
     *
     * @param arr
     *      the input array.
     * @param threshold
     *      the threshold.
     * @return
     *      true, if GE (Greater or Equal) to threshold numbers
     *      have the same last digit.
     */
    public static boolean isSameLastDigit(int[] arr, int threshold) {
        int[] lastDigits = new int[10];

        for (int num : arr) {
            lastDigits[num % 10]++;
        }

        for (int count : lastDigits) {
            if (count >= threshold) return true;
        }

        return false;
    }
}

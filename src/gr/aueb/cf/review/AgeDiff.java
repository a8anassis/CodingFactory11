package gr.aueb.cf.review;

/**
 * Έστω ένας πίνακας ακεραίων που περιέχει ηλικίες ατόμων σε έτη.
 * Και έστω age είναι η ηλικία ενός ατόμου.
 *
 * Γράψτε μία μέθοδο που επιστρέφει την ηλικιακή διαφορά του ατόμου από
 * τη μέγιστη ηλικία του πίνακα.
 */
public class AgeDiff {

    public static void main(String[] args) {
        int[] ages = {25, 30, 45, 60, 75};
        int age = 40;

        int ageDiff = getAgeDiff(ages, age);

        System.out.printf("Η ηλικιακή διαφορά του ατόμου από τη μέγιστη " +
                "ηλικία του πίνακα είναι: %d\n", ageDiff);
    }


    /**
     * Yπολογίζει την ηλικιακή διαφορά ενός ατόμου από τη μέγιστη ηλικία του πίνακα.
     *
     * @param ages  Ο πίνακας με τις ηλικίες.
     * @param age   Η ηλικία του ατόμου.
     * @return      Η ηλικιακή διαφορά του ατόμου από τη μέγιστη ηλικία του πίνακα.
     */
    public static int getAgeDiff(int[] ages, int age) {
        if (ages == null || ages.length == 0) return 0;

        int maxAge = ages[0];
        for (int a : ages) {
            if (a > maxAge) {
                maxAge = a;
            }
        }

        return maxAge - age;
    }
}

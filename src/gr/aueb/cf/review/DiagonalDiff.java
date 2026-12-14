package gr.aueb.cf.review;

/**
 * Υπολογίζει την απόλυτη (abs) διαφορά μεταξύ του αθροίσματος των στοιχείων της κύριας διαγωνίου
 * και του αθροίσματος των στοιχείων της δευτερεύουσας διαγωνίου ενός τετραγωνικού πίνακα.
 */
public class DiagonalDiff {

    public static void main(String[] args) {
        int[][] matrix  = {
                {1, 14, 15},
                {2, 1, 8},
                {3, 3, 1}
        };

        int diff = getDiagonalDiff(matrix);

        System.out.printf("The absolute difference is: %d", diff);
    }

    /**
     * Υπολογίζει την απόλυτη διαφορά μεταξύ του αθροίσματος των στοιχείων της κύριας διαγωνίου
     * και του αθροίσματος των στοιχείων της δευτερεύουσας διαγωνίου ενός τετραγωνικού πίνακα.
     *
     * @param matrix ο τετραγωνικός πίνακας.
     * @return η απόλυτη διαφορά.
     */
    public static int getDiagonalDiff(int[][] matrix) {
        int diagonalA = 0;
        int diagonalB = 0;
        int diff = 0;

        for (int i = 0; i < matrix.length; i++) {
            diagonalA += matrix[i][i];
            diagonalB += matrix[i][matrix.length - 1 - i];
        }

        return Math.abs(diagonalA - diagonalB);
    }
}

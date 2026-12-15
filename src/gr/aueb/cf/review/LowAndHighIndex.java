package gr.aueb.cf.review;

/**
 * Έστω ένας ταξινομημένος πίνακας ακεραίων [1, 2, 4, 4, 4, 6, 7, 8, 8, 8, 12, 12]
 * Να επιστρέφει το low & high index για ένα key που δίνεται ως όρισμα.
 * Αν το key είναι το 8, τότε πρέπει να επιστρέψει [7, 9] ή user-friendly [8, 10].
 */
public class LowAndHighIndex {

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 4, 4, 6, 7, 8, 8, 8, 12, 12};
        int key = 8;

        int[] lowAndHighIndex = getLowAndHighIndex(arr, key);

        System.out.printf("Low index: %d, High index: %d\n", (lowAndHighIndex[0] + 1),
                (lowAndHighIndex[1] + 1));
    }

    public static int[] getLowAndHighIndex(int[] arr, int key) {
        int low = -1;
        int high = -1;
        int pivot = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                low = i;
                break;          // early exit
            }
        }

        high = low;
        pivot = low + 1;

        while (pivot < arr.length && arr[pivot] == key) {
            high++;
            pivot++;
        }

        return new int[] {low, high};
    }
}

package gr.aueb.cf.review;

public class ShallowAndDeepCopy {

    public static void main(String[] args) {

    }

    /**
     * Deep copy of an array of primitive types.
     *
     * @param arr the source array.
     * @return the destination array.
     */
    public static int[] deepCopy(int[] arr) {
        int[] destinationArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }


    /**
     * Shallow copy of an array of Strings, but it is safe
     * because Strings are immutable objects.
     *
     * @param arr the source array.
     * @return the destination array.
     */
    public static String[] shallowCopy(String[] arr) {
        String[] destinationArr = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }

    /**
     * Shallow copy of a two-dimensional array of ints.
     *
     * @param arr the source array.
     * @return the destination array.
     */
    public static int[][] shallowCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][]; // jagged array

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }

    /**
     * Deep copy of a two-dimensional array of ints.
     * @param arr the source array.
     * @return the destination array.
     */
    public static  int[][] deepCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = new int[arr[i].length];

            for (int j = 0; j < arr[i].length; j++) {
                destinationArr[i][j] = arr[i][j];
            }
        }

        return destinationArr;
    }
}

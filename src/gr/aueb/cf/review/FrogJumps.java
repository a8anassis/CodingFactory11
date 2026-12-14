package gr.aueb.cf.review;

/**
 * Ο frog ξεκινάει από ένα σημείο χ και θέλει να φτάσει σε ένα σημείο y.
 * Ο frog μπορεί να πηδήξει jump μήκος jmp.
 */
public class FrogJumps {

    public static void main(String[] args) {

    }


    /**
     * Υπολογίζει τον ελάχιστο αριθμό jumps που χρειάζεται ο frog για να φτάσει από το start στο end.
     * Η πολυπλοκότητα χρόνου της μεθόδου είναι O(n) γιατί χρησιμοποιεί βρόχο (while).
     *
     * @param start Η θέση εκκίνησης του frog.
     * @param end   Η θέση που θέλει να φτάσει ο frog.
     * @param jump  Το μήκος του jump που μπορεί να κάνει ο frog.
     * @return      Ο ελάχιστος αριθμός jumps που χρειάζεται ο frog για να φτάσει από το start στο end.
     */
    public static int getFrogJumpsLinear(int start, int end, int jump) {
        int jumps = 0;
        while (start < end) {
            start += jump;
            jumps++;
        }
        return jumps;
    }

    /**
     * Υπολογίζει τον ελάχιστο αριθμό jumps που χρειάζεται ο frog για να φτάσει από το start στο end.
     * Η πολυπλοκότητα χρόνου της μεθόδου είναι O(1) γιατί χρησιμοποιεί μόνο μαθηματικές πράξεις και δεν περιέχει βρόχους.
     *
     * @param start Η θέση εκκίνησης του frog.
     * @param end   Η θέση που θέλει να φτάσει ο frog.
     * @param jump  Το μήκος του jump που μπορεί να κάνει ο frog.
     * @return      Ο ελάχιστος αριθμός jumps που χρειάζεται ο frog για να φτάσει από το start στο end.
     */
    public static int getFrogJumps(int start, int end, int jump) {
        return (int) Math.ceil((double) (end - start) / jump);
    }

}

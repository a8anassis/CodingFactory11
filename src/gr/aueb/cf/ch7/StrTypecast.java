package gr.aueb.cf.ch7;

import java.util.Scanner;

/**
 * Typecasting between String and other primitive types.
 */
public class StrTypecast {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String lexeme = "";
        int num = 0;

        System.out.println("Εισάγετε έναν ακέραιο αριθμό:");
        lexeme = sc.nextLine();
        num = Integer.parseInt(lexeme);

        System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
    }
}

package gr.aueb.cf.ch8;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Demo class for multiple exceptions.
 */
public class MultipleExceptions {

    public static void main(String[] args) {
        File file = new File("C:/tmp/test.txt");
        char ch = ' ';

        try (Scanner sc = new Scanner(file)) {
            ch = (char) System.in.read();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Exception: " + e.getMessage());
        }
    }
}

package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Διαβάζει και επεξεργάζεται τα περιεχόμενα ενός αρχείου κειμένου.
 */
public class ReadFilesApp {

    public static void main(String[] args) {
        try {
            Path path = Path.of("C:/tmp/students.txt");

            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8).toArray(new String[0])) {
                String[] tokens = line.split(" +");
                String firstname = tokens[0];
                String lastname = tokens[1];
                System.out.printf("Firstname: %s, Lastname: %s ", firstname, lastname);
                for (int i = 2; i < tokens.length; i++) {
                    System.out.printf("%s ", tokens[i]);
                }
                System.out.println();
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
        }
    }
}

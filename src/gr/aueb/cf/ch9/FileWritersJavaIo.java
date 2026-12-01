package gr.aueb.cf.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Demonstrates the usage of java.io package for writing files.
 */
public class FileWritersJavaIo {

    public static void main(String[] args) {
        File file = new File("C:/tmp/file.txt");

        fileWriter(file);
        bufferedWriter(file);
        printWriter(file);
        printStream(file);
    }

    public static void fileWriter(File file) {
        try (FileWriter fw = new FileWriter(file, StandardCharsets.UTF_8, true)) {
            fw.write("Hello World!");
            fw.flush();
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static void bufferedWriter(File file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            bw.write("Hello World!");
            bw.flush();
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static void printWriter(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            pw.printf("Hello World!");
            pw.flush();
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static void printStream(File file) {
        try (PrintStream ps = new PrintStream(file, StandardCharsets.UTF_8)) {
            ps.println("Hello World!");
            ps.flush();
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}

package Day4;

import java.io.*;
import java.util.Scanner;

public class NotesManager {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Notes App ===");
            System.out.println("1. View Notes");
            System.out.println("2. Add Note");
            System.out.println("3. Overwrite Notes");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            String fileName = "";
            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter the file name (with .txt extension): ");
                fileName = scanner.nextLine().trim();
            }

            switch (choice) {
                case 1:
                    viewNotes(fileName);
                    break;
                case 2:
                    addNote(fileName);
                    break;
                case 3:
                    overwriteNotes(fileName);
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private static void viewNotes(String fileName) {
        try (FileInputStream fis = new FileInputStream(fileName)) {
            System.out.println("\n--- Contents of " + fileName + " ---");
            int data;
            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println("\n--- End of File ---");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void addNote(String fileName) {
        System.out.print("Enter note heading: ");
        String heading = scanner.nextLine();

        System.out.println("Enter your note content (type 'END' on a new line to finish):");
        StringBuilder content = new StringBuilder();
        String line;

        while (true) {
            line = scanner.nextLine();
            if (line.equalsIgnoreCase("END")) {
                break;
            }
            content.append(line).append("\n");
        }

        try (FileOutputStream fos = new FileOutputStream(fileName, true)) {
            fos.write(("--- " + heading + " ---\n").getBytes());
            fos.write(content.toString().getBytes());
            fos.write("\n".getBytes());
            System.out.println("Note added to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private static void overwriteNotes(String fileName) {
        System.out.print("Enter new heading: ");
        String heading = scanner.nextLine();

        System.out.println("Enter new note content (type 'END' on a new line to finish):");
        StringBuilder content = new StringBuilder();
        String line;

        while (true) {
            line = scanner.nextLine();
            if (line.equalsIgnoreCase("END")) {
                break;
            }
            content.append(line).append("\n");
        }

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write(("--- " + heading + " ---\n").getBytes());
            fos.write(content.toString().getBytes());
            fos.write("\n".getBytes());
            System.out.println("Note overwritten in " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}

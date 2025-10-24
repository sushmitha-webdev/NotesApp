
import java.io.*;
import java.util.InputMismatchException; // Import for specific exception
import java.util.Scanner;

public class NotesApp {

    private static final String NOTES_FILE = "notes.txt";

    // Method to add a note to the file using FileWriter
    public static void addNote(String note) {
        try (FileWriter writer = new FileWriter(NOTES_FILE, true)) { // append mode
            writer.write(note + System.lineSeparator());
            System.out.println("Note added successfully.");
        } 
        catch (IOException e) {
            // More user-friendly error message
            System.err.println("Error: Could not write note to file. Please check file permissions or disk space.");
            // e.printStackTrace(); // Keep for development, but good to hide from end-user in production
        }
    }

    // Method to read and display all notes using BufferedReader
    public static void displayNotes() {
        File file = new File(NOTES_FILE);
        if (!file.exists()) {
            System.out.println("No notes found. Start by adding some notes.");
            return;
        }

        System.out.println("\n--- All Notes ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(NOTES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("-----------------\n");
        } 
        catch (IOException e) {
            // More user-friendly error message
            System.err.println("Error: Could not read notes from file.");
            // e.printStackTrace(); // Keep for development
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the Notes App!");

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add a note");
            System.out.println("2. Display all notes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            // 1. More Robust Input Handling for choice
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // clear the newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                scanner.nextLine(); // Consume the invalid line
                choice = 0; // Set to an invalid choice to re-display menu
                continue; // Skip the switch and go to next loop iteration
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter your note: ");
                    String note = scanner.nextLine();
                    // 4. Empty Note Handling
                    if (note.trim().isEmpty()) {
                        System.out.println("Note cannot be empty. Please enter some text.");
                    } else {
                        addNote(note);
                    }
                }
                case 2 -> displayNotes();
                case 3 -> {
                    // 2. User Confirmation on Exit
                    System.out.print("Are you sure you want to exit? (yes/no): ");
                    String confirm = scanner.nextLine().trim().toLowerCase();
                    if (confirm.equals("yes")) {
                        System.out.println("Exiting. Have a nice day!");
                    } else {
                        System.out.println("Aborted exit. Returning to menu.");
                        choice = 0; // Set to an invalid choice to loop back to menu
                    }
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);

        scanner.close();
    }
}

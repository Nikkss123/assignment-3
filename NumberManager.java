package ASSIGNMENT3;


import java.io.*;
import java.util.*;

public class NumberManager {

    // List to store random integers
    static List<Integer> numbers = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Display Menu
            System.out.println("\n=== Menu ===");
            System.out.println("1. Load (Generate 10 random 2-digit integers)");
            System.out.println("2. Save (Save numbers to file 'number.txt')");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    loadNumbers();
                    break;
                case 2:
                    saveNumbersToFile();
                    break;
                case 3:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        } while (choice != 3);
    }

    // Load: Generate 10 random 2-digit integers
    public static void loadNumbers() {
        Random rand = new Random();
        numbers.clear(); // Clear previous data

        System.out.println("\nGenerated Numbers:");
        for (int i = 0; i < 10; i++) {
            int num = rand.nextInt(90) + 10; // Generates 10 to 99
            numbers.add(num);
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Save: Write numbers to a text file
    public static void saveNumbersToFile() {
        if (numbers.isEmpty()) {
            System.out.println("No numbers to save. Please load numbers first.");
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter("number.txt"))) {
            for (int num : numbers) {
                writer.println(num);
            }
            System.out.println("Numbers saved to 'number.txt'.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}

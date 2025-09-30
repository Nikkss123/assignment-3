package ASSIGNMENT3;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileStats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path: ");
        String filePath = sc.nextLine();

        int charCount = 0;
        int lineCount = 0;
        int wordCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;
                charCount += line.length(); // count characters excluding newline
                // Split the line into words using whitespace
                String[] words = line.trim().split("\\s+");
                // Check if line is not empty before counting words
                if (words.length == 1 && words[0].isEmpty()) {
                    // empty line, no words
                } else {
                    wordCount += words.length;
                }
            }

            System.out.println("Number of characters: " + charCount);
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        sc.close();
    }
}

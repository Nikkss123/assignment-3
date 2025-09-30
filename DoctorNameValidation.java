package ASSIGNMENT3;


import java.util.Scanner;

//User-defined Exception
class InvalidNameException extends Exception {
 public InvalidNameException(String message) {
     super(message);
 }
}

public class DoctorNameValidation {
 
 // Method to validate doctor name
 public static void validateName(String name) throws InvalidNameException {
     // Regex: only letters and spaces allowed
     if (!name.matches("[a-zA-Z\\s]+")) {
         throw new InvalidNameException("Name is Invalid");
     }
 }

 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter Doctor's Name: ");
     String doctorName = sc.nextLine();

     try {
         validateName(doctorName);
         System.out.println("Doctor's Name is valid: " + doctorName);
     } catch (InvalidNameException e) {
         System.out.println("Exception: " + e.getMessage());
     }

     sc.close();
 }
}

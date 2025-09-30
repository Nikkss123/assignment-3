package ASSIGNMENT3;


import java.util.Scanner;

//User-defined exception
class ZeroNumberException extends Exception {
 public ZeroNumberException(String message) {
     super(message);
 }
}

public class PrimeChecker {
 
 // Method to check if number is prime
 public static boolean isPrime(int num) {
     if (num <= 1) return false;
     for (int i = 2; i <= Math.sqrt(num); i++) {
         if (num % i == 0) return false;
     }
     return true;
 }

 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter a number: ");
     int number = sc.nextInt();

     try {
         // Throw exception if number is zero
         if (number == 0) {
             throw new ZeroNumberException("Number is 0");
         }

         // Check if prime
         if (isPrime(number)) {
             System.out.println(number + " is a prime number.");
         } else {
             System.out.println(number + " is not a prime number.");
         }

     } catch (ZeroNumberException e) {
         System.out.println("Exception caught: " + e.getMessage());
     }

     sc.close();
 }
}

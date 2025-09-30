package ASSIGNMENT3;


import java.util.Scanner;

//Custom Exception
class InvalidDateException extends Exception {
 public InvalidDateException(String message) {
     super(message);
 }
}

//MyDate class
class MyDate {
 private int day, month, year;

 // Accept date with validation
 public void acceptDate() throws InvalidDateException {
     Scanner scanner = new Scanner(System.in);

     System.out.print("Enter day (dd): ");
     day = scanner.nextInt();

     System.out.print("Enter month (mm): ");
     month = scanner.nextInt();

     System.out.print("Enter year (yyyy): ");
     year = scanner.nextInt();

     if (!isValidDate(day, month, year)) {
         throw new InvalidDateException("Invalid Date: " + day + "/" + month + "/" + year);
     }
 }

 // Display date
 public void displayDate() {
     System.out.printf("Date: %02d/%02d/%04d\n", day, month, year);
 }

 // Validation logic
 private boolean isValidDate(int d, int m, int y) {
     if (m < 1 || m > 12) return false;

     int[] daysInMonth = { 31, isLeapYear(y) ? 29 : 28, 31, 30, 31, 30, 
                           31, 31, 30, 31, 30, 31 };

     return d >= 1 && d <= daysInMonth[m - 1];
 }

 // Leap year check
 private boolean isLeapYear(int y) {
     return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
 }
}

//Main class
public class TestMyDate {
 public static void main(String[] args) {
     MyDate date = new MyDate();

     try {
         date.acceptDate();
         date.displayDate();
     } catch (InvalidDateException e) {
         System.out.println("Exception: " + e.getMessage());
     }
 }
}

package ASSIGNMENT3;


import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class EmployeeHashTable {
    public static void main(String[] args) {
        HashMap<String, Double> employeeMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Input employee details
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); // consume newline

            employeeMap.put(name, salary);
        }

        // Display all employee details
        System.out.println("\nEmployee Details:");
        for (Map.Entry<String, Double> entry : employeeMap.entrySet()) {
            System.out.println("Name: " + entry.getKey() + " | Salary: ₹" + entry.getValue());
        }

        // Search for a specific employee
        System.out.print("\nEnter Employee name to search: ");
        String searchName = sc.nextLine();

        if (employeeMap.containsKey(searchName)) {
            System.out.println(searchName + "'s Salary is ₹" + employeeMap.get(searchName));
        } else {
            System.out.println("Employee " + searchName + " not found.");
        }

        sc.close();
    }
}


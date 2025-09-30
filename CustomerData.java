package ASSIGNMENT3;

import java.io.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class CustomerData {

    // File where data will be stored
    static final String FILE_NAME = "customers.dat";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Accept number of customers
            System.out.print("Enter number of customers: ");
            int n = scanner.nextInt();
            scanner.nextLine(); // consume newline

            // Writing to file
            DataOutputStream dos = new DataOutputStream(new FileOutputStream(FILE_NAME));
            for (int i = 0; i < n; i++) {
                System.out.println("Enter details for customer " + (i + 1));

                System.out.print("Customer ID (int): ");
                int c_id = scanner.nextInt();
                scanner.nextLine(); // consume newline

                System.out.print("Customer Name: ");
                String cname = scanner.nextLine();

                System.out.print("Address: ");
                String address = scanner.nextLine();

                System.out.print("Mobile No: ");
                String mobile_no = scanner.nextLine();

                // Write to file
                dos.writeInt(c_id);
                dos.writeUTF(cname);
                dos.writeUTF(address);
                dos.writeUTF(mobile_no);
            }

            dos.close();
            System.out.println("\nCustomer details written to file.\n");

            // Reading from file
            DataInputStream dis = new DataInputStream(new FileInputStream(FILE_NAME));
            System.out.println("Customer Details from File:\n");

            int count = 1;
            while (dis.available() > 0) {
                int c_id = dis.readInt();
                String cname = dis.readUTF();
                String address = dis.readUTF();
                String mobile_no = dis.readUTF();

                System.out.println("Customer " + count++);
                System.out.println("ID       : " + c_id);
                System.out.println("Name     : " + cname);
                System.out.println("Address  : " + address);
                System.out.println("Mobile   : " + mobile_no);
                System.out.println("-----------------------------");
            }

            dis.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}

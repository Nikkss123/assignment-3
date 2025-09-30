package ASSIGNMENT3;


	import java.util.Scanner;
	import java.util.TreeSet;

	public class SortedSetExample {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        TreeSet<Integer> numberSet = new TreeSet<>();

	        System.out.print("Enter number of integers: ");
	        int n = sc.nextInt();

	        System.out.println("Enter " + n + " integers:");
	        for (int i = 0; i < n; i++) {
	            int num = sc.nextInt();
	            boolean added = numberSet.add(num);
	            if (!added) {
	                System.out.println("Duplicate " + num + " not added.");
	            }
	        }

	        // Display in sorted order (TreeSet keeps elements sorted)
	        System.out.println("\nSorted unique elements:");
	        for (int num : numberSet) {
	            System.out.print(num + " ");
	        }

	        // Search for an element
	        System.out.print("\n\nEnter element to search: ");
	        int search = sc.nextInt();

	        if (numberSet.contains(search)) {
	            System.out.println(search + " is present in the collection.");
	        } else {
	            System.out.println(search + " is NOT present in the collection.");
	        }

	        sc.close();
	    }
	}



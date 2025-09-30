package ASSIGNMENT3;

import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class ColourLinkedList {
    public static void main(String[] args) {
        // Step 1: Create LinkedList with red, blue, yellow, orange
        LinkedList<String> colours = new LinkedList<>();
        colours.add("red");
        colours.add("blue");
        colours.add("yellow");
        colours.add("orange");

        // i. Display contents using Iterator
        System.out.println("Contents using Iterator:");
        Iterator<String> itr = colours.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ii. Display contents in reverse using ListIterator
        System.out.println("\nContents in reverse order using ListIterator:");
        ListIterator<String> listItr = colours.listIterator(colours.size());
        while (listItr.hasPrevious()) {
            System.out.println(listItr.previous());
        }

        // iii. Create another list with pink and green
        LinkedList<String> newColours = new LinkedList<>();
        newColours.add("pink");
        newColours.add("green");

        // Insert newColours between blue and yellow
        // Find index of yellow
        int yellowIndex = colours.indexOf("yellow");
        // Add all newColours starting from yellowIndex
        colours.addAll(yellowIndex, newColours);

        // Display final list after insertion
        System.out.println("\nList after inserting pink and green between blue and yellow:");
        for (String colour : colours) {
            System.out.println(colour);
        }
    }
}

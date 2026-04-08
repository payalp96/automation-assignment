package assignment;

import java.util.ArrayList;     //p25


public class program25 {
	public static void main(String[] args) {
        
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");  
        fruits.add("Banana"); 
        fruits.add("Cherry"); 
        fruits.add("Date");   

        System.out.println("Original List: " + fruits);
        if (fruits.size() >= 3) {
            fruits.remove(2);
            System.out.println("Updated List after removing 3rd element: " + fruits);
        } else {
            System.out.println("List does not have a third element.");
        }
    }

}

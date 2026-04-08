package assignment;

import java.util.ArrayList;           //p24


public class program24 {
	 public static void main(String[] args) {
	        
	        ArrayList<String> colors = new ArrayList<>();
	        colors.add("Red");
	        colors.add("Green");
	        colors.add("Blue");

	        System.out.println("Original List: " + colors);
	        int indexToUpdate = 1;
	        
	        
	        String newElement = "Yellow";

	      
	        colors.set(indexToUpdate, newElement);

	        System.out.println("Updated List: " + colors);
	    }
	}



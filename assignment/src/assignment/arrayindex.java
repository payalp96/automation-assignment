package assignment;

import java.util.stream.IntStream;            //p15

public class arrayindex {
	 public static void main(String[] args) {
	        int[] arr = {5, 10, 15, 20};
	        int target = 15;

	        int index = IntStream.range(0, arr.length)
	                             .filter(i -> arr[i] == target)
	                             .findFirst()
	                             .orElse(-1);

	        System.out.println("Index: " + index); 
	    }
}

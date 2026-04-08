package assignment;

import java.util.Arrays;            //p27


public class program27 {
	public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        
        System.out.println("Original Array: " + Arrays.toString(numbers));

      
        int start = 0;
        int end = numbers.length - 1;
        while (start < end) {
            
            int temp = numbers[start];
            numbers[start] = numbers[end];
            numbers[end] = temp;

            
            start++;
            end--;
        }

        System.out.println("Reversed Array: " + Arrays.toString(numbers));
    }
}



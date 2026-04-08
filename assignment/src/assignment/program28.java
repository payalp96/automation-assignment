package assignment;

public class program28 {                    //p28
	 public static void main(String[] args) {
	        int[] arr = {12, 35, 1, 10, 34, 1};
	        int n = arr.length;
	        if (n < 2) {
	            System.out.println("Array should have at least two elements.");
	            return;
	        }
	        int largest = Integer.MIN_VALUE;
	        int secondLargest = Integer.MIN_VALUE;

	        for (int i = 0; i < n; i++) {
	            
	            if (arr[i] > largest) {
	                secondLargest = largest;
	                largest = arr[i];
	            }
	           
	            else if (arr[i] > secondLargest && arr[i] != largest) {
	                secondLargest = arr[i];
	            }
	        }
	        if (secondLargest == Integer.MIN_VALUE) {
	            System.out.println("There is no second largest element.");
	        } else {
	            System.out.println("The second largest element is: " + secondLargest);
	        }
	 }
}

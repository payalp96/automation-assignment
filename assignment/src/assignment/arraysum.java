package assignment;

public class arraysum {
	public static void main(String[] args) {
        
        int[] numbers = {10, 20, 30, 40, 50};
        
        int sum = 0;

                                                      //p13
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        System.out.println("The sum of the array values is: " + sum);
    }
}


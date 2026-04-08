package assignment;
                                      //p18      //not run
import java.util.Scanner;

public class concatenate {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.String);
	        System.out.print("Enter the first string: ");
	        String str1 = sc.nextLine();
	        System.out.print("Enter the second string to add: ");
	        String str2 = sc.nextLine();
	        String result1 = str1 + str2;
	        System.out.println("\nResult (using + operator): " + result1);
	        String result2 = str1.concat(str2);
	        System.out.println("Result (using concat method): " + result2);
	        sc.close();
	    }
}

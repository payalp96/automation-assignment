package assignment;

import java.util.Scanner;                 //p3

public class program3 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        long factorial = 1;
        
        if (num < 0) {
            System.out.println("Error! Factorial of a negative number doesn't exist.");
        } else {
            for (int i = 1; i <= num; i++) {
                factorial *= i; 
            }
            System.out.println("Factorial of " + num + " is: " + factorial);
        }
        sc.close();
    }
}

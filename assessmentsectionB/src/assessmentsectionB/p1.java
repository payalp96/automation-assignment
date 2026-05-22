package assessmentsectionB;

import java.util.Scanner;

public class p1 {
	 public static void main(String[] args) {
	        
	        String validUsername = "admin";
	        String validPassword = "Password123";

	        
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter Username: ");
	        String inputUsername = scanner.nextLine();

	        System.out.print("Enter Password: ");
	        String inputPassword = scanner.nextLine();

	       
	        if (inputUsername.equals(validUsername) && inputPassword.equals(validPassword)) {
	            System.out.println("Login Successful");
	        } else {
	            System.out.println("Access Denied");
	        }

	        
	        scanner.close();
	    }
	}


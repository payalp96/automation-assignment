package assignment;

import java.util.Scanner;
												//p17   
public class comparstring {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String Annapolisstr2 = sc.nextLine();
        if (str1.equals(Annapolisstr2)) {
            System.out.println("\n[equals]: The strings are identical.");
        } else {
            System.out.println("\n[equals]: The strings are different.");
        }
        int result = str1.compareTo(Annapolisstr2);

        if (result == 0) {
            System.out.println("[compareTo]: Strings are equal.");
        } else if (result > 0) {
            System.out.println("[compareTo]: First string is lexicographically greater.");
        } else {
            System.out.println("[compareTo]: Second string is lexicographically greater.");
	}
	 
    
    sc.close();
}
      
}


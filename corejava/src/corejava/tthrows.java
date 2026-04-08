package corejava;

import java.util.InputMismatchException;
import java.util.Scanner;

class xyz {
	public void division() throws Arithmeticexception,Inputmismatcahexception{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a= ");
		int a=sc.nextInt();
		System.out.println("enter b= ");
		int b=sc.nextInt();
		int c=a/b;
		System.out.println("c="+c);
	}
	public void passnum(int num) {
		if (num >0) {
			System.out.println("num="+num);
			
		}else {
			throw new Arithmeticexception("number is less than 0");
		}
	}
	
}

public class tthrows {
	public static void main(String[] args) {
		xyz x= new xyz();
		x.passnum(-234); 
		try {
			x.division();
		}
		catch(ArithmeticException e) {
			System.out.println("");
		
		}

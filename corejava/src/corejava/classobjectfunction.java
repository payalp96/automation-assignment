package corejava;

import java.util.Scanner;

class ABC {
	public void abcClassMethod() {
		System.out.println("abc class method");
		
		}
	public void call(double a) {
		System.out.println("without return type with parameter :" + a);
		
	}
	public int getNumber() {
		System.out.println("with return type without parameter");
		return 123;
	}
	public int getSquare(int num) {
		System.out.println(num+"is coming from main method");
		return num*num;
	}
	
}


public class classobjectfunction {
	public static void main(String[] args) {
		System.out.println("main method");
		ABC a=new ABC();
		a.abcClassMethod();
		
		a.call(456.46);
		
		int res=a.getNumber();
		System.out.println(res);
		
		Scanner sc =new Scanner(System.in);
		System.out.println("enter num to get square :");
		int num=sc.nextInt();
		
		int sq=a.getSquare(num);
		System.out.println("square of "+num+" is "+sq);
	}
	

}

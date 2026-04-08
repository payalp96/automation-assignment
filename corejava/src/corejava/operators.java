package corejava;

public class operators {
	public static void main(String[] args) {
		//Arithmetic operators
		int i=10;
		int j=3;
	System.out.println("value of i="+i);
	System.out.println("addition of i and j="+(i+j));
	System.out.println(i-j);
	System.out.println(i/j);
	System.out.println(i%j);
	int k=i+j;
	System.out.println("k="+k);
	
	double base =34.34;
	double height =4.5;
	double areaofTriangle=(base*height)/2;
	System.out.println("area of tringle="+areaofTriangle);
	
	double radius= 4.5;
	double areaofCircle= Math.PI*radius*radius;
	System.out.println("area of Circle="+areaofCircle);
	
	//Assignment
	int a=12;
	System.out.println("a="+a);
	
	a+=10;
	System.out.println(a);
	
	int b=10;
	b+=a;
	System.out.println(b);
	
	a-=10;
	System.out.println(a);
	
	a*=2;
	System.out.println(a);
	
	a/=3;
	System.out.println(a);
	
	//unary
	int p=11;
	p++;
	System.out.println("p="+p);
	
	p--;
	System.out.println(p);
	
	//conditional
	
	int a1=12, b1=10;
	
	System.out.println(a1>b1);
	System.out.println(a1<b1);
	System.out.println(a1>=b1);
	System.out.println(a1<=b1);
	System.out.println(a1==b1);
	System.out.println(a1 !=b1);
	
	//logical
	
	boolean validUser=true;
	if(!validUser) {
		System.out.println("user is not valid");
	}
	else {
		System.out.println("user  not valid");
	}
	
	
	
	}

}

package corejava;

interface inter1{
	public void interface1method();
	public static void staticInter1() {
		System.out.println("static method in interface1");
		
	}
}
interface inter2 extends inter1{
	public void interface2method();
	public static void staticinter2() {
		System.out.println("static method in interface 2");
	}
}
interface inter3 {
	public void interface3method();
}
class interfacedefination implements inter2,inter3{
	//@override
	public void interface1method() {
		//TODO Auto generated method stub
		System.out.println("interface 1");
		
	}
	//@override
	public void interface3method() {
		//TODO Auto-generated method stub
		System.out.println("interface 3");
	}
	//@override
	public void interface2method() {
		//TODO Auto generated method stub
		System.out.println("interface 2");
	}
	
	
}
public class interfacejava {
	public static void main(String[] args) {
		interfacedefination i=new interfacedefination();
		i.interface1method();
		i.interface2method();
		i.interface3method();
		inter1.staticInter1();
		inter2.staticinter2();
	}
	

}

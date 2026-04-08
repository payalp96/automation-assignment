package corejava;
	abstract class RBI{
		abstract public void SA();// abstract method
		
		abstract public void PL();
		
		public void call() {
			System.out.println("call defualt in abstract RBI class");
			
		}
		
		public static void repoRate() {
			System.out.println("repoRate +-4%");
		}
	}
class SBI extends RBI {
	//@override
	public void SA() {
		//TOO Auto-generated method stub
		System.out.println("SBI SA :5%");
	}
	
	//@override
	public void PL() {
		//TOO Auto-generated method stub
		System.out.println("JAVA PL 8%");
	}
}

class JAVA extends RBI {
	//@override
	public void SA() {
		//TOO Auto-generated method stub
		System.out.println("JAVA SA :6%");
	}
	
	//@override
	public void PL() {
		//TOO Auto-generated method stub
		System.out.println("JAVA PL 8%");
	}
}

public class abstraction {
	public static void main(String[] args) {
		SBI s= new SBI();
		s.SA();
		s.PL();
		s.call();
		SBI.repoRate();
		JAVA j=new JAVA();
		j.SA();
		j.PL();
		JAVA.repoRate();
	}
	
}

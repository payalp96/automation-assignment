package corejava;

class student{
	static {
		System.out.println("static block in student class");
	}
	int roll_no;
	String name;
	double per;
	static String coll_name="TOPS";
	
	student(int roll_no, String name,double per){
		this.roll_no=roll_no;
		this.name=name;
		this.per=per;
	}
	public void showStudentInfo() {
		System.out.println("id="+roll_no+"name="+name+"per="+per);
		
	}
	public static void run() {
		System.out.println("run static in student class");
	}
}
public class staticjava {
	static {
		System.out.println("static block in main method");
		
	}
	public static void main(String[] args) {
		student s1 = new student(1,"payal",56.5);
		s1.showStudentInfo();
		student s2 = new student(2,"nikita",76.5);
		s2.showStudentInfo();
		student s3 = new student(3,"khushi",96.5);
		s3.showStudentInfo();
		student s4 = new student(4,"kajal",85.5);
		s4.showStudentInfo();
		student s5 = new student(5,"priyanka",45.5);
		s5.showStudentInfo();
		
	}
	
}

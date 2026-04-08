package corejava;
          //constructor
          //this keyword
class user1{
	int id;
	String name;
	double value;
	user1() {
		System.out.println("this is default cons");
	
}
	user1(int i){
		this.id=i;
		System.out.println("i="+i);
		
	}
	user1(int i,int j){
		System.out.println("i= "+i+"j="+j);
		
	}
	user1(int id,String name,double value){
		this.id=id;
		this.name=name;
		this.value=value;
		System.out.println("id= "+id+" name=" +name+" value="+value);
	}
	public void showData() {
		System.out.println("id="+id+ "name=" +name+ " value="+value);

	}}

public class user {
	public static void main(String[] args) {
	user1 u=new user1();
	
	user1 u1=new user1(345);
	user1 u2=new user1(12,34);
	
	user1 u3=new user1(1,"payal",345.46);
	u3.showData();
	
	user1 u4=new user1(2,"nikita",4365.4560);
	u4.showData();
	
}
		
}

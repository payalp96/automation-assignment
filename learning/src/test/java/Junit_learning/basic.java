package Junit_learning;

import org.junit.ignore;

public class basic {
	
	@Test
	public void test1() {
		System.out.println("test1");
	}
	
	@Test
	//Ignore
	public void test2() {
		System.out.println("test2");
	}
	@Test
	public void test3() {
		System.out.println("test3");
	}
}

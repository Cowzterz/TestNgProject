package TestNg;

import org.testng.annotations.Test;

public class AnnotationsExample extends BaseClass {

	@Test
	public void TestCase1() {
		System.out.println("Inside TestCase1");
	}

	@Test
	public void TestCase2() {
		System.out.println("Inside TestCase2");
	}
}

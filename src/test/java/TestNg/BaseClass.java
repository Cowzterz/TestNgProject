package TestNg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeMethod
	public void Method1() {
		System.out.println("Inside Before");
	}

	@AfterMethod
	public void Method2() {
		System.out.println("Inside After");
	}

	@BeforeTest
	public void Method3() {
		System.out.println("Before all TestCase");
	}

	@AfterTest
	public void Method4() {
		System.out.println("After all TestCase");
	}
}
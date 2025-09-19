package TestNg;

import org.testng.annotations.Test;

public class AnnotationExample2 extends BaseClass{
	@Test(description="This test will check login",priority=1)
	public void Test3() {
		System.out.println("Inside Test3");
	}
	@Test(enabled=true, description="This test will check signup",priority=0)
	public void Test4() {
		System.out.println("Inside Test4");
	}
	@Test(description="This test will check forgot password",priority=2)
	public void Test5() {
		System.out.println("Inside Test5");
	}
}

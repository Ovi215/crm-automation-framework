package demo;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo3 {
	@Test(groups="reg")
	public void test1() {
		// System.out.println("hey there!!");
		Reporter.log("Hay there!!", true);
	}

	@Test(groups="smoke")
	public void test2() {
		// System.out.println("Come here!!");
		Reporter.log("Come here", true);

	}

	@Test(groups="smoke")
	public void test3() {
		// System.out.println("and!!");
		Reporter.log("And", true);

	}

	@Test
	public void test4() {
		// System.out.println("Go to hell!!");
		Reporter.log("GO TO HELL", true);
	}

}

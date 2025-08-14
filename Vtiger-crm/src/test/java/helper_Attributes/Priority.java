package helper_Attributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority=-1)
	public static void creteCity() {
		Reporter.log("City is created",true);
	}
	
	
	@Test(priority=0)
	public static void modifyCity() {
		Reporter.log("City is Modified",true);
	}
	
	@Test(priority=1)
	public static void deleteCity() {
		Reporter.log("City is Deleted",true);
	}

}

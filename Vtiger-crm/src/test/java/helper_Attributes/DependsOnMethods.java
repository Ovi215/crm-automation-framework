package helper_Attributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethods {
	@Test
	public static void createCity() {
		Reporter.log("City is created",true);
	}
	
	
	@Test(dependsOnMethods = "createCity")
	public static void modifyCity() {
		Reporter.log("City is Modified",true);
	}
	
	@Test(dependsOnMethods = "modifyCity")
	public static void deleteCity() {
		Reporter.log("City is Deleted",true);
	}

}


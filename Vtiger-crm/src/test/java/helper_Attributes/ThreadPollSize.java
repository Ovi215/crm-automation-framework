package helper_Attributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPollSize {
	
	@Test(invocationCount = 10,threadPoolSize = 5)
	public static void create() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Reporter.log("City Cretaed",true);
		Thread.sleep(3000);
		driver.quit();
		}
	
//	
//	@Test(dependsOnMethods = "createCity")
//	public static void modifyCity() {
//		Reporter.log("City is Modified",true);
//	}
	//default value of enabled is true 
	@Test(enabled = false)//Disabled function 
	public static void deleteCity() {
		Reporter.log("City is Deleted",true);
	}


}

package twoDarray;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Program1 {
	@Test(dataProvider = "create2DArray")
	public void logInToFB(String user, String password) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys(user);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.name("login")).click();
		Reporter.log(user+"is logged in successfully");
		driver.quit();
		
	}
	@DataProvider
	public static Object create2DArray() {
		Object[][] students = new Object[5][2];
		students[0][0] ="Owias";
		students[0][1]="Thakur";
		students[1][0] ="Suhail";
		students[1][1]="Malik";
		students[2][0] ="Ishfaq";
		students[2][1]="Ahmad";
		students[3][0] ="Sahil";
		students[3][1]="Sharma";
		students[4][0] ="Vishal";
		students[4][1]="Sharma";

		
		return students;
	 }
//@Test
//    public static void display() {
//        Object[][] students = (Object[][]) create2DArray();
//        for (int i = 0; i < students.length; i++) {
//            Reporter.log("Student " + (i + 1) + ": " + students[i][0] + " " + students[i][1],true);
//  }
   // }
}


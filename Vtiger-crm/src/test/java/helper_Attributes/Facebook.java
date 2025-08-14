package helper_Attributes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Facebook {
	@Test
	public void logInToFacebook() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		WebElement password = driver.findElement(By.id("pass"));
		WebElement loginbtn = driver.findElement(By.name("login"));
		username.sendKeys("admin");
		password.sendKeys("admin");
		loginbtn.click();
		Thread.sleep(3000);
		driver.quit();

	}

}

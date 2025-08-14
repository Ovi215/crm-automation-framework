package Organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrganizationTest {
	public static void main(String[] args) throws InterruptedException, IOException {

		// Load data from properties file
		FileInputStream fis = new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Vtiger-crm\\src\\test\\resources\\commonData.properties");
		Properties p = new Properties();
		p.load(fis);
		String BROWSER = p.getProperty("bro");
		String URL = p.getProperty("url");
		String USERNAME = p.getProperty("un");
		String PASSWORD = p.getProperty("pwd");

		// Launch browser
		WebDriver driver = null;
		switch (BROWSER.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			driver = new ChromeDriver();
			break;
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step 1: Login
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		// Step 2: Create organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.cssSelector("img[src='themes/softed/images/btnL3Add.gif']")).click();

		String orgname = "Ovi-Organization" + (int) (Math.random() * 99999);
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		driver.findElement(By.name("website")).sendKeys("OVISWEB.com");
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

		// Step 3: Verify organization name
		driver.findElement(By.id("mouseArea_Organization Name"));
		
		// Step 4: Sign out
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		act.moveToElement(profile).perform();
		Thread.sleep(1000);
		driver.findElement(By.linkText("Sign Out")).click();
		Thread.sleep(2000);

		driver.quit();
	}
}

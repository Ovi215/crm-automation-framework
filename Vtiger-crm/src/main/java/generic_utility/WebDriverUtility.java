package generic_utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class WebDriverUtility {
	WebDriver driver = null;
	Actions act;

	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
	}

	public void maxWin() {
		driver.manage().window().maximize();
	}

	public void hover(WebElement element) {
		act= new Actions(driver);
		act.moveToElement(element).click().build().perform();
	}

}

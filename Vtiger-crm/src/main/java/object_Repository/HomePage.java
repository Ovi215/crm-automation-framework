package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		    this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Opportunities")
	private WebElement opp;
	
	@FindBy(css="img[src='themes/softed/images/user.PNG']")
	private WebElement profile;
	
	@FindBy(linkText="Sign Out")
	private WebElement sout;
	
	
	public WebElement  getOpportunity() {
		return opp;
	}
	
	public WebElement getProfile() {
		return profile;
	}
	
	public WebElement signOut() {
		return sout;
	}
}


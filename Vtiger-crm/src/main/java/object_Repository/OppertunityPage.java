package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OppertunityPage {
	
//	Initilisation.
	WebDriver driver;
	public  OppertunityPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
//	Declaration.
	@FindBy(css=("img[title='Create Opportunity...']"))
	private WebElement plusIcon;
	
	@FindBy(name=("potentialname"))
	private WebElement opportunityName;
	
	@FindBy(xpath=("//input[@id='related_to_display']/following-sibling::img"))
	private WebElement relatedTo;

	@FindBy(linkText=("Instagram_4275"))
	private WebElement insta_4275;

	@FindBy(name=("button"))
	private WebElement saveBtn;
	
	@FindBy(id=("dtlview_Opportunity Name"))
	private WebElement actualname;
	
	
//	Getters.
	public WebElement getPlusIcon() {
		return plusIcon;
	}
	
	public WebElement getOpportunityName() {
		return opportunityName;
	}
	
	public WebElement getRelatedTo() {
		return relatedTo;
	}
	
	public WebElement getInsta_4275() {
		return insta_4275;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public WebElement getActualname() {
		return actualname;
	}
	
}
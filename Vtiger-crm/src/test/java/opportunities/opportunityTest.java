package opportunities;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_Repository.HomePage;
import object_Repository.LoginPage;
import object_Repository.OppertunityPage;

public class opportunityTest {
	//public static void main(String[] args) throws InterruptedException, IOException {
		@Test
		public static void crreateOppertunity() throws IOException, InterruptedException {
//		Get data From ProperTies File.
//		Get the java representation object of physical file.
//		FileInputStream fis1=new FileInputStream("C:\Users\HP\eclipse-workspace\Vtiger-crm\src\test\resources\commonData.properties");
//		
////		By using object of Properties class, call load method.
//		Properties p=new Properties();
//		p.load(fis1);
//		
////		By using getProperty method, fetch the value.
//		String BROWSER=p.getProperty("bro");
//		String URL=p.getProperty("url");
//		String USERNAME=p.getProperty("un");
//		String PASSWORD=p.getProperty("pwd");
//		
//		System.out.println(BROWSER);
//		System.out.println(URL);
//		System.out.println(USERNAME);
//		System.out.println(PASSWORD);

//		FileUtility
		FileUtility futil = new FileUtility();

		String BROWSER = futil.getDataFromPropertiesFile("bro");
		String URL = futil.getDataFromPropertiesFile("url");
		String USERNAME = futil.getDataFromPropertiesFile("un");
		String PASSWORD = futil.getDataFromPropertiesFile("pwd");

//		Get data from Excel file.
//		FileInputStream fis2 = new FileInputStream(
//				"C:\Users\HP\eclipse-workspace\Vtiger-crm\src\test\resources\TestScriptData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis2);
//		Sheet sh = wb.getSheet("opportunity");

//		Row row = sh.getRow(1);
//		Cell cell = row.getCell(0);
//		String Opportunityname = cell.getStringCellValue();
		
//		String Opportunityname = sh.getRow(1).getCell(0).getStringCellValue();
		String Opportunityname=futil.getDataFromExcellFile("Opportunity", 1, 0);//FileUtility.
		
//		System.out.println(Opportunityname);

//		Set data into Excel File.
//		Sheet sh1 = wb.getSheet("opportunity");
//		Row row1 = sh1.getRow(2);
//		Cell cell1 = row1.createCell(2);
//		cell1.setCellValue("9026481147");
//
//		FileOutputStream fos = new FileOutputStream(
//				"C:\Users\HP\eclipse-workspace\Vtiger-crm\src\test\resources\TestScriptData.xlsx");
//		wb.write(fos);
//
//		wb.close();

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
		}
		
		WebDriverUtility wdutil=new WebDriverUtility(driver);
		wdutil.maxWin();
		

//		Open the VTiger CRM Application.
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

//		Login into VTiger CRM.
//		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		
//		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		lp.getPassword().sendKeys(PASSWORD);
		
//		driver.findElement(By.id("submitButton")).click();
		lp.getLoginbtn().click();

//		Click on Opportunity Link.
//		driver.findElement(By.linkText("Opportunities")).click();
		HomePage hp=new HomePage(driver);
		hp.getOpportunity().click();
		
//		Click PlusIcon.
//		driver.findElement(By.cssSelector("img[title='Create Opportunity...']")).click();
		OppertunityPage op=new OppertunityPage(driver);
		op.getPlusIcon().click();
		
//		WebElement opty = driver.findElement(By.name("potentialname"));
		WebElement opty= op.getOpportunityName();
		String opportunity = "xyz_Opportunity";
		opty.sendKeys(opportunity);

//		Click on Related to.
//		driver.findElement(By.xpath("//input[@id='related_to_display']/following-sibling::img")).click();
		op.getRelatedTo().click();

//		Switch to PopUp window.
		String parentWindow = driver.getWindowHandle();
		Set<String> ids = driver.getWindowHandles();

		for (String id : ids) {
			if (!id.equals(parentWindow)) {
				driver.switchTo().window(id);
				break;
			}
		}
		Thread.sleep(5000);
//		driver.findElement(By.linkText("Instagram_4275")).click();
		op.getInsta_4275().click();
		

//		Switch back to parent window.
		driver.switchTo().window(parentWindow);

//		Click on save button.
//		driver.findElement(By.name("button")).click();
		op.getSaveBtn().click();

//		Verification.
//		String actualname = driver.findElement(By.id("dtlview_Opportunity Name")).getText();
		String actualname= op.getActualname().getText();
		if (actualname.equals(opportunity)) {
			Reporter.log("text matched",true);
		}
		Thread.sleep(3000);
		
//		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
//		Click on profile Icon.
//		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		WebElement profile= hp.getProfile();
		
//		Actions act = new Actions(driver);
//		act.moveToElement(profile).click().build().perform();
		wdutil.hover(profile);
		

//		Click on Sign out button.
//		driver.findElement(By.linkText("Sign Out")).click();
		hp.signOut().click();

		Reporter.log("Opportunity Created Successfully...",true);
		Thread.sleep(4000);
		driver.quit();

	}
}
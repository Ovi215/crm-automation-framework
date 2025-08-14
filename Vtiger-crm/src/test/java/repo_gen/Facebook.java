package repo_gen;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Facebook {
	@Test
	public void adRep() {
		ExtentSparkReporter spark= new ExtentSparkReporter("C:\\Users\\HP\\eclipse-workspace\\Vtiger-crm"
				+ "\\src\\test\\java\\repo_gen\\Reoprt2.html");
		spark.config().setDocumentTitle("Ovi's Report");
		spark.config().setReportName("My IST UD report");
		spark.config().setTheme(Theme.STANDARD);
		
		
		ExtentReports report= new ExtentReports();
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Window", "10");
		report.setSystemInfo("IDE", "Eclips");
		
		
		ExtentTest test = report.createTest("Method 1");
		test.log(Status.INFO, "This is an information");
//		test.log(Status.SKIP, "This is  skipping");
//		test.log(Status.WARNING, "This is warning");
//		test.log(Status.FAIL, "This is Failing");
		test.log(Status.PASS, "Thuis is an Passing");
		report.flush();
		
		}

}

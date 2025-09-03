package packageForTestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport 
{
	public static ExtentReports getExtentReports()
	{
		String path = "C:\\Users\\FR662QB\\eclipse-workspace\\SwagLabsDemoAutomationFramework";
		ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(path);
		extentSparkReporter.config().setDocumentTitle("SwagLabsReport");
		extentSparkReporter.config().setReportName("TestReportSwagLabs");
		
		ExtentReports extentReports = new ExtentReports();
		extentReports.setSystemInfo("OS", "Windows 11");
		extentReports.setSystemInfo("Tester", "Mavurapu Praveen");
		extentReports.setSystemInfo("Environment", "QA");
		return extentReports;
	}

}

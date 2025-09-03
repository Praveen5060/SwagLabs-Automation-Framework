package packageforBaseTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import packageforAppUtilities.AppUtilities;

public class BaseTest {
	
	public WebDriver driver;
	public Properties prop;
	public ChromeOptions chrome_options = new ChromeOptions();
	
	
	public void intializeTest() throws IOException
	{
		FileInputStream fis = new FileInputStream("src/main/java/resources/config/Config.properties");
		prop = new Properties();
		prop.load(fis);
		
		String browserName = prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome"))
		{
			chrome_options.addArguments("--incognito");
			driver = new ChromeDriver(chrome_options);
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@BeforeMethod(alwaysRun=true)
	public void setup() throws IOException
	{
		intializeTest();
		String url = prop.getProperty("url");
		driver.get(url);
		
	}
	
	@AfterMethod(alwaysRun=true)
	public void close() throws InterruptedException
	{
		AppUtilities.appUtil();
		driver.quit();
	}
	
	public void getScreenshot(String testCaseName) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File(System.getProperty("user.home")+"/Downloads/"+testCaseName+".png");
		FileUtils.copyFile(source, destination);
		
		
	}

}

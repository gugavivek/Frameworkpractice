package frameworkpractice.Testcomponents;

import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import frameworkpractice.pageobjects.Landingpage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;


public class Baseclass
{
	WebDriver driver;
	protected Landingpage landingpage;

	public WebDriver  initializedeiver() throws IOException
	{
	try
	{
		
	Properties prop=new Properties();
	
	FileInputStream fis=new FileInputStream(
	System.getProperty("user.dir")+
			"//src//main//java//frameworkpractice//resources//GlobalData.properties");
	prop.load(fis);
	String browser=(System.getProperty("browser")!=null)?System.getProperty("browser"):prop.getProperty("browser");
	if(browser.equalsIgnoreCase("headless"))
	{
		ChromeOptions options =new ChromeOptions();
		
		if(browser.contains("headless"))
		{
		options.addArguments("--headless=new");
		options.addArguments("--window-size=1920,1080");
	    options.addArguments("--disable-gpu");

		}
		driver=new ChromeDriver(options);
		
		//driver.manage().window().setSize(new Dimension(1440,900));
		
	}
	else if(browser.equalsIgnoreCase("chrome"))
	{
		driver=new ChromeDriver();

		}
	else if(browser.equalsIgnoreCase("firefox"))
	{
		driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge"))
	{
		driver=new EdgeDriver();

	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	driver.manage().window().maximize();
	}
	catch(IOException e)
	{
		throw new RuntimeException("Failed to load config file", e);
	}
	return driver;

}
	public List<HashMap<String, String>> ConvertJsonDatatoMap(String pathname) throws IOException
	{
		String json=FileUtils.readFileToString(new File(System.getProperty("user.dir")+pathname),StandardCharsets.UTF_8);
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>>data=mapper.readValue(json, new TypeReference<List<HashMap<String,String>>>(){});
		return data;
	}
	public String TakeScreenshot(WebDriver driver,String testCaseName) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File target=	new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(src, target);
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
		
	}
	@BeforeMethod(alwaysRun=true)
	//@Parameters({"browser","headless"})

	public Landingpage LaunchApplication() throws IOException
	{
	//System.setProperty("browser", "headless");
	//System.setProperty("headless", "headless");

		driver=initializedeiver();
		landingpage=new Landingpage(driver);
		landingpage.goTo();
		return landingpage;
		
	}
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		driver.quit();
	}
}


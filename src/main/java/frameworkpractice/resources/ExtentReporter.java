package frameworkpractice.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporter 
{
	static ExtentReports extent;
	
	public static   ExtentReports ReportMethod()
	{
		String filepath=System.getProperty("user.dir")+"//reports/index.html";
		ExtentSparkReporter path=new ExtentSparkReporter(filepath);
		path.config().setReportName("Practice Framework TestResult");
		path.config().setDocumentTitle("Framework Test Results");
		 extent=new ExtentReports();
		extent.attachReporter(path);
		extent.setSystemInfo("Gugapriya", "Test Automation Framework");
		//extent.createTest(filepath);
		return extent;
	}
	
	

}

package frameworkpractice.Testcomponents;
import frameworkpractice.resources.ExtentReporter;

import org.testng.ITestListener;

import java.io.IOException;
import java.lang.reflect.Field;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import frameworkpractice.resources.ExtentReporter;
import org.openqa.selenium.WebDriver;

public class Listeners extends Baseclass implements ITestListener 

{
	ExtentTest test; ExtentReports extent;
	ThreadLocal<ExtentTest>extentest=new ThreadLocal<ExtentTest>();

	/*public void onStart(ITestContext context) 
	{

	}*/
	@Override
	public void onTestStart(ITestResult result) 
	{
		extent=ExtentReporter.ReportMethod();
		test=extent.createTest(result.getMethod().getMethodName());
		extentest.set(test);
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		extentest.get().log(Status.PASS, "Test Passed");
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		//test.log(Status.FAIL, "Test is Failed");
		
		try 
		{
			
			Field field = result.getTestClass()
                    .getRealClass()
                    .getSuperclass()
                    .getDeclaredField("driver");
			field.setAccessible(true);
			driver = (WebDriver) field.get(result.getInstance());

		/*driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
				.get(result.getInstance());*/
		extentest.get().fail(result.getThrowable());
		}
		catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		String filepath=null;

			 try
			 {
				filepath=TakeScreenshot(driver, result.getMethod().getMethodName());
			 } 
			 catch (IOException e)
			 {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
		
		
			 extentest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	

	@Override
	public void onFinish(ITestContext context) 
	{
		extent.flush();

		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	
	
}

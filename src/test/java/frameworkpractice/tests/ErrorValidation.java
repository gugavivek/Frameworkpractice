package frameworkpractice.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import frameworkpractice.Testcomponents.Baseclass;
import frameworkpractice.Testcomponents.Retry;

public class ErrorValidation extends Baseclass
{
		@Test(groups={"ErrorHandling"},retryAnalyzer=Retry.class)
		public void ErrorValidation()
		{
			landingpage.LoginApplicationDetails("a@gmail.com", "GGG");
			String error=landingpage.getErrorMessage();
			Assert.assertEquals("Incorrect email or password.", error);
		}

}

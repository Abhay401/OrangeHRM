package testcase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.Homepage;
import testbase.Baseclass;

public class TC_001 extends Baseclass
{
		
	@Test
	public void verify_login()
	{
		logger.info("Starting TC001");
		Homepage hp= new Homepage(driver);
		hp.username();
		hp.password();
		hp.login();
		String confrmsg = hp.getconfirmationmsg();
		Assert.assertEquals(confrmsg, "Dashboard");
		logger.info("Ending TC001");
	}
}

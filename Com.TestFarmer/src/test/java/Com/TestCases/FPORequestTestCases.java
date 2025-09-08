package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.ManageProfile.AddViewFarmblockPage;
import Com.ManageProfile.FPORequestPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;

public class FPORequestTestCases extends BaseTest{

	@Test(priority = 1)
	public void TC_001() throws Exception {
		Set_Up();
		test=extent.createTest("TC_001");
		System.out.println("success");
		Thread.sleep(2000);
		LoginPage.clickOnSkipBtn();
		test.info("click on the skip button");
		LoginPage.clickOnContinueBtn();
		test.info("click on the continue button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 2)
	public void TC_LoginTest() throws Exception {

		test=extent.createTest("TC_LoginTest");
		LoginPage.clickAndSendMobileNumber("9890792979"); //data.get("MobileNum")
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");
	}
	@Test(priority = 3)
	public void TC_LoginIDTest(){
		
		test=extent.createTest("TC_LoginIDTest");
		Functions.wait(4000);
		WebElement letStart = driver.findElement(By.xpath("(//android.view.View[@index='1'])[1]")); 
		Functions.wait(1000);
		if (letStart.isDisplayed()) {
		    System.out.println("The Let's start with your Login Id is displayed.");
		} else {
		    System.out.println("The Let's start with your Login Id is not displayed.");
		}
		boolean ss1=letStart.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Let's start with your Login Id is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 4)
	public void TC_OtpPageTest() throws Exception {
		test=extent.createTest("TC_OtpPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("1946"); //data.get("OTP")
		test.info("send four digit otp in four boxes");
	}

	@Test(priority = 5)
	public void TC_DashboardTest() throws Exception {
		test=extent.createTest("DashboardTest1");
		Thread.sleep(3000);
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");
//		Thread.sleep(1000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 6)
	public void MenuTest()
	{
		test=extent.createTest("MenuTest");
		Functions.wait(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 7)
	public void TC_002()
	{
		test=extent.createTest("TC_002");
		Functions.wait(500);
		WebElement  ManageProfile= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Manage Profile']")); 
		Functions.wait(500);
		if (ManageProfile.isDisplayed()) {
		    System.out.println("Manage Profile is displayed.");
		} else {
		    System.out.println("Manage Profile is not displayed.");
		}
		boolean ss1=ManageProfile.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Manage Profile is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 8)
	public void TC_003()
	{
		test=extent.createTest("TC_003");
		Functions.wait(500);
		WebElement ManageProfile = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Manage Profile']")); 
		if (ManageProfile.isEnabled()) {
			System.out.println("Manage Profile is enabled.");
		} else {
			System.out.println("Manage Profile is not enabled.");
		}
		boolean ss=ManageProfile.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Manage Profile is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnManageProfile();
		test.info("click on Manage Profile");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement FPORequests= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='FPO Requests']")); 
		Functions.wait(500);
		if (FPORequests.isDisplayed()) {
		    System.out.println("FPO Requests is displayed.");
		} else {
		    System.out.println("FPO Requests is not displayed.");
		}
		boolean ss1=FPORequests.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("FPO Requests is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement FPORequests = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='FPO Requests']")); 
		if (FPORequests.isEnabled()) {
			System.out.println("FPO Requests is enabled.");
		} else {
			System.out.println("FPO Requests is not enabled.");
		}
		boolean ss=FPORequests.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Add View Farmblock is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		FPORequestPage.clickOnFPORequest();
		test.info("click on FPO Request");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement FPORequests= driver.findElement(By.xpath("//android.view.View[@content-desc='FPO Requests']")); 
		Functions.wait(500);
		if (FPORequests.isDisplayed()) {
		    System.out.println("FPO Requests Page is displayed.");
		} else {
		    System.out.println("FPO Requests Page is not displayed.");
		}
		boolean ss1=FPORequests.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("FPO Requests Page is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
}

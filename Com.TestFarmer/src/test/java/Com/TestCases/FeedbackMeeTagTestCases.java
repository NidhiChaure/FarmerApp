package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.meeTAG.FeedbackMeeTagPage;
import Com.meeTAG.ManageMeeTAGsPage;

public class FeedbackMeeTagTestCases extends BaseTest{
	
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
		WebElement  meeTAG= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='meeTAG']")); 
		Functions.wait(500);
		if (meeTAG.isDisplayed()) {
		    System.out.println("meeTAG Dropdown is displayed.");
		} else {
		    System.out.println("meeTAG Dropdown is not displayed.");
		}
		boolean ss1=meeTAG.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("meeTAG Dropdown is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 8)
	public void TC_003()
	{
		test=extent.createTest("TC_003");
		Functions.wait(500);
		WebElement meeTAG = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='meeTAG']")); 
		if (meeTAG.isEnabled()) {
			System.out.println("meeTAG Dropdown is enabled.");
		} else {
			System.out.println("meeTAG Dropdown is not enabled.");
		}
		boolean ss=meeTAG.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("meeTAG Dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnmeeTAGDropdown();
		test.info("click on meeTAGs dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement  Feedback= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Feedback']")); 
		Functions.wait(500);
		if (Feedback.isDisplayed()) {
		    System.out.println("Feedback Option is displayed.");
		} else {
		    System.out.println("Feedback Option is not displayed.");
		}
		boolean ss1=Feedback.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Feedback Option is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement meeTAG = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Feedback']")); 
		if (meeTAG.isEnabled()) {
			System.out.println("Feedback Option is enabled.");
		} else {
			System.out.println("Feedback Option is not enabled.");
		}
		boolean ss=meeTAG.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Feedback Option is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnFeedback();
		test.info("click on Feedback option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement  FeedbackList= driver.findElement(By.xpath("//android.view.View[@content-desc='Feedback List']")); 
		Functions.wait(500);
		if (FeedbackList.isDisplayed()) {
		    System.out.println("FeedbackList is displayed.");
		} else {
		    System.out.println("FeedbackList is not displayed.");
		}
		boolean ss1=FeedbackList.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("FeedbackList is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(500);
		WebElement  FilterBtn= driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
		Functions.wait(500);
		if (FilterBtn.isDisplayed()) {
		    System.out.println("Filter Button is displayed.");
		} else {
		    System.out.println("Filter Button is not displayed.");
		}
		boolean ss1=FilterBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Filter Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 15)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(500);
		WebElement FilterBtn = driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
		if (FilterBtn.isEnabled()) {
			System.out.println("Filter Button is enabled.");
		} else {
			System.out.println("Filter Button is not enabled.");
		}
		boolean ss=FilterBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Filter Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 16)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnFilterBtn();
		test.info("click on Filter Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		WebElement FromDate = driver.findElement(By.xpath("(//android.view.View[@index='1'])[2]")); 
		if (FromDate.isEnabled()) {
			System.out.println("From Date is enabled.");
		} else {
			System.out.println("From Date is not enabled.");
		}
		boolean ss=FromDate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("From Date is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnFromDate();
		test.info("click on From Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnEditBtn();
		test.info("click on Edit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnClearBox();
		test.info("click on Clear Box");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		FeedbackMeeTagPage.ClearFromDateBox();
		test.info("Clear From Date Box");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		FeedbackMeeTagPage.SendFromDate("6/15/2025");
		test.info("Send From Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnOkBtn();
		test.info("Click on the OK Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		WebElement ToDate = driver.findElement(By.xpath("(//android.view.View[@index='2'])[2]")); 
		if (ToDate.isEnabled()) {
			System.out.println("To Date is enabled.");
		} else {
			System.out.println("To Date is not enabled.");
		}
		boolean ss=ToDate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("To Date is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnToDateBtn();
		test.info("click on To Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnEditBtn();
		test.info("click on Edit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnClearBox();
		test.info("click on Clear Box");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		FeedbackMeeTagPage.ClearFromDateBox();
		test.info("Clear To Date Box");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		FeedbackMeeTagPage.SendFromDate("6/29/2025");
		test.info("Send To Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnOkBtn();
		test.info("Click on the OK Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 31)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		WebElement ResetBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Reset']")); 
		if (ResetBtn.isEnabled()) {
			System.out.println("Reset Button is enabled.");
		} else {
			System.out.println("Reset Button is not enabled.");
		}
		boolean ss=ResetBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Reset Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 32)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(500);
		FeedbackMeeTagPage.clickOnResetBtn();
		test.info("Click on the Reset Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 33)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		WebElement SearchBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Search']")); 
		if (SearchBtn.isEnabled()) {
			System.out.println("Search Button is enabled.");
		} else {
			System.out.println("Search Button is not enabled.");
		}
		boolean ss=SearchBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Search Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
//	@Test(priority = 34)
//	public void TC_029()
//	{
//		test=extent.createTest("TC_029");
//		Functions.wait(500);
//		FeedbackMeeTagPage.clickOnSearchBtn();
//		test.info("Click on the Search Button");
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		Functions.wait(500);
//	}
}

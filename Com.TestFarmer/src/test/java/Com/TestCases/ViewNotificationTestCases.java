package Com.TestCases;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.Pages.ViewNotificationPage;

public class ViewNotificationTestCases extends BaseTest{
	
	@Test(priority = 1)
	public void TC_LoginTest() throws Exception {

		Set_Up();
		Map<String, String> data = Functions.getDataFromSheet("TC_LoginTest");
		test=extent.createTest("TC_LoginTest");
		System.out.println("success");
		Thread.sleep(2000);
		LoginPage.clickOnSkipBtn();
		test.info("click on the skip button");
		LoginPage.clickOnContinueBtn();
		test.info("click on the continue button");
		LoginPage.clickAndSendMobileNumber("9890792979"); //data.get("MobileNum")
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");

	}
	@Test(priority = 2)
	public void TC_OtpPageTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_OtpPageTest");
		test=extent.createTest("TC_OtpPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("1946"); //data.get("OTP")
		test.info("send four digit otp in four boxes");
	}

	@Test(priority = 3)
	public void TC_DashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_DashboardTest");
		test=extent.createTest("DashboardTest1");
		Thread.sleep(3000);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");
		Thread.sleep(1000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(2000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 4)
	public void TC_001()
	{
		test=extent.createTest("TC_001");
		Functions.wait(1000);
		WebElement viewNotification = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='View Notifications']")); 
		if (viewNotification.isDisplayed()) {
		    System.out.println("View Notifications is displayed.");
		} else {
		    System.out.println("View Notifications is not displayed.");
		}
		boolean ss1=viewNotification.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("View Notifications is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 5)
	public void TC_002() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_002");
		WebElement viewNotification = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='View Notifications']")); 
		if (viewNotification.isEnabled()) {
			System.out.println("View Notifications is enabled.");
		} else {
			System.out.println("View Notifications button is not enabled.");
		}
		boolean ss=viewNotification.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("View Notifications is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 6)
	public void TC_003() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_003");
		WebElement viewNotification = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='View Notifications']")); 
		String isClickable = viewNotification.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("View Notifications is clickable.");
		} else {
			System.out.println("View Notifications button is not clickable.");
		}
		org.testng.Assert.assertEquals(viewNotification.getAttribute("clickable"), "true", "View Notifications should be clickable.");
		viewNotification.click();
		test.info("View Notifications is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 7)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(1000);
		WebElement Notification = driver.findElement(By.xpath("//android.view.View[@content-desc='Notifications']")); 
		if (Notification.isDisplayed()) {
		    System.out.println("Notifications is displayed.");
		} else {
		    System.out.println("Notifications is not displayed.");
		}
		boolean ss1=Notification.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Notifications is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 8)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(1000);
		WebElement Date = driver.findElement(By.xpath("(//android.view.View[contains(@content-desc,'07-Mar-2025')])[1]")); 
		if (Date.isDisplayed()) {
		    System.out.println("response By Agronomist is displayed.");
		} else {
		    System.out.println("response By Agronomist is not displayed.");
		}
		boolean ss1=Date.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("response By Agronomist is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_006() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_006");
		WebElement Date = driver.findElement(By.xpath("(//android.view.View[contains(@content-desc,'07-Mar-2025')])[1]")); 
		if (Date.isEnabled()) {
			System.out.println("response By Agronomist is enabled.");
		} else {
			System.out.println("response By Agronomist button is not enabled.");
		}
		boolean ss=Date.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("response By Agronomist is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 10)
	public void TC_007() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_007");
		WebElement Date = driver.findElement(By.xpath("(//android.view.View[contains(@content-desc,'07-Mar-2025')])[1]")); 
		String isClickable = Date.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("response By Agronomist is clickable.");
		} else {
			System.out.println("response By Agronomist is not clickable.");
		}
		org.testng.Assert.assertEquals(Date.getAttribute("clickable"), "true", "response By Agronomist should be clickable.");
		Date.click();
		test.info("response By Agronomist is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(1000);
		WebElement NotificationDetail = driver.findElement(By.xpath("//android.view.View[@content-desc='Notification Detail']")); 
		if (NotificationDetail.isDisplayed()) {
		    System.out.println("Notification Detail is displayed.");
		} else {
		    System.out.println("Notification Detail is not displayed.");
		}
		boolean ss1=NotificationDetail.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Notification Detail is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(1000);
		WebElement ViewBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='View']")); 
		if (ViewBtn.isDisplayed()) {
		    System.out.println("View Button is displayed.");
		} else {
		    System.out.println("View Button is not displayed.");
		}
		boolean ss1=ViewBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("View Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 13)
	public void TC_010() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_010");
		WebElement ViewBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='View']")); 
		if (ViewBtn.isEnabled()) {
			System.out.println("View Button is enabled.");
		} else {
			System.out.println("View Button button is not enabled.");
		}
		boolean ss=ViewBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("View Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 14)
	public void TC_011() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_011");
		WebElement ViewBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='View']")); 
		String isClickable = ViewBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("View Button is clickable.");
		} else {
			System.out.println("View Button is not clickable.");
		}
		org.testng.Assert.assertEquals(ViewBtn.getAttribute("clickable"), "true", "View Button should be clickable.");
		ViewBtn.click();
		test.info("View Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 15)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(1000);
		WebElement AdvisoryDetails = driver.findElement(By.xpath("//android.view.View[@content-desc='Advisory Details']")); 
		if (AdvisoryDetails.isDisplayed()) {
		    System.out.println(" Advisory Details is displayed.");
		} else {
		    System.out.println("Advisory Details is not displayed.");
		}
		boolean ss1=AdvisoryDetails.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Advisory Details is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 16)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(1000);
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isDisplayed()) {
		    System.out.println("Back Button is displayed.");
		} else {
		    System.out.println("Back Button is not displayed.");
		}
		boolean ss1=BackBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Back Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 17)
	public void TC_014() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_014");
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isEnabled()) {
			System.out.println("Back Button is enabled.");
		} else {
			System.out.println("Back Button button is not enabled.");
		}
		boolean ss=BackBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Back Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 18)
	public void TC_015() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_015");
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		String isClickable = BackBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Back Button is clickable");
		} else {
			System.out.println("Back Button is not clickable.");
		}
		org.testng.Assert.assertEquals(BackBtn.getAttribute("clickable"), "true", "Back Button should be clickable.");
		BackBtn.click();
		test.info("Back Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 19)
	public void TC_016() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_016");
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		BackBtn.click();
		System.out.println("Back Button is clickable");
		test.info("Back Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 20)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(1000);
		WebElement FilterBtn = driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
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
	@Test(priority = 21)
	public void TC_018() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_018");
		WebElement FilterBtn = driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
		if (FilterBtn.isEnabled()) {
			System.out.println("Filter Button is enabled.");
		} else {
			System.out.println("Filter Button button is not enabled.");
		}
		boolean ss=FilterBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Filter Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 22)
	public void TC_019() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_019");
		WebElement FilterBtn = driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
		String isClickable = FilterBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Filter Button is clickable");
		} else {
			System.out.println("Filter Button is not clickable.");
		}
		org.testng.Assert.assertEquals(FilterBtn.getAttribute("clickable"), "true", "Filter Button should be clickable.");
		FilterBtn.click();
		test.info("Filter Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 23)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(1000);
		WebElement FromDate = driver.findElement(By.xpath("(//android.view.View[@index='1'])[2]")); 
		if (FromDate.isDisplayed()) {
		    System.out.println("From Date is displayed.");
		} else {
		    System.out.println("From Date is not displayed.");
		}
		boolean ss1=FromDate.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("From Date is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 24)
	public void TC_021() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_021");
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
	
	@Test(priority = 25)
	public void TC_022() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_022");
		WebElement FromDate = driver.findElement(By.xpath("(//android.view.View[@index='1'])[2]")); 
		String isClickable = FromDate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("From Date is clickable");
		} else {
			System.out.println("From Date is not clickable.");
		}
		org.testng.Assert.assertEquals(FromDate.getAttribute("clickable"), "true", "From Date should be clickable.");
		FromDate.click();
		test.info("From Date is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 26)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(1000);
		WebElement OkBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		if (OkBtn.isDisplayed()) {
		    System.out.println("Ok Button is displayed.");
		} else {
		    System.out.println("Ok Button is not displayed.");
		}
		boolean ss1=OkBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Ok Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 27)
	public void TC_024() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_024");
		WebElement OkBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		if (OkBtn.isEnabled()) {
			System.out.println("Ok Button is enabled.");
		} else {
			System.out.println("Ok Button is not enabled.");
		}
		boolean ss=OkBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Ok Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 28)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(1000);
		WebElement CancelBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Cancel']")); 
		if (CancelBtn.isDisplayed()) {
		    System.out.println("Cancel Button is displayed.");
		} else {
		    System.out.println("Cancel Button is not displayed.");
		}
		boolean ss1=CancelBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Cancel Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void TC_026() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_026");
		WebElement CancelBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Cancel']")); 
		if (CancelBtn.isEnabled()) {
			System.out.println("Cancel Button is enabled.");
		} else {
			System.out.println("Cancel Button is not enabled.");
		}
		boolean ss=CancelBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Cancel Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 30)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(1000);
		WebElement editBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		if (editBtn.isDisplayed()) {
		    System.out.println("Edit Button is displayed.");
		} else {
		    System.out.println("Edit Button is not displayed.");
		}
		boolean ss1=editBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Edit Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 31)
	public void TC_028() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_028");
		WebElement editBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		if (editBtn.isEnabled()) {
			System.out.println("Edit Button is enabled.");
		} else {
			System.out.println("Edit Button is not enabled.");
		}
		boolean ss=editBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Edit Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 32)
	public void TC_029() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_029");
		WebElement editBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		String isClickable = editBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Edit button is clickable");
		} else {
			System.out.println("Edit button is not clickable.");
		}
		org.testng.Assert.assertEquals(editBtn.getAttribute("clickable"), "true", "Edit Button should be clickable.");
		editBtn.click();
		test.info("Edit button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 33)
	public void TC_030() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_030");
		WebElement ClearDateBtn = driver.findElement(By.xpath("//android.widget.EditText[@index='1']")); 
		String isClickable = ClearDateBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("ClearDate button is clickable");
		} else {
			System.out.println("ClearDate button is not clickable.");
		}
		org.testng.Assert.assertEquals(ClearDateBtn.getAttribute("clickable"), "true", "ClearDate Button should be clickable.");
		ClearDateBtn.click();
		test.info("ClearDate button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 34)
	public void TC_031() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_031");
		ViewNotificationPage.ClearDate();
		test.info("Clear Date ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 35)
	public void TC_032() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_032");
		ViewNotificationPage.SendDate("5/03/2025");
		test.info("Send Date ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 36)
	public void TC_033() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_033");
		WebElement OkBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		String isClickable = OkBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok button is clickable");
		} else {
			System.out.println("Ok button is not clickable.");
		}
		org.testng.Assert.assertEquals(OkBtn.getAttribute("clickable"), "true", "Ok Button should be clickable");
		OkBtn.click();
		test.info("Ok button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 37)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(1000);
		WebElement ToDate = driver.findElement(By.xpath("(//android.view.View[@index='2'])[2]")); 
		if (ToDate.isDisplayed()) {
		    System.out.println("To Date is displayed.");
		} else {
		    System.out.println("To Date is not displayed.");
		}
		boolean ss1=ToDate.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("To Date is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 38)
	public void TC_035() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_035");
		WebElement ToDate = driver.findElement(By.xpath("(//android.view.View[@index='2'])[2]")); 
		if (ToDate.isEnabled()) {
			System.out.println("TO Date is enabled.");
		} else {
			System.out.println("TO Date is not enabled.");
		}
		boolean ss=ToDate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("TO Date is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 39)
	public void TC_036() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_036");
		WebElement ToDate = driver.findElement(By.xpath("(//android.view.View[@index='2'])[2]")); 
		String isClickable = ToDate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("TO Date is clickable");
		} else {
			System.out.println("TO Date is not clickable.");
		}
		org.testng.Assert.assertEquals(ToDate.getAttribute("clickable"), "true", "TO Date should be clickable.");
		ToDate.click();
		test.info("TO Date is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 40)
	public void TC_037() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_037");
		WebElement editBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		String isClickable = editBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Edit button is clickable");
		} else {
			System.out.println("Edit button is not clickable.");
		}
		org.testng.Assert.assertEquals(editBtn.getAttribute("clickable"), "true", "Edit Button should be clickable.");
		editBtn.click();
		test.info("Edit button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 41)
	public void TC_038() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_038");
		WebElement ClearDateBtn = driver.findElement(By.xpath("//android.widget.EditText[@index='1']")); 
		String isClickable = ClearDateBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("ClearDate button is clickable");
		} else {
			System.out.println("ClearDate button is not clickable.");
		}
		org.testng.Assert.assertEquals(ClearDateBtn.getAttribute("clickable"), "true", "ClearDate Button should be clickable.");
		ClearDateBtn.click();
		test.info("ClearDate button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 42)
	public void TC_039() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_039");
		ViewNotificationPage.ClearDate();
		test.info("Clear Date ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 43)
	public void TC_040() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_040");
		ViewNotificationPage.SendDate("5/03/2025");
		test.info("Send Date ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 44)
	public void TC_041() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_041");
		WebElement OkBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		String isClickable = OkBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok button is clickable");
		} else {
			System.out.println("Ok button is not clickable.");
		}
		org.testng.Assert.assertEquals(OkBtn.getAttribute("clickable"), "true", "Ok Button should be clickable");
		OkBtn.click();
		test.info("Ok button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 45)
	public void TC_042() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_042");
		WebElement SubmitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		String isClickable = SubmitBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Submit button is clickable");
		} else {
			System.out.println("Submit button is not clickable.");
		}
		org.testng.Assert.assertEquals(SubmitBtn.getAttribute("clickable"), "true", "Submit Button should be clickable");
		SubmitBtn.click();
		test.info("Submit button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 46)
	public void TC_043()
	{
		test=extent.createTest("TC_043");
		Functions.wait(1000);
		WebElement clearFilterBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear filter']")); 
		if (clearFilterBtn.isDisplayed()) {
		    System.out.println("clearFilter Button is displayed.");
		} else {
		    System.out.println("clearFilter Button is not displayed.");
		}
		boolean ss1=clearFilterBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("clearFilter Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 47)
	public void TC_044() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_044");
		WebElement clearFilterBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear filter']")); 
		if (clearFilterBtn.isEnabled()) {
			System.out.println("clearFilter Button is enabled.");
		} else {
			System.out.println("clearFilter Buttonis not enabled.");
		}
		boolean ss=clearFilterBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("clearFilter Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 48)
	public void TC_045() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_045");
		WebElement clearFilterBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear filter']")); 
		String isClickable = clearFilterBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("clearFilter Button is clickable");
		} else {
			System.out.println("clearFilter Button is not clickable.");
		}
		org.testng.Assert.assertEquals(clearFilterBtn.getAttribute("clickable"), "true", "clearFilter Button should be clickable.");
		clearFilterBtn.click();
		test.info("clearFilter Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 49)
	public void MenuTest2()
	{
		test=extent.createTest("MenuTest2");
		Functions.wait(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
	}
	
	@Test(priority = 50)
	public void ScrollLogoutTest()
	{
		test=extent.createTest("ScrollLogoutTest");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.widget.ImageView[@content-desc='Log Out']");
		System.out.println("Scroll till the Logout");
		test.info("Scroll till the Logout");
		Functions.wait(500);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 51)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(1000);
		WebElement LogoutBtn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Log Out']")); 
		Functions.wait(1000);
		if (LogoutBtn.isDisplayed()) {
		    System.out.println("Logout Button is displayed.");
		} else {
		    System.out.println("Logout Button is not displayed.");
		}
		boolean ss1=LogoutBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Logout Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
	@Test(priority = 52)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(1000);
		WebElement LogoutBtn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Log Out']")); 
		if (LogoutBtn.isEnabled()) {
			System.out.println("Logout Button is enabled.");
		} else {
			System.out.println("Logout Button is not enabled.");
		}
		boolean ss=LogoutBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Logout Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =53)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(1000);
		WebElement LogoutBtn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Log Out']")); 
		String isClickable = LogoutBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Logout Button is clickable.");
		} else {
			System.out.println("Logout Button is not clickable.");
		}
		org.testng.Assert.assertEquals(LogoutBtn.getAttribute("clickable"), "true", "Logout Button should be clickable.");
		LogoutBtn.click();
		test.info("Logout Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 54)
	public void TC_049()
	{
		test=extent.createTest("TC_049");
		Functions.wait(1000);
		WebElement SureText = driver.findElement(By.xpath("//android.view.View[@content-desc='Are you sure you want to Logout?']")); 
		Functions.wait(1000);
		if (SureText.isDisplayed()) {
		    System.out.println("Are you sure you want to logout text is displayed.");
		} else {
		    System.out.println("Are you sure you want to logout text is not displayed.");
		}
		boolean ss1=SureText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Are you sure you want to logout text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 55)
	public void TC_050()
	{
		test=extent.createTest("TC_050");
		Functions.wait(1000);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='No']")); 
		Functions.wait(1000);
		if (NoBtn.isDisplayed()) {
		    System.out.println("No button is displayed.");
		} else {
		    System.out.println("No button is not displayed.");
		}
		boolean ss1=NoBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("No button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 56)
	public void TC_051()
	{
		test=extent.createTest("TC_051");
		Functions.wait(1000);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='No']")); 
		if (NoBtn.isEnabled()) {
			System.out.println("No Button is enabled.");
		} else {
			System.out.println("No Button is not enabled.");
		}
		boolean ss=NoBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("No Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 57)
	public void TC_052()
	{
		test=extent.createTest("TC_052");
		Functions.wait(1000);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		Functions.wait(1000);
		if (YesBtn.isDisplayed()) {
		    System.out.println("Yes button is displayed.");
		} else {
		    System.out.println("Yes button is not displayed.");
		}
		boolean ss1=YesBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Yes button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 58)
	public void TC_053()
	{
		test=extent.createTest("TC_053");
		Functions.wait(1000);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		if (YesBtn.isEnabled()) {
			System.out.println("Yes Button is enabled.");
		} else {
			System.out.println("Yes Button is not enabled.");
		}
		boolean ss=YesBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Yes Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =59)
	public void TC_054()
	{
		test=extent.createTest("TC_054");
		Functions.wait(1000);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		String isClickable = YesBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Yes Button is clickable.");
		} else {
			System.out.println("Yes Button is not clickable.");
		}
		org.testng.Assert.assertEquals(YesBtn.getAttribute("clickable"), "true", "Yes Button should be clickable.");
		YesBtn.click();
		test.info("Yes Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	

	

}

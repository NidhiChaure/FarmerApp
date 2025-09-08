package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.MoitureSensors.ViewDataShowGraphPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;

public class ViewDataShowGraphTestCases extends BaseTest {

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
		Functions.wait(500);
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
		WebElement  MoitureSensor= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Moisture Sensors']")); 
		Functions.wait(500);
		if (MoitureSensor.isDisplayed()) {
		    System.out.println("Moisture Sensors is displayed.");
		} else {
		    System.out.println("Moisture Sensors is not displayed.");
		}
		boolean ss1=MoitureSensor.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Moisture Sensors is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 8)
	public void TC_003()
	{
		test=extent.createTest("TC_003");
		Functions.wait(500);
		WebElement MoitureSensor = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Mandi Rate']")); 
		if (MoitureSensor.isEnabled()) {
			System.out.println("Moisture Sensors is enabled.");
		} else {
			System.out.println("Moisture Sensors is not enabled.");
		}
		boolean ss=MoitureSensor.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Moisture Sensors is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnMoitureSensor();
		test.info("click on Moiture Sensor dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement  ViewDataShowGraph= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='View Data - Show Graph']")); 
		Functions.wait(500);
		if (ViewDataShowGraph.isDisplayed()) {
		    System.out.println("View Data Show Graph is displayed.");
		} else {
		    System.out.println("View Data Show Graph is not displayed.");
		}
		boolean ss1=ViewDataShowGraph.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("View Data Show Graph is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement ViewDataShowGraph = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='View Data - Show Graph']")); 
		if (ViewDataShowGraph.isEnabled()) {
			System.out.println("View Data Show Graph is enabled.");
		} else {
			System.out.println("View Data Show Graph is not enabled.");
		}
		boolean ss=ViewDataShowGraph.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("View Data Show Graph is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnViewDataShowGraph();
		test.info("click on View Data Show Graph");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement  MoistourText= driver.findElement(By.xpath("//android.view.View[@content-desc='Moisture Sensors']")); 
		Functions.wait(500);
		if (MoistourText.isDisplayed()) {
		    System.out.println("Moistour Sensor Text is displayed.");
		} else {
		    System.out.println("Moistour Sensor Text is not displayed.");
		}
		boolean ss1=MoistourText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Moistour Sensor Text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnselectFarmAM1();
		test.info("click on Select Farm AM1");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 15)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnPalava1Option();
		test.info("click on Palava1 Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 16)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnselectPalava1();
		test.info("click on Select Palava1");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnAM1Option();
		test.info("click on AM1 Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(2000);
		WebElement  ViewWeature= driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'VIEW WEATHER')]")); 
		Functions.wait(500);
		if (ViewWeature.isDisplayed()) {
		    System.out.println("VIEW WEATHER is displayed.");
		} else {
		    System.out.println("VIEW WEATHER is not displayed.");
		}
		boolean ss1=ViewWeature.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("VIEW WEATHER is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(2000);
		WebElement  ViewWeature= driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'VIEW WEATHER')]")); 
		if (ViewWeature.isEnabled()) {
			System.out.println("VIEW WEATHER  is enabled.");
		} else {
			System.out.println("VIEW WEATHER  is not enabled.");
		}
		boolean ss=ViewWeature.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("VIEW WEATHER  is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(1000);
		ViewDataShowGraphPage.clickOnViewWeature();
		test.info("click on View Weature ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(1000);
		WebElement  WeatureDetails= driver.findElement(By.xpath("//android.view.View[@content-desc='Weather Details']")); 
		Functions.wait(500);
		if (WeatureDetails.isDisplayed()) {
		    System.out.println("Weature Details is displayed.");
		} else {
		    System.out.println("Weature Details is not displayed.");
		}
		boolean ss1=WeatureDetails.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Weature Details is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(1000);
		WebElement  BackBtn= driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isEnabled()) {
			System.out.println("Back Button is enabled.");
		} else {
			System.out.println("Back Button is not enabled.");
		}
		boolean ss=BackBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Back Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(1000);
		ViewDataShowGraphPage.clickOnBackBtn();
		test.info("click on Back Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		ViewDataShowGraphPage.SelectDay();
		test.info("click on Select Day");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnWeekoption();
		test.info("click on click on Week Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		ViewDataShowGraphPage.SelectWeek();
		test.info("click on Select Week");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnMonthOption();
		test.info("click on click on Month Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		WebElement  Table= driver.findElement(By.xpath("//android.view.View[@content-desc='Table']")); 
		Functions.wait(500);
		if (Table.isDisplayed()) {
		    System.out.println("Table Text is displayed.");
		} else {
		    System.out.println("Table Text is not displayed.");
		}
		boolean ss1=Table.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Table text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		WebElement  Table= driver.findElement(By.xpath("//android.view.View[@content-desc='Table']")); 
		if (Table.isEnabled()) {
			System.out.println("Table text is enabled.");
		} else {
			System.out.println("Table text is not enabled.");
		}
		boolean ss=Table.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Table text is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		ViewDataShowGraphPage.clickOnTableSwitch();
		test.info("click on Switch Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
}

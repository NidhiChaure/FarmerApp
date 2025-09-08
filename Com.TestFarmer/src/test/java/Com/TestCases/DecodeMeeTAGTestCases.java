package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.sikuli.script.FindFailed;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.meeTAG.DecodeMeeTAGPage;
import Com.meeTAG.ManageMeeTAGsPage;

public class DecodeMeeTAGTestCases extends BaseTest{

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
		DecodeMeeTAGPage.clickOnmeeTAGDropdown();
		test.info("click on meeTAGs dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement  DecodemeeTAGs= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Decode meeTAG']")); 
		Functions.wait(500);
		if (DecodemeeTAGs.isDisplayed()) {
		    System.out.println("Decode meeTAGs is displayed.");
		} else {
		    System.out.println("Decode meeTAGs is not displayed.");
		}
		boolean ss1=DecodemeeTAGs.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Decode meeTAGs is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement DecodemeeTAGs = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Decode meeTAG']")); 
		if (DecodemeeTAGs.isEnabled()) {
			System.out.println("Decode meeTAGs is enabled.");
		} else {
			System.out.println("Decode meeTAGs is not enabled.");
		}
		boolean ss=DecodemeeTAGs.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Decode meeTAGs is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		DecodeMeeTAGPage.clickOnDecodemeeTAGs();
		test.info("click on Decode meeTAGs");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		DecodeMeeTAGPage.clickOnOnlythistime();
		test.info("click on only this time button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 14)
	public void TC_009() throws FindFailed
	{
		test=extent.createTest("TC_009");
		Functions.wait(5000);
	    Functions.SikuliHelper();
	    System.out.println("click image");
	}
	@Test(priority = 15)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(500);
		DecodeMeeTAGPage.clickOnDecodeImage();
		test.info("click on Decode Image");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 16)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(5000);
		WebElement  QRDecode= driver.findElement(By.xpath("//android.view.View[@content-desc='QR Code']")); 
		Functions.wait(500);
		if (QRDecode.isDisplayed()) {
		    System.out.println("QR Code is displayed.");
		} else {
		    System.out.println("QR Code is not displayed.");
		}
		boolean ss1=QRDecode.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("QR code is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(1000);
		WebElement  code= driver.findElement(By.xpath("//android.view.View[@content-desc='2023084911']")); 
		Functions.wait(500);
		if (code.isDisplayed()) {
		    System.out.println("Code is displayed.");
		} else {
		    System.out.println("Code is not displayed.");
		}
		boolean ss1=code.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("code is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
}

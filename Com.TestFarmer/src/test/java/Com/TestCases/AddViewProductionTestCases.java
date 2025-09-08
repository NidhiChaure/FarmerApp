package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.ManageProfile.AddViewFarmblockPage;
import Com.ManageProfile.AddViewProductionPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;

public class AddViewProductionTestCases extends BaseTest{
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
		AddViewProductionPage.clickOnManageProfile();
		test.info("click on Manage Profile");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement AddViewProduction= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Add/View Production']")); 
		Functions.wait(500);
		if (AddViewProduction.isDisplayed()) {
		    System.out.println("Add View Production is displayed.");
		} else {
		    System.out.println("Add View Production is not displayed.");
		}
		boolean ss1=AddViewProduction.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add View Production is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement AddViewProduction = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Add/View Production']")); 
		if (AddViewProduction.isEnabled()) {
			System.out.println("Add View Production is enabled.");
		} else {
			System.out.println("Add View Production is not enabled.");
		}
		boolean ss=AddViewProduction.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Add View Farmblock is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		AddViewProductionPage.clickOnAddViewProduction();
		test.info("click on Add View Production");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement FarmerProduction= driver.findElement(By.xpath("//android.view.View[@content-desc='Farmer Production']")); 
		Functions.wait(500);
		if (FarmerProduction.isDisplayed()) {
		    System.out.println("Farmer Production is displayed.");
		} else {
		    System.out.println("Farmer Production is not displayed.");
		}
		boolean ss1=FarmerProduction.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Farmer Production is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(500);
		WebElement AddBtn= driver.findElement(By.xpath("//android.widget.Button[@index='3']")); 
		Functions.wait(500);
		if (AddBtn.isDisplayed()) {
		    System.out.println("Add Button is displayed.");
		} else {
		    System.out.println("Add Button is not displayed.");
		}
		boolean ss1=AddBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 15)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(500);
		WebElement AddBtn = driver.findElement(By.xpath("//android.widget.Button[@index='3']")); 
		if (AddBtn.isEnabled()) {
			System.out.println("Add Button is enabled.");
		} else {
			System.out.println("Add Button is not enabled.");
		}
		boolean ss=AddBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Add Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 16)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(500);
		AddViewProductionPage.clickOnAddBtn();
		test.info("click on Add Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		WebElement AddCropData= driver.findElement(By.xpath("//android.view.View[@content-desc='Add Crop Data']")); 
		Functions.wait(500);
		if (AddCropData.isDisplayed()) {
		    System.out.println("Add Crop Data is displayed.");
		} else {
		    System.out.println("Add Crop Data is not displayed.");
		}
		boolean ss1=AddCropData.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add Crop Data is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(500);
		WebElement SelectCrop = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select Crop']")); 
		if (SelectCrop.isEnabled()) {
			System.out.println("Select Crop is enabled.");
		} else {
			System.out.println("Select Crop is not enabled.");
		}
		boolean ss=SelectCrop.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Crop is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		AddViewProductionPage.SelectCrop();
		test.info("click on Select Crop dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		WebElement BrinjalOption = driver.findElement(By.xpath("//android.view.View[@content-desc='Brinjal']")); 
		if (BrinjalOption.isEnabled()) {
			System.out.println("Brinjal Option is enabled.");
		} else {
			System.out.println("Brinjal Option is not enabled.");
		}
		boolean ss=BrinjalOption.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Brinjal Option is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		AddViewProductionPage.clickOnBrinjalOption();
		test.info("click on Brinjal Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		WebElement SelectCropVariety = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select Crop Variety']")); 
		if (SelectCropVariety.isEnabled()) {
			System.out.println("Select Crop Variety dropdown is enabled.");
		} else {
			System.out.println("Select Crop Variety dropdown is not enabled.");
		}
		boolean ss=SelectCropVariety.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Crop Variety dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		AddViewProductionPage.SelectCropVariety();
		test.info("click on Select Crop Variety dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		WebElement SelectCropVariety = driver.findElement(By.xpath("//android.view.View[@content-desc='Naveen']")); 
		if (SelectCropVariety.isEnabled()) {
			System.out.println("Naveen Option is enabled.");
		} else {
			System.out.println("Naveen Option is not enabled.");
		}
		boolean ss=SelectCropVariety.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Naveen Option is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		AddViewProductionPage.clickOnNaveenOption();
		test.info("click on Naveen Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		WebElement CropYear = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Crop Year']")); 
		if (CropYear.isEnabled()) {
			System.out.println("Crop Year dropdown is enabled.");
		} else {
			System.out.println("Crop Year dropdown is not enabled.");
		}
		boolean ss=CropYear.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Crop Year dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		AddViewProductionPage.SelectCropYear();
		test.info("click on crop Year dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		WebElement yearOption = driver.findElement(By.xpath("//android.view.View[@content-desc='2025']")); 
		if (yearOption.isEnabled()) {
			System.out.println("year Option is enabled.");
		} else {
			System.out.println("year Option is not enabled.");
		}
		boolean ss=yearOption.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("year Option is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		AddViewProductionPage.clickOnYearOption();
		test.info("click on Year Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		WebElement CropSeason = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Crop Season']")); 
		if (CropSeason.isEnabled()) {
			System.out.println("Crop Season dropdown is enabled.");
		} else {
			System.out.println("Crop Season dropdown is not enabled.");
		}
		boolean ss=CropSeason.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Crop Season dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 31)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		AddViewProductionPage.SelectCropSeason();
		test.info("click on Select Crop Season dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 32)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(500);
		WebElement KharifOption = driver.findElement(By.xpath("//android.view.View[@content-desc='Kharif']")); 
		if (KharifOption.isEnabled()) {
			System.out.println("Kharif Option is enabled.");
		} else {
			System.out.println("Kharif Option is not enabled.");
		}
		boolean ss=KharifOption.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Kharif Option is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 33)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		AddViewProductionPage.clickOnKharifOption();
		test.info("click on Kharif Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 34)
	public void TC_029()
	{
		test=extent.createTest("TC_029");
		Functions.wait(500);
		WebElement QuantityInKg = driver.findElement(By.xpath("//android.widget.EditText[@index='4']")); 
		if (QuantityInKg.isEnabled()) {
			System.out.println("Quantity In Kg text filed is enabled.");
		} else {
			System.out.println("Quantity In Kg text filed  is not enabled.");
		}
		boolean ss=QuantityInKg.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Quantity In Kg text filed  is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 35)
	public void TC_030()
	{
		test=extent.createTest("TC_030");
		Functions.wait(500);
		AddViewProductionPage.clickOnQuantityInKg();
		Functions.wait(2000);
		AddViewProductionPage.sendQuantityInKg("20");
		test.info("Send Quantity In Kg text filed is 20 Kg");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 36)
	public void TC_031()
	{
		test=extent.createTest("TC_031");
		Functions.wait(500);
		WebElement RateinRs = driver.findElement(By.xpath("//android.widget.EditText[@index='5']")); 
		if (RateinRs.isEnabled()) {
			System.out.println("Rate in Rs text filed is enabled.");
		} else {
			System.out.println("Rate in Rs text filed  is not enabled.");
		}
		boolean ss=RateinRs.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Rate in Rs text filed  is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 37)
	public void TC_032()
	{
		test=extent.createTest("TC_032");
		Functions.wait(500);
		AddViewProductionPage.clickOnRateinRs();
		Functions.wait(2000);
		AddViewProductionPage.sendRateinRs("300");
		test.info("Send Rate In Rs text filed is 300 rs");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 38)
	public void TC_033()
	{
		test=extent.createTest("TC_033");
		Functions.wait(500);
		WebElement  SubmitBtn= driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		if (SubmitBtn.isEnabled()) {
			System.out.println("Submit Button is enabled.");
		} else {
			System.out.println("Submit Button  is not enabled.");
		}
		boolean ss=SubmitBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Submit Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
//	@Test(priority = 39)
//	public void TC_034()
//	{
//		test=extent.createTest("TC_034");
//		Functions.wait(500);
//		AddViewProductionPage.clickOnSubmitBtn();
//		test.info("Click on the submit button");
//		Functions.wait(1000);
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		
//	}
	
}

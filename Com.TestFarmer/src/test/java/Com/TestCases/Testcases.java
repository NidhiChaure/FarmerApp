package Com.TestCases;


import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.util.Assert;

import Com.AdvisoryPages.AdvisoryDetailsPage;
import Com.AdvisoryPages.AdvisoryPage;
import Com.AdvisoryPages.AgroAdvisoryPage;
import Com.AdvisoryPages.AgroLogoutPage;
import Com.AdvisoryPages.AgroPendingAdvisory;
import Com.AdvisoryPages.AgroViewAdvisory;
import Com.AdvisoryPages.CreateAdvisoryPage;
import Com.AdvisoryPages.CreateResponsePage;
import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.AddFarmerPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.Pages.ProfilePage;
import Com.Pages.RegisterPage;
import io.appium.java_client.MobileBy;

public class Testcases extends BaseTest {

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
		LoginPage.clickAndSendMobileNumber(data.get("MobileNum"));
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");

		//		driver.findElement(By.xpath("//android.widget.EditText")).click();
		//		Thread.sleep(1000);
		//		
		//		driver.findElement(By.xpath("//android.widget.EditText")).sendKeys("2655");
		//test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		//Functions.enterDigitsUsingCoordinates(driver);



	}

	@Test(priority = 2)
	public void TC_OtpPageTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_OtpPageTest");
		test=extent.createTest("TC_OtpPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp(data.get("OTP"));
		test.info("send four digit otp in four boxes");
	}

	@Test(priority = 3)
	public void TC_DashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_DashboardTest");
		test=extent.createTest("DashboardTest1");
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(3000);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");
		Thread.sleep(3000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

		//		DashboardPage.clickOnManageFarmerBtn();
		//		test.info("click on manage farmers button");
		//		Thread.sleep(3000);
		//		DashboardPage.clickOnAddFarmerBtn();
		//		test.info("click on Add farmers button");
		//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}

	@Test(priority = 4)
	public void TC_AdvisoryPageTest()
	{
		Map<String, String> data = Functions.getDataFromSheet("TC_AdvisoryPageTest");
		test=extent.createTest("TC_AdvisoryPageTest");
		AdvisoryPage.clickOnAdvisory();
		test.info("click on Advisory button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryPage.clickOnSelectFarmBlock();
		test.info("click on farmblock button");
		Functions.wait(2000);
		WebElement element = driver.findElement(MobileBy.AndroidUIAutomator(
			    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"WtcFarm\"))"));

			// Perform actions on the element
			element.click();
		
		
		//AdvisoryPage.clickOnPalava();  // click on palava1 or wtc office
		test.info("click on farmblock button");
		//AdvisoryPage.clickOnAddButton();
		//		test.info("click on AddButton");		
	}
	@Test(priority = 5)
	public void TC_001()
	{
		test=extent.createTest("TC_001");
		Functions.wait(6000);
		WebElement addButton = driver.findElement(By.xpath("(//android.widget.Button[@index='2'])[1]")); 
		if (addButton.isEnabled()) {
			System.out.println("Add button is enabled.");
		} else {
			System.out.println("Add button is not enabled.");
		}
		boolean ss=addButton.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Add button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 6)
	public void TC_002()
	{
		test=extent.createTest("TC_002");
		Functions.wait(1000);
		WebElement addButton = driver.findElement(By.xpath("(//android.widget.Button[@index='2'])[1]")); 
		Functions.wait(1000);
		if (addButton.isDisplayed()) {
		    System.out.println("The Add button is displayed.");
		} else {
		    System.out.println("The Add button is not displayed.");
		}
		boolean ss1=addButton.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 7)
	public void TC_003()
	{
		test=extent.createTest("TC_003");
		Functions.wait(2000);
		WebElement addButton = driver.findElement(By.xpath("(//android.widget.Button[@index='2'])[1]")); 
		String isClickable = addButton.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Add button is clickable.");
		} else {
			System.out.println("Add button is not clickable.");
		}
		org.testng.Assert.assertEquals(addButton.getAttribute("clickable"), "true", "Add button should be clickable.");
		addButton.click();
		test.info("Add button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 8)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(2000);
		WebElement createRe = driver.findElement(By.xpath("(//android.view.View[@index='0'])[5]")); 
		if (createRe.isDisplayed()) {
		    System.out.println("Create request is displayed.");
		} else {
		    System.out.println("The create request is not displayed.");
		}
		boolean ss1=createRe.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("create request is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		WebElement AudioBtn = driver.findElement(By.xpath("//android.widget.Switch")); 
		String isClickable = AudioBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Audio button is clickable.");
		} else {
			System.out.println("Audio button is not clickable.");
		}
		org.testng.Assert.assertEquals(AudioBtn.getAttribute("clickable"), "true", "Audio button should be clickable.");
		AudioBtn.click();
		test.info("Audio button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 10)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(2000);
		WebElement micBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Click on mic button to record audio.']")); 
		if (micBtn.isDisplayed()) {
		    System.out.println("The mic button is displayed.");
		} else {
		    System.out.println("The mic button is not displayed.");
		}
		boolean ss1=micBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("click on mic button to record audio is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 11)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(2000);
		WebElement micBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Note : Audio file size should be less than 10 MB.']")); 
		if (micBtn.isDisplayed()) {
		    System.out.println("The button is displayed.");
		} else {
		    System.out.println("The button is not displayed.");
		}
		boolean ss1=micBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Audio file size should be less than 10 MB is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 12)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(2000);
		WebElement englishBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='English']")); 
		String isClickable = englishBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Eniglish button is clickable.");
		} else {
			System.out.println("Eniglish button is not clickable.");
		}
		org.testng.Assert.assertEquals(englishBtn.getAttribute("clickable"), "true", "english button should be clickable.");
		englishBtn.click();
		test.info("Eniglish button is clickable");
	}
	
	@Test(priority = 13)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(2000);
		WebElement EnglishBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='English']")); 
		if (EnglishBtn.isDisplayed()) {
		    System.out.println("English button is displayed.");
		} else {
		    System.out.println("English button is not displayed.");
		}
		boolean ss1=EnglishBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("English is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(2000);
		WebElement hindiBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='हिंदी']")); 
		String isClickable = hindiBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("hindi button is clickable.");
		} else {
			System.out.println("hindi button is not clickable.");
		}
		org.testng.Assert.assertEquals(hindiBtn.getAttribute("clickable"), "true", "hindi button should be clickable.");
		hindiBtn.click();
		test.info("hindi button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	
	@Test(priority = 15)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(2000);
		WebElement HindiBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='हिंदी']")); 
		if (HindiBtn.isDisplayed()) {
		    System.out.println("Hindi button is displayed.");
		} else {
		    System.out.println("Hindi button is not displayed.");
		}
		boolean ss1=HindiBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Hindi is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 16)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		WebElement HindiBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='हिंदी']")); 
		HindiBtn.click();
		Functions.wait(2000);
		WebElement marathiBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='मराठी']")); 
		if (marathiBtn.isDisplayed()) {
		    System.out.println("Marathi button is displayed.");
		} else {
		    System.out.println("marathi button is not displayed.");
		}
		boolean ss1=marathiBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Marathi is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 17)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		WebElement marathiBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='मराठी']")); 
		
		String isClickable = marathiBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("marathi button is clickable.");
		} else {
			System.out.println("marathi button is not clickable.");
		}
		org.testng.Assert.assertEquals(marathiBtn.getAttribute("clickable"), "true", "Marathi button should be clickable.");
		marathiBtn.click();
		test.info("Marathi button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		WebElement TextBtn = driver.findElement(By.xpath("//android.widget.Switch")); 
		String isClickable = TextBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Text button is clickable.");
		} else {
			System.out.println("Text button is not clickable.");
		}
		org.testng.Assert.assertEquals(TextBtn.getAttribute("clickable"), "true", "Text button should be clickable.");
		TextBtn.click();
		test.info("Text button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	

	@Test(priority = 19)
	public void TC_CreateAdvisoryPageTest()
	{
		Map<String, String> data = Functions.getDataFromSheet("TC_CreateAdvisoryPageTest");
		test=extent.createTest("TC_CreateAdvisoryPageTest");
		CreateAdvisoryPage.clickOnCamera();
		test.info("click on Camera");	
		CreateAdvisoryPage.clickOnOnlyThisBtn();
		test.info("click on only this button");	
		CreateAdvisoryPage.clickOnCameraBtn();
		test.info("click on Camera icon");
		CreateAdvisoryPage.clickOnDoneBtn();
		test.info("click on done button");	
		Functions.wait(2000);	
		CreateAdvisoryPage.clickOnOnlyThis();
		test.info("click on only this button");	
		CreateAdvisoryPage.clickAndSendRemark("test1");
		test.info("click and send remark");	
		CreateAdvisoryPage.clickOnSelectCrop();
		test.info("click on select crop");	
		CreateAdvisoryPage.clickOnSweetBasil();
		test.info("click on sweet Basil");	
		CreateAdvisoryPage.clickOnCropVariety();
		test.info("click on cropVariety");	
		CreateAdvisoryPage.clickOnDemoBasil();
		test.info("click on DemoBasil");	
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		CreateAdvisoryPage.clickOnSubmitBtn();
//		test.info("click on submit button");
	//	driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")).click();
	}

	@Test(priority = 20)
	public void TC_AdvisoryDetailsPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AdvisoryDetailsPageTest");
		test=extent.createTest("TC_AdvisoryDetailsPageTest");
		Thread.sleep(1000);
		Functions.swipeUpUntilElementVisible(driver);

		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryDetailsPage.clickOnTicketNum();
		test.info("click on Ticket Number button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryDetailsPage.clickOnBackBtn();
		test.info("click on back button");
	}
	@Test(priority = 21)
	public void TC_LogoutPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_LogoutPageTest");
		test=extent.createTest("TC_LogoutPageTest");
		AdvisoryDetailsPage.clickOnMenuBarBtn();
		test.info("click on Menu Bar button");
		AdvisoryDetailsPage.clickOnLogoutBtn();
		test.info("click on logout button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryDetailsPage.clickOnYesBtn();
		test.info("click on Yes button"); 
	}	 

	@Test(priority = 22)
	public void TC_AgroLoginPageTest() throws Exception {
		//Set_Up();
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroLoginPageTest");
		test=extent.createTest("TC_AgroLoginPageTest");
		System.out.println("success");
		Thread.sleep(2000);
		LoginPage.clickOnSkipBtn();
		test.info("click on the skip button");
		LoginPage.clickOnContinueBtn();
		test.info("click on the continue button");
		LoginPage.clickAndSendMobileNumber(data.get("MobileNum"));
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");
	}	 

	@Test(priority = 23)
	public void TC_AgroOTPPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroOTPPageTest");
		test=extent.createTest("TC_AgroOTPPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp(data.get("OTP"));
		test.info("send four digit otp in four boxes");
		//  Dashboard page use here 
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(1000);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");


	}
	
	@Test(priority = 24)
	public void TC_AgroNameTest()
	{
		test=extent.createTest("TC_AgroNameTest");
		WebElement Agro = driver.findElement(By.xpath("	//android.view.View[@content-desc='Welcome Mr. Agro Sharma']")); 
		Functions.wait(2000);
		if (Agro.isDisplayed()) {
		    System.out.println("Agro sharma is displayed.");
		} else {
		    System.out.println("Agro sharma is not displayed.");
		}
		boolean ss1=Agro.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Agro sharma is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	

	@Test(priority = 25)
	public void TC_AgroMenubarPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroMenubarPageTest");
		test=extent.createTest("TC_AgroMenubarPageTest");
		AgroViewAdvisory.clickOnMenuBar();
		test.info("click on menubar");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 26)
	public void TC_AgroViewAdvisoryPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroViewAdvisoryPageTest");
		test=extent.createTest("TC_AgroViewAdvisoryPageTest");
		AgroViewAdvisory.clickOnVieAdvisory();
		test.info("click on view advisory");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroViewAdvisory.clickOnPendingAdvisory();
		test.info("click on pending advisory");

	}

	@Test(priority = 27)
	public void TC_AgroPendingAdvisoryTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroPendingAdvisoryTest");
		test=extent.createTest("TC_AgroPendingAdvisoryTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroPendingAdvisory.clickOnPalavaFarm(); // palava or Wtc farm
		test.info("click on farm");
	}

	@Test(priority = 28)
	public void TC_AgroAdvisoryTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroAdvisoryTest");
		test=extent.createTest("TC_AgroAdvisoryTest");
		Functions.swipeUpUntilElementVisible(driver);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroAdvisoryPage.clickOnRegister();
		test.info("click on Register Ticket number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroAdvisoryPage.clickAndSendRespons("yellow leaves");
		test.info("click and send response");
		AgroAdvisoryPage.clickOnAddBtn();
		test.info("click on Add button ");
		AgroAdvisoryPage.clickOnGallery();
		test.info("click on gallery button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroAdvisoryPage.clickOnImage();
		test.info("click on Image");
		AgroAdvisoryPage.clickOnAddFirst();
		test.info("click on Addfirst button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroAdvisoryPage.clickOnSubmitBtn();
		test.info("click on submit button");
		//AgroAdvisoryPage.clickOnBackBtn();// this is the extra back button
		AgroAdvisoryPage.clickOnBackBtn();
		test.info("click on back button");

		
	}
	@Test(priority = 29)
	public void TC_AgroLogoutPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroLogoutPageTest");
		test=extent.createTest("TC_AgroLogoutPageTest");
		AgroLogoutPage.clickOnMenuBtn();
		test.info("click on menu bar button");
		AgroLogoutPage.clickOnLogout();
		test.info("click on logout");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroLogoutPage.clickOnYesBtn();
		test.info("click on yes button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 30)
	public void Tc_FarmerLoginTest() throws Exception{
		//		Set_Up();
		Map<String, String> data = Functions.getDataFromSheet("Tc_FarmerLoginTest");
		test=extent.createTest("Tc_FarmerLoginTest");
		Thread.sleep(2000);
		LoginPage.clickOnSkipBtn();
		test.info("click on the skip button");
		LoginPage.clickOnContinueBtn();
		test.info("click on the continue button");
		LoginPage.clickAndSendMobileNumber(data.get("MobileNum"));
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");

	}
	@Test(priority = 31)
	public void TC_FarmerOtpPageTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerOtpPageTest");
		test=extent.createTest("TC_FarmerOtpPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp(data.get("OTP"));
		test.info("send four digit otp in four boxes");
	}
	@Test(priority = 32)
	public void TC_FarmerDashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerDashboardTest");
		test=extent.createTest("TC_FarmerDashboardTest");
		Thread.sleep(3000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(1000);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");
		Thread.sleep(3000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}


	@Test(priority =33)
	public void TC_FarmerAdvisoryPageTest()
	{
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerAdvisoryPageTest");
		test=extent.createTest("TC_FarmerAdvisoryPageTest");
		AdvisoryPage.clickOnAdvisory();
		test.info("click on Advisory button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryPage.clickOnSelectFarmBlock();
		test.info("click on farmblock button");
		AdvisoryPage.clickOnPalava(); // palava1 or wtc 
		test.info("click on palava button");
		Functions.wait(5000);		
	}

	@Test(priority = 34)
	public void TC_FarmerAdvisoryDetailsTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerAdvisoryDetailsTest");
		test=extent.createTest("TC_FarmerAdvisoryDetailsTest");
		Thread.sleep(3000);
		Functions.swipeUpUntilElementVisible(driver);

		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryDetailsPage.clickOnReviewedBy(); // click on replaied by agronomiste
		test.info("click on Replied by agronomist button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 35)
	public void TC_FarmerCreateResponseTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerCreateResponseTest");
		test=extent.createTest("TC_FarmerCreateResponseTest");
		CreateResponsePage.clickAndResponseType("problem solve");
		test.info("click and enter response");
		CreateResponsePage.clickOnCreateResponse();
		test.info("click on create response button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		CreateResponsePage.clickOnCloseCom();
		test.info("click on close communication button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		//		CreateResponsePage.clickOnYesBtn();
		//		 test.info("click on yes button");
		//		 test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}



	//@Test(priority = 4)
	public void TC_AddFarmerTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AddFarmerTest");
		test=extent.createTest("TC_AddFarmerTest");
		Thread.sleep(3000);
		AddFarmerPage.clickOnAddFarmerwithoutaddar();
		test.info("click on add farmer without Aadhaar button");
		AddFarmerPage.clickOnProfileBtn();
		test.info("click on profile button");
		AddFarmerPage.clickOnGalleryBtn();
		test.info("click on Gallery button");
		AddFarmerPage.clickOnImageBtn();
		test.info("click on Image");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	/*@Test(priority = 5)
	public void ProfilePageTest() throws Exception {
		test=extent.createTest("ProfilePageTest");
		Thread.sleep(3000);
		ProfilePage.clickOnprofileBtn();
		test.info("click on Profile button");
		ProfilePage.clickOnGalleryBtn();
		test.info("click on Gallery button");
		ProfilePage.clickOnImageBtn();
		test.info("click on Image button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}*/

	//@Test(priority = 6)
	public void TC_RegisterPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_RegisterPageTest");
		test=extent.createTest("TC_RegisterPageTest");
		Thread.sleep(3000);
		RegisterPage.clickOnFPOBtn();

		RegisterPage.clickOnSalutationBtn();
		test.info("click on salutation button");

		RegisterPage.clickAndSendFirstName(data.get("FirstName"));
		test.info("click and send first name");
		RegisterPage.clickAndSendMiddleName(data.get("MiddleName"));
		test.info("click and send middle name");
		RegisterPage.clickAndSendLastName(data.get("LastName"));
		test.info("click and send last name");
		RegisterPage.clickOnRadioFemaleBtn();
		test.info("click on radio female button");
		RegisterPage.clickOnEducationBtn();
		test.info("click on education level button");

		RegisterPage.clickOnCalenderBtn();
		test.info("click on calender button");
		RegisterPage.clickOnEditBtn();
		test.info("click on edit button");
		RegisterPage.clearCurrentDate();
		test.info("clear on current date");
		RegisterPage.SendDate(data.get("Date"));
		test.info("send Date Of Birth");
		RegisterPage.clickOnOkBtn();
		test.info("click on Ok button");
		RegisterPage.clickAndSendStreet1(data.get("Street"));
		test.info("click and send street1");
		RegisterPage.scrollIntoSubmitBtn();
		test.info("Scorll into submit button");
		RegisterPage.clickOnStateBtn();
		test.info("click on state button");
		RegisterPage.clickOnMaharashtraBtn();
		test.info("click on maharashtra");
		RegisterPage.clickOnCityBtn();
		test.info("click on city button");
		RegisterPage.clickOnKalyanBtn();
		test.info("click on kalyan button");
		RegisterPage.clickOnPincodeBtn();
		test.info("click on pincode button");
		RegisterPage.clickOnCodeBtn();
		test.info("click on code");
		RegisterPage.clickAndSendMobile(data.get("MobileNumber"));
		test.info("click and send mobile number");
		RegisterPage.clickAndSendAlternate(data.get("AlternateNum"));
		test.info("click and send alternate number");
		RegisterPage.clickAndSendTotalAcerage(data.get("TotalAcreage"));
		test.info("click and send total acerage");
		//		RegisterPage.clickOnSubmitBtn();
		//		test.info("click on submit button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}






}

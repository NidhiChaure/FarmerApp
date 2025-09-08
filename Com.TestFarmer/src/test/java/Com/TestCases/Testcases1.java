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

public class Testcases1 extends BaseTest {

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
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("1946"); //data.get("OTP")
		test.info("send four digit otp in four boxes");
	}

	@Test(priority = 3)
	public void TC_DashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_DashboardTest");
		test=extent.createTest("DashboardTest1");
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(500);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");
		Thread.sleep(3000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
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
//		WebElement element = driver.findElement(MobileBy.AndroidUIAutomator(
//		    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"WtcFarm\"))"));
//		element.click();
		
		AdvisoryPage.clickOnPalava();  // click on palava1 or wtc office
		test.info("click on farmblock button");
		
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
		Functions.wait(2000);
		CreateAdvisoryPage.clickOnSubmitBtn();
		test.info("click on submit button");
		Functions.wait(500);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
		WebElement AddImage = driver.findElement(By.xpath("//android.view.View[@content-desc='Please add atleast one image']")); 
		test.info("Please add atleast one image is displayed");
		if (AddImage.isDisplayed()) {
		    System.out.println("Please add atleast one image is displayed.");
		} else {
		    System.out.println("Please add atleast one image is not displayed.");
		}
		Functions.wait(500);
		String actual = AddImage.getAttribute("content-desc");
		
		String expected="Please add atleast one image";
		org.testng.Assert.assertEquals(actual, expected);
		
		
	}
	@Test(priority = 10)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		WebElement response = driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter response']")); 
		test.info("Please enter response is displayed");
		if (response.isDisplayed()) {
		    System.out.println("Please enter response is displayed.");
		} else {
		    System.out.println("Please enter response is not displayed.");
		}
		String actual = response.getAttribute("content-desc");
		String expected="Please enter response";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		WebElement crop = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select crop']")); 
		test.info("Please select crop is displayed");
		if (crop.isDisplayed()) {
		    System.out.println("Please select crop is displayed.");
		} else {
		    System.out.println("Please select crop is not displayed.");
		}
		String actual = crop.getAttribute("content-desc");
		String expected="Please select crop";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		WebElement cropvariety = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select crop variety']")); 
		test.info("Please select crop variety is displayed");
		if (cropvariety.isDisplayed()) {
		    System.out.println("Please select crop variety is displayed.");
		} else {
		    System.out.println("Please select crop variety is not displayed.");
		}
		String actual = cropvariety.getAttribute("content-desc");
		String expected="Please select crop variety";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 13)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		WebElement noteImage = driver.findElement(By.xpath("//android.view.View[@content-desc='Note : Image file size should be less than 10 MB. You can select maximum of 3 images.']")); 
		test.info("Note : Image file size should be less than 10 MB. You can select maximum of 3 images. is displayed");
		
		if (noteImage.isDisplayed()) {
		    System.out.println("Note : Image file size should be less than 10 MB. You can select maximum of 3 images. is displayed.");
		} else {
		    System.out.println(" is not displayed.");
		}
		String actual = noteImage.getAttribute("content-desc");
		String expected="Note : Image file size should be less than 10 MB. You can select maximum of 3 images.";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}	
	
	@Test(priority = 14)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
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
	
	@Test(priority = 15)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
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
	
	@Test(priority = 16)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(2000);
		WebElement micBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Note : Audio file size should be less than 10 MB.']")); 
		if (micBtn.isDisplayed()) {
		    System.out.println("Audio file size should be less than 10 MB is displayed.");
		} else {
		    System.out.println("Audio file size should be less than 10 MB is not displayed.");
		}
		boolean ss1=micBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Audio file size should be less than 10 MB is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 17)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(4000);
		WebElement micButton = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Click on mic button to record audio.']")); 
		if (micButton.isEnabled()) {
			System.out.println("mic button is enabled.");
		} else {
			System.out.println("mic button is not enabled.");
		}
		boolean ss=micButton.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("micButton button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 18)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(2000);
		WebElement clickOnMic = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Click on mic button to record audio.']")); 
		String isClickable = clickOnMic.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("mic button is clickable.");
		} else {
			System.out.println("mic button is not clickable.");
		}
		org.testng.Assert.assertEquals(clickOnMic.getAttribute("clickable"), "true", "Mic button should be clickable.");
		clickOnMic.click();
		test.info("Mic button is clickable");
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@text='Only this time']")).click();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 19)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(1000);
		WebElement stopBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Click on stop button to stop recording.']")); 
		if (stopBtn.isDisplayed()) {
		    System.out.println("Click on stop button to stop recording. is displayed.");
		} else {
		    System.out.println("Click on stop button to stop recording. is not displayed.");
		}
		boolean ss1=stopBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Click on stop button to stop recording. is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 20)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(1000);
		WebElement clickOnstopBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Click on stop button to stop recording.']")); 
		String isClickable = clickOnstopBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Click on stop button to stop recording. is clickable.");
		} else {
			System.out.println("Click on stop button to stop recording. is not clickable.");
		}
		org.testng.Assert.assertEquals(clickOnstopBtn.getAttribute("clickable"), "true", "Click on stop button to stop recording. should be clickable.");
		clickOnstopBtn.click();
		test.info("Click on stop button to stop recording.is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 21)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(1000);
		WebElement playBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Play recording']")); 
		if (playBtn.isDisplayed()) {
		    System.out.println("Play recording text is displayed.");
		} else {
		    System.out.println("Play recording text is not displayed.");
		}
		boolean ss1=playBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Play recording text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 22)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(1000);
		WebElement DelButton = driver.findElement(By.xpath("//android.widget.Button[@index='13']")); // play green button xpath
		if (DelButton.isEnabled()) {
			System.out.println("Delete button is enabled.");
		} else {
			System.out.println("Delete button is not enabled.");
		}
		boolean ss=DelButton.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Delete button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 23)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(1000);
		WebElement DelBtn = driver.findElement(By.xpath("//android.widget.Button[@index='13']")); 
		if (DelBtn.isDisplayed()) {
		    System.out.println("Delete button is displayed.");
		} else {
		    System.out.println("Delete button is not displayed.");
		}
		boolean ss1=DelBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Delete button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 24)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(1000);
		WebElement DeleteBtn = driver.findElement(By.xpath("//android.widget.Button[@index='13']")); 
		String isClickable = DeleteBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Delete button is clickable.");
		} else {
			System.out.println("Delete button  is not clickable.");
		}
		org.testng.Assert.assertEquals(DeleteBtn.getAttribute("clickable"), "true", "Delete button should be clickable.");
		Functions.wait(500);
		DeleteBtn.click();
		test.info("Delete button  is clickable");
		Functions.wait(1000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 25)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(2000);
		WebElement englishBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='English']")); 
		String isClickable = englishBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("English button is clickable.");
		} else {
			System.out.println("English button is not clickable.");
		}
		org.testng.Assert.assertEquals(englishBtn.getAttribute("clickable"), "true", "english button should be clickable.");
		englishBtn.click();
		test.info("English button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	
	@Test(priority = 26)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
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
	@Test(priority = 27)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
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
	
	
	@Test(priority = 28)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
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
	
	@Test(priority = 29)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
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
	
	@Test(priority = 30)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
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
	@Test(priority = 31)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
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
	

	@Test(priority = 32)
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
		Functions.wait(3000);
		CreateAdvisoryPage.clickOnDoneBtn();
		test.info("click on done button");	
		Functions.wait(5000);	
		CreateAdvisoryPage.clickOnOnlyThis();
		test.info("click on only this button");	
		Functions.wait(4000);
		CreateAdvisoryPage.clickAndSendRemark("poor crop yield");
		test.info("click and send remark");	
		Functions.wait(1000);
		CreateAdvisoryPage.clickOnSelectCrop();
		test.info("click on select crop");
		Functions.wait(1000);
		CreateAdvisoryPage.clickOnSweetBasil();
		test.info("click on sweet Basil");	
		Functions.wait(1000);
		CreateAdvisoryPage.clickOnCropVariety();
		test.info("click on cropVariety");	
		Functions.wait(1000);
		CreateAdvisoryPage.clickOnDemoBasil();
		test.info("click on DemoBasil");	
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		CreateAdvisoryPage.clickOnSubmitBtn();
		test.info("click on submit button");
		//driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")).click();// this is extra back button
	}

	@Test(priority = 33)
	public void TC_AdvisoryDetailsPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AdvisoryDetailsPageTest");
		test=extent.createTest("TC_AdvisoryDetailsPageTest");
		Thread.sleep(10000);
		Functions.swipeUpUntilElementVisible(driver);

		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		//scroll added
		Functions.scrollUpElement("//android.widget.ImageView[contains(@content-desc,'Registered')]");
		Functions.wait(3000);
		AdvisoryDetailsPage.clickOnTicketNum();
		test.info("click on Ticket Number button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(4000);
		AdvisoryDetailsPage.clickOnBackBtn();
		test.info("click on back button");
	}
	@Test(priority = 34)
	public void TC_LogoutPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_LogoutPageTest");
		test=extent.createTest("TC_LogoutPageTest");
		Functions.wait(1000);
		AdvisoryDetailsPage.clickOnMenuBarBtn();
		test.info("click on Menu Bar button");
		Functions.wait(1000);
		AdvisoryDetailsPage.clickOnLogoutBtn();
		test.info("click on logout button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
		AdvisoryDetailsPage.clickOnYesBtn();
		test.info("click on Yes button"); 
	}	 

	@Test(priority = 35)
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

	@Test(priority = 36)
	public void TC_AgroOTPPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroOTPPageTest");
		test=extent.createTest("TC_AgroOTPPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp(data.get("OTP"));
		test.info("send four digit otp in four boxes");
		//  Dashboard page use here 
//		Thread.sleep(2000);
//		DashboardPage.clickOnAllowBtn();
//		test.info("click on Allow button");
//		Thread.sleep(1000);
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");

	}
	
	@Test(priority = 37)
	public void TC_AgroNameTest()
	{
		test=extent.createTest("TC_AgroNameTest");
		Functions.wait(5000);
		WebElement Agro = driver.findElement(By.xpath("//android.view.View[@content-desc='Welcome Mr. Agro Sharma']")); 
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
	

	@Test(priority = 38)
	public void TC_AgroMenubarPageTest() throws Exception {
		test=extent.createTest("TC_AgroMenubarPageTest");
		Functions.wait(2000);
		AgroViewAdvisory.clickOnMenuBar();
		test.info("click on menubar");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 39)
	public void TC_AgroViewAdvisoryPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroViewAdvisoryPageTest");
		test=extent.createTest("TC_AgroViewAdvisoryPageTest");
		Functions.wait(1000);
		AgroViewAdvisory.clickOnVieAdvisory();
		test.info("click on view advisory");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
		AgroViewAdvisory.clickOnPendingAdvisory();
		test.info("click on pending advisory");

	}

	@Test(priority = 40)
	public void TC_AgroPendingAdvisoryTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroPendingAdvisoryTest");
		test=extent.createTest("TC_AgroPendingAdvisoryTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
		AgroPendingAdvisory.clickOnPalavaFarm(); // palava or Wtc farm
		test.info("click on farm");
	}

	@Test(priority = 41)
	public void TC_AgroAdvisoryTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroAdvisoryTest");
		test=extent.createTest("TC_AgroAdvisoryTest");
		Functions.wait(2000);
		Functions.swipeUpUntilElementVisible(driver);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.ImageView[contains(@content-desc,'Registered')]");
		Functions.wait(2000);
		AgroAdvisoryPage.clickOnRegister();
		test.info("click on Register Ticket number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(3000);
		AgroAdvisoryPage.clickAndSendRespons("need to soil management");
		test.info("click and send response");
		Functions.wait(2000);
		AgroAdvisoryPage.clickOnAddBtn();
		test.info("click on Add button ");
		Functions.wait(2000);
		AgroAdvisoryPage.clickOnGallery();
		test.info("click on gallery button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		AgroAdvisoryPage.clickOnImage();
		test.info("click on Image");
		Functions.wait(2000);
		AgroAdvisoryPage.clickOnAddFirst();
		test.info("click on Addfirst button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		AgroAdvisoryPage.clickOnSubmitBtn();
		test.info("click on submit button");
		//AgroAdvisoryPage.clickOnBackBtn();// this is the extra back button
		Functions.wait(5000);
		AgroAdvisoryPage.clickOnBackBtn();
		test.info("click on back button");

		
	}
	@Test(priority = 42)
	public void TC_AgroLogoutPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroLogoutPageTest");
		test=extent.createTest("TC_AgroLogoutPageTest");
		Functions.wait(2000);
		AgroLogoutPage.clickOnMenuBtn();
		test.info("click on menu bar button");
		Functions.wait(2000);
		AgroLogoutPage.clickOnLogout();
		test.info("click on logout");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AgroLogoutPage.clickOnYesBtn();
		Functions.wait(2000);
		test.info("click on yes button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 43)
	public void Tc_FarmerLoginTest() throws Exception{
		//Set_Up();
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
	@Test(priority = 44)
	public void TC_FarmerOtpPageTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerOtpPageTest");
		test=extent.createTest("TC_FarmerOtpPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp(data.get("OTP"));
		test.info("send four digit otp in four boxes");
	}
	@Test(priority = 45)
	public void TC_FarmerDashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerDashboardTest");
		test=extent.createTest("TC_FarmerDashboardTest");
		Thread.sleep(3000);
//		DashboardPage.clickOnAllowBtn();
//		test.info("click on Allow button");
//		Thread.sleep(1000);
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");
//		Thread.sleep(3000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}


	@Test(priority =46)
	public void TC_FarmerAdvisoryPageTest()
	{
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerAdvisoryPageTest");
		test=extent.createTest("TC_FarmerAdvisoryPageTest");
		Functions.wait(1000);
		AdvisoryPage.clickOnAdvisory();
		test.info("click on Advisory button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(4000);
		AdvisoryPage.clickOnSelectFarmBlock();
		test.info("click on farmblock button");
		Functions.wait(2000);
		WebElement element = driver.findElement(MobileBy.AndroidUIAutomator(
		    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"WtcFarm\"))"));
		 //Perform actions on the element
		element.click();
		//AdvisoryPage.clickOnPalava(); // palava1 or wtc 
		test.info("click on farmblock button");
		Functions.wait(5000);		
	}

	@Test(priority = 47)
	public void TC_FarmerAdvisoryDetailsTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerAdvisoryDetailsTest");
		test=extent.createTest("TC_FarmerAdvisoryDetailsTest");
		Functions.wait(3000);
		Functions.swipeUpUntilElementVisible(driver);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(3000);
		Functions.scrollUpElement("//android.widget.ImageView[contains(@content-desc,'Replied By Agronomist')]");
		Functions.wait(3000);
		AdvisoryDetailsPage.clickOnReviewedBy(); // click on replaied by agronomiste
		test.info("click on Replied by agronomist button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		CreateResponsePage.clickOnCreateResponse();
		test.info("click on create response button");
		Functions.wait(2000);
		
	}
	@Test(priority = 48)
	public void TC_FarmerCreateResponsePage()
	{
		test=extent.createTest("TC_FarmerCreateResponsePage");
		Functions.wait(3000);
		WebElement response = driver.findElement(By.xpath("//android.view.View[@content-desc='Create Response']")); 
		if (response.isDisplayed()) {
		    System.out.println("create response is displayed.");
		} else {
		    System.out.println("create response is not displayed.");
		}
		boolean ss1=response.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("create response is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 49)
	public void TC_FarmerAudioButtonTest()
	{
		test=extent.createTest("TC_FarmerAudioButtonTest");
		Functions.wait(3000);
		WebElement audioBtn = driver.findElement(By.xpath("//android.widget.Switch")); 
		if (audioBtn.isDisplayed()) {
		    System.out.println("Audio button is displayed.");
		} else {
		    System.out.println("Audio Button is not displayed.");
		}
		boolean ss1=audioBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Audio Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 50)
	public void TC_FarmerAudioBtnTest1() throws Exception {
		Functions.wait(2000);
		test=extent.createTest("TC_FarmerAudioBtnTest1");
		WebElement audioBtn = driver.findElement(By.xpath("//android.widget.Switch")); 
		String isClickable = audioBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Audio Button is clickable.");
		} else {
			System.out.println("Audio Button is not clickable.");
		}
		org.testng.Assert.assertEquals(audioBtn.getAttribute("clickable"), "true", "Audio Button should be clickable.");
		audioBtn.click();
		test.info("Audio Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		audioBtn.click();
	}
	
	
	@Test(priority = 51)
	public void TC_FarmerSendBackTest() throws Exception {
		Functions.wait(2000);
		test=extent.createTest("TC_FarmerSendBackTest");
		WebElement sendBack = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Send Back']")); 
		if (sendBack.isEnabled()) {
			System.out.println("Send Back button is enabled.");
		} else {
			System.out.println("Send Back button is not enabled.");
		}
		boolean ss=sendBack.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("send back button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 52)
	public void TC_FarmerSendBackTest1() throws Exception {
		Functions.wait(2000);
		test=extent.createTest("TC_FarmerSendBackTest1");
		WebElement sendBack = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Send Back']")); 
		String isClickable = sendBack.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Send Back button is clickable.");
		} else {
			System.out.println("Send back button is not clickable.");
		}
		org.testng.Assert.assertEquals(sendBack.getAttribute("clickable"), "true", "send back button should be clickable.");
		sendBack.click();
		test.info("Send Back button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 53)
	public void TC_FarmerResponseTest()
	{
		test=extent.createTest("TC_FarmerResponseTest");
		Functions.wait(5000);
		WebElement response = driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter response']")); 
		if (response.isDisplayed()) {
		    System.out.println("Please enter response is displayed.");
		} else {
		    System.out.println("Please enter response is not displayed.");
		}
		boolean ss1=response.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please enter response is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 54)
	public void TC_FarmerCreateResponseTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerCreateResponseTest");
		test=extent.createTest("TC_FarmerCreateResponseTest");
		Functions.wait(2000);
		CreateResponsePage.clickAndResponseType("problem solve");
		test.info("click and enter response");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	
	@Test(priority = 55)
	public void TC_FarmerCloseComunicationTest() throws Exception {
		test=extent.createTest("TC_FarmerCloseComunicationTest");
		Functions.wait(2000);
		CreateResponsePage.clickOnCloseCom();
		test.info("click on close communication button");
		Functions.wait(2000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		CreateResponsePage.clickOnYesBtn();
		Functions.wait(2000);
		test.info("click on yes button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	    Functions.wait(4000);
		 //back button
		AgroAdvisoryPage.clickOnBackBtn();
		test.info("click on back button");
	}
	
	@Test(priority = 56)
	public void Tc_FarmerLogout()
	{
		test=extent.createTest("Tc_FarmerLogout");
		AdvisoryDetailsPage.clickOnMenuBarBtn();
		test.info("click on Menu Bar button");
		AdvisoryDetailsPage.clickOnLogoutBtn();
		test.info("click on logout button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		AdvisoryDetailsPage.clickOnYesBtn();
		test.info("click on Yes button"); 	
	}


}

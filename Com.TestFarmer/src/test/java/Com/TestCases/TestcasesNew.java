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

import Com.AdvisoryPages.AditonalAdvisoryPage;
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

public class TestcasesNew extends BaseTest {

	@Test(priority = 1)
	public void TC_LoginTest() throws Exception {

		Set_Up();
		Map<String, String> data = Functions.getDataFromSheet("TC_LoginTest");
		test=extent.createTest("TC_LoginTest");
		System.out.println("success");
		Thread.sleep(2000);
		LoginPage.clickOnSkipBtn();
		test.info("click on the skip button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
	}
	
	@Test(priority = 2)
	public void TC_001() throws Exception {
		test=extent.createTest("TC_001");
		Functions.wait(2000);
		WebElement ContineuBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")); 
		Functions.wait(500);
		if (ContineuBtn.isDisplayed()) {
		    System.out.println("Continue Button is displayed.");
		} else {
		    System.out.println("Continue Button is not displayed.");
		}
		boolean ss1=ContineuBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Continue Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 3)
	public void TC_002()
	{
		test=extent.createTest("TC_002");
		Functions.wait(1000);
		WebElement ContineuBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")); 
		if (ContineuBtn.isEnabled()) {
			System.out.println("Continue Button is enabled.");
		} else {
			System.out.println("Continue Button is not enabled.");
		}
		boolean ss=ContineuBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Continue Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 4)
	public void TC_003()
	{
		test=extent.createTest("TC_003");
		Functions.wait(1000);
		LoginPage.clickOnContinueBtn();
		test.info("click on the continue button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 5)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(1000);
		LoginPage.clickAndSendMobileNumber("9890792979"); //data.get("MobileNum")
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 6)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(1000);
		WebElement ProceedBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='PROCEED']")); 
		if (ProceedBtn.isEnabled()) {
			System.out.println("Proceed Button is enabled.");
		} else {
			System.out.println("Proceed Button is not enabled.");
		}
		boolean ss=ProceedBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Proceed Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 7)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(1000);
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 8)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(1000);
		WebElement OTPBox = driver.findElement(By.xpath("//android.widget.EditText")); 
		if (OTPBox.isEnabled()) {
			System.out.println("OTP Box is enabled.");
		} else {
			System.out.println("OTP Box is not enabled.");
		}
		boolean ss=OTPBox.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("OTP Box is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(1000);
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 10)
	public void TC_OtpPageTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_OtpPageTest");
		test=extent.createTest("TC_OtpPageTest");
		OTPPage.sendOtp("1946"); //data.get("OTP")
		test.info("send four digit otp in four boxes");
	}

	@Test(priority = 11)
	public void TC_DashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_DashboardTest");
		test=extent.createTest("DashboardTest1");
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(500);
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");
	}
	@Test(priority = 12)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(1000);
		WebElement humburgerMenu = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Open navigation menu']")); 
		if (humburgerMenu.isEnabled()) {
			System.out.println("humburger Menu Button is enabled.");
		} else {
			System.out.println("humburger Menu Button is not enabled.");
		}
		boolean ss=humburgerMenu.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("humburger Menu Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 13)
	public void TC_010() throws Exception {
		test=extent.createTest("TC_010");
		Thread.sleep(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void TC_011() throws Exception {
		test=extent.createTest("TC_014");
		Functions.wait(2000);
		WebElement Advisory = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Advisory']")); 
		Functions.wait(500);
		if (Advisory.isDisplayed()) {
		    System.out.println("Advisory is displayed.");
		} else {
		    System.out.println("Advisory is not displayed.");
		}
		boolean ss1=Advisory.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Advisory is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 15)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(1000);
		WebElement Advisory = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Advisory']")); 
		if (Advisory.isEnabled()) {
			System.out.println("Advisory is enabled.");
		} else {
			System.out.println("Advisory is not enabled.");
		}
		boolean ss=Advisory.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Advisory is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 16)
	public void TC_AdvisoryPageTest()
	{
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
	
	
	/*@Test(priority = 5)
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
	public void Test()
	{
		test=extent.createTest("Test");
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='Submit']");
		System.out.println("Scroll till the submit button");
		test.info("Scroll submit button");
		Functions.wait(2000);
		CreateAdvisoryPage.clickOnSubmitBtn();
		test.info("click on submit button");
	}
	@Test(priority = 10)
	public void Test1()
	{
		test=extent.createTest("Test1");
		Functions.wait(2000);
		WebElement element = driver.findElement(MobileBy.AndroidUIAutomator(
			    "new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList().scrollIntoView(new UiSelector().description(\"Please select crop\"))"));
	     test.info("scroll Up Please select crop");
	}
	@Test(priority = 11)
	public void Test2()
	{
		test=extent.createTest("Test2");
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
	public void Test3()
	{
		test=extent.createTest("Test3");
		WebElement cropVariety = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select crop variety']")); 
		test.info("Please select crop variety is displayed");
		if (cropVariety.isDisplayed()) {
		    System.out.println("Please select crop variety is displayed.");
		} else {
		    System.out.println("Please select crop variety is not displayed.");
		}
		String actual = cropVariety.getAttribute("content-desc");
		String expected="Please select crop variety";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 13)
	public void Test4()
	{
		test=extent.createTest("Test4");
		WebElement cropStage = driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter Crop Stage']")); 
		test.info("Please enter Crop Stage is displayed");
		if (cropStage.isDisplayed()) {
		    System.out.println("Please enter Crop Stage is displayed.");
		} else {
		    System.out.println("Please enter Crop Stage is not displayed.");
		}
		String actual = cropStage.getAttribute("content-desc");
		String expected="Please enter Crop Stage";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void Test5()
	{
		test=extent.createTest("Test5");
		WebElement Date = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select date ']")); 
		test.info("Please select date  is displayed");
		if (Date.isDisplayed()) {
		    System.out.println("Please select date is displayed.");
		} else {
		    System.out.println("Please select date  is not displayed.");
		}
		String actual = Date.getAttribute("content-desc");
		String expected="Please select date ";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 15)
	public void Test6()
	{
		test=extent.createTest("Test6");
		WebElement RadioOption = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select an option']")); 
		test.info(" Please select an option is displayed");
		if (RadioOption.isDisplayed()) {
		    System.out.println("Please select an option is displayed.");
		} else {
		    System.out.println("Please select an option is not displayed.");
		}
		String actual = RadioOption.getAttribute("content-desc");
		String expected="Please select an option";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 16)
	public void Test7()
	{
		test=extent.createTest("Test7");
		WebElement plantHeight = driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter Average Plant Height']")); 
		test.info("Please enter Average Plant Height is displayed");
		if (plantHeight.isDisplayed()) {
		    System.out.println("Please enter Average Plant Height is displayed.");
		} else {
		    System.out.println("Please enter Average Plant Height is not displayed.");
		}
		String actual = plantHeight.getAttribute("content-desc");
		String expected="Please enter Average Plant Height";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 17)
	public void Test8()
	{
		test=extent.createTest("Test8");
		Functions.wait(2000);
		WebElement crop1 = driver.findElement(By.xpath("(//android.widget.Button[contains(@content-desc,'Select Crop')])[1]")); 
		String isClickable = crop1.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println(" select crop is clickable.");
		} else {
			System.out.println("Select crop is not clickable.");
		}
		org.testng.Assert.assertEquals(crop1.getAttribute("clickable"), "true", "Select crop should be clickable.");
		crop1.click();
		test.info("Select crop is clickable");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void Test9()
	{
		test=extent.createTest("Test9");
		Functions.wait(2000);
		WebElement Grapes1 = driver.findElement(By.xpath("//android.view.View[@content-desc='Grapes']"));
		//AditonalAdvisoryPage.clickOnGrapes();
		String isClickable = Grapes1.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Grapes is clickable.");
		} else {
			System.out.println("Grapes is not clickable.");
		}
		org.testng.Assert.assertEquals(Grapes1.getAttribute("clickable"), "true", "Grapes should be clickable.");
		Grapes1.click();
		test.info("Grapes is clickable");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 19)
	public void Test10()
	{
		test=extent.createTest("Test10");
		Functions.wait(2000);
		WebElement cropVariety = driver.findElement(By.xpath("//android.widget.Button[contains(@content-desc,'Select Crop Variety')]"));
		String isClickable = cropVariety.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("select crop variety is clickable.");
		} else {
			System.out.println("select crop variety is not clickable.");
		}
		org.testng.Assert.assertEquals(cropVariety.getAttribute("clickable"), "true", "Grapes should be clickable.");
		cropVariety.click();
		test.info("select crop variety is clickable");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 20)
	public void Test11()
	{
		test=extent.createTest("Test11");
		Functions.wait(2000);
		WebElement blackGrapes = driver.findElement(By.xpath("//android.view.View[@content-desc='Black Grapes']"));
		String isClickable = blackGrapes.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Black Grapes is clickable.");
		} else {
			System.out.println("Black Grapes is not clickable.");
		}
		org.testng.Assert.assertEquals(blackGrapes.getAttribute("clickable"), "true", "Black Grapes should be clickable.");
		blackGrapes.click();
		test.info("Grapes is clickable");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 21)
	public void Test12()
	{
		test=extent.createTest("Test12");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickOnCropStage();
		test.info("click on the crop stage");
		AditonalAdvisoryPage.sendCropStage("good");
		test.info("Enter crop stage");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 22)
	public void Test13()
	{
		test=extent.createTest("Test13");
		Functions.wait(2000);
		AditonalAdvisoryPage.sendPlantationDate("02/5/2025");
		test.info("Enter plantation Date");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 23)
	public void Test14()
	{
		test=extent.createTest("Test14");
		Functions.wait(2000);
		WebElement okBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']"));
		String isClickable = okBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok Button is clickable.");
		} else {
			System.out.println("Ok button is not clickable.");
		}
		org.testng.Assert.assertEquals(okBtn.getAttribute("clickable"), "true", "OK button should be clickable.");
		okBtn.click();
		test.info("Ok button is clickable");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 24)
	public void Test15()
	{
		test=extent.createTest("Test15");
		Functions.wait(2000);
		AditonalAdvisoryPage.sendPlantationDistance("2");
		test.info("Enter plant Distances");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 25)
	public void Test16()
	{
		test=extent.createTest("Test16");
		Functions.wait(2000);
		AditonalAdvisoryPage.sendNumOfAcre("3.4");
		test.info("Enter Number of Plant/Acre");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 26)
	public void Test17()
	{
		test=extent.createTest("Test17");
		Functions.wait(2000);
		WebElement RadioBtn = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.RadioButton[2]"));
		String isClickable = RadioBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Radio Button is clickable.");
		} else {
			System.out.println("Radio button is not clickable.");
		}
		org.testng.Assert.assertEquals(RadioBtn.getAttribute("clickable"), "true", "Radio button should be clickable.");
		RadioBtn.click();
		test.info("Radio button is clickable");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 27)
	public void Test18()
	{
		test=extent.createTest("Test18");
		Functions.wait(2000);
		AditonalAdvisoryPage.sendAvrageheight("135 feet");
		test.info("Enter Average Plant Height");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 28)
	public void Test19()
	{
		test=extent.createTest("Test19");
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='Stress Level']");
		System.out.println("Scroll till the Selected Disease");
		test.info("Scroll selected Disease");
		Functions.wait(2000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void Test20()
	{
		test=extent.createTest("Test20");
		WebElement plantHeight = driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter Average Plant Diameter']")); 
		test.info("Please enter Average Plant Diameter is displayed");
		if (plantHeight.isDisplayed()) {
		    System.out.println("Please enter Average Plant Diameter is displayed.");
		} else {
		    System.out.println("Please enter Average Plant Diameter is not displayed.");
		}
		String actual = plantHeight.getAttribute("content-desc");
		String expected="Please enter Average Plant Diameter";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 30)
	public void Test21()
	{
		test=extent.createTest("Test21");
		WebElement plantHeight = driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter No. of Fruits or Flowers/Plant']")); 
		test.info("Please enter No. of Fruits or Flowers/Plant is displayed");
		if (plantHeight.isDisplayed()) {
		    System.out.println("Please enter No. of Fruits or Flowers/Plant is displayed.");
		} else {
		    System.out.println("Please enter No. of Fruits or Flowers/Plantis not displayed.");
		}
		String actual = plantHeight.getAttribute("content-desc");
		String expected="Please enter No. of Fruits or Flowers/Plant";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 31)
	public void Test22()
	{
		test=extent.createTest("Test22");
		WebElement plantHeight = driver.findElement(By.xpath("(//android.view.View[@content-desc='Please select an option'])[1]")); 
		test.info("Please select an option is displayed");
		if (plantHeight.isDisplayed()) {
		    System.out.println("Please select an option is displayed.");
		} else {
		    System.out.println("Please select an option is not displayed.");
		}
		String actual = plantHeight.getAttribute("content-desc");
		String expected="Please select an option";
		org.testng.Assert.assertEquals(actual, expected);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 32)
	public void Test23()
	{
		test=extent.createTest("Test23");
		Functions.wait(1000);
		AditonalAdvisoryPage.sendPlantDiameter("3");
		test.info("Enter Plant diameter");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 33)
	public void Test24()
	{
		test=extent.createTest("Test24");
		Functions.wait(1000);
		AditonalAdvisoryPage.sendFruitsAndFlower("5");
		test.info("Enter Number of Fruits Or Flower/Plant");
		Functions.wait(3000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 34)
	public void Test25()
	{
		test=extent.createTest("Test25");
		Functions.wait(1000);
		AditonalAdvisoryPage.clickOnColorOfLeaves();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 35)
	public void Test26()
	{
		test=extent.createTest("Test26");
		Functions.wait(1000);
		AditonalAdvisoryPage.clickOnStressCondition();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 36)
	public void Test27()
	{
		test=extent.createTest("Test27");
		AditonalAdvisoryPage.clickOnStreslevel();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 37)
	public void Test28()
	{
		test=extent.createTest("Test28");
		Functions.wait(2000);
		Functions.scrollUpElement("//android.view.View[@content-desc='Please enter Over All Plant Health']");
		System.out.println("Scroll till the Please enter Over All Plant Health text");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 38)
	public void Test29()
	{
		test=extent.createTest("Test29");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickAndSendDiseaseName("Fever");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 39)
	public void Test30()
	{
		test=extent.createTest("Test30");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickOnLevel1();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =40)
	public void Test31()
	{
		test=extent.createTest("Test31");
		Functions.wait(1000);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[5]")); 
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
	@Test(priority = 41)
	public void Test32()
	{
		test=extent.createTest("Test32");
		Functions.wait(6000);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[5]")); 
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
	
	@Test(priority =42)
	public void Test33()
	{
		test=extent.createTest("Test33");
		Functions.wait(2000);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[5]")); 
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
	@Test(priority =43)
	public void Test34()
	{
		test=extent.createTest("Test34");
		Functions.wait(1000);
		WebElement deleteButton = driver.findElement(By.xpath("(//android.widget.Button[@index='0'])[3]")); 
		Functions.wait(1000);
		if (deleteButton.isDisplayed()) {
		    System.out.println("The Delete button is displayed.");
		} else {
		    System.out.println("The Delete button is not displayed.");
		}
		boolean ss1=deleteButton.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Delete button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 44)
	public void Test35()
	{
		test=extent.createTest("Test35");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickAndSendPestName("whitfly");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 45)
	public void Test36()
	{
		test=extent.createTest("Test36");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickOnLevel2();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =46)
	public void Test37()
	{
		test=extent.createTest("Test37");
		Functions.wait(1000);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[7]")); 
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
	@Test(priority = 47)
	public void Test38()
	{
		test=extent.createTest("Test38");
		Functions.wait(6000);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[7]")); 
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
	
	@Test(priority =48)
	public void Test39()
	{
		test=extent.createTest("Test39");
		Functions.wait(2000);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[7]")); 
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
	@Test(priority =49)
	public void Test40()
	{
		test=extent.createTest("Test40");
		Functions.wait(1000);
		WebElement deleteButton = driver.findElement(By.xpath("(//android.widget.Button[@index='0'])[4]")); 
		Functions.wait(1000);
		if (deleteButton.isDisplayed()) {
		    System.out.println("The Delete button is displayed.");
		} else {
		    System.out.println("The Delete button is not displayed.");
		}
		boolean ss1=deleteButton.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Delete button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 50)
	public void Test41()
	{
		test=extent.createTest("Test41");
		Functions.wait(6000);
		WebElement deleteButton = driver.findElement(By.xpath("(//android.widget.Button[@index='0'])[4]")); 
		if (deleteButton.isEnabled()) {
			System.out.println("Delete button is enabled.");
		} else {
			System.out.println("Delete button is not enabled.");
		}
		boolean ss=deleteButton.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Delete button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 51)
	public void Test42()
	{
		test=extent.createTest("Test42");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickAndSendFruitQuality("3");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 52)
	public void Test43()
	{
		test=extent.createTest("Test43");
		Functions.wait(2000);
		AditonalAdvisoryPage.clickAndSendOverAllPlantHealth("1");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 53)
	public void Test44()
	{
		test=extent.createTest("Test44");
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='Submit']");
		System.out.println("Scroll till the Submit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 54)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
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
	
	@Test(priority = 55)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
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
	// scroll again submit button
	@Test(priority = 56)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='Submit']");
		System.out.println("Scroll till the Submit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =57)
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
	
	@Test(priority = 58)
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
	
	@Test(priority = 59)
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
	
	@Test(priority = 60)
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
	@Test(priority = 61)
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
	@Test(priority = 62)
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
	
	@Test(priority = 63)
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
	
	@Test(priority = 64)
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
	@Test(priority = 65)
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
	
	@Test(priority = 66)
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
	
	@Test(priority = 67)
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

	@Test(priority = 68)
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
	@Test(priority = 69)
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
	
	
	@Test(priority = 70)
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
	
	@Test(priority = 71)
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
	
	@Test(priority = 72)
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
	@Test(priority = 73)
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
	

	@Test(priority = 74)
	public void TC_CreateAdvisoryPageTest()
	{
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
		Functions.wait(5000);
		CreateAdvisoryPage.clickAndSendRemark("Ok");
		test.info("click and send remark");	
		
		Functions.wait(3000);
//		CreateAdvisoryPage.clickOnSelectCrop();
//		test.info("click on select crop");
//		Functions.wait(1000);
//		CreateAdvisoryPage.clickOnSweetBasil();
//		test.info("click on sweet Basil");	
//		Functions.wait(1000);
//		CreateAdvisoryPage.clickOnCropVariety();
//		test.info("click on cropVariety");	
//		Functions.wait(1000);
//		CreateAdvisoryPage.clickOnDemoBasil();
//		test.info("click on DemoBasil");	
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
		
		CreateAdvisoryPage.clickOnSubmitBtn();
		test.info("click on submit button");
		//driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")).click();// this is extra back button
	}

	@Test(priority = 75)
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
//		AdvisoryDetailsPage.clickOnBackBtn();
//		test.info("click on back button");
	}
	
	@Test(priority = 76)
	public void TC_AdvisoryDetailsPageTest1()
	{
		test=extent.createTest("TC_AdvisoryDetailsPageTest1");
		WebElement AdvisoryDetails = driver.findElement(By.xpath("//android.view.View[@content-desc='Advisory Details']")); 
		if (AdvisoryDetails.isDisplayed()) {
		    System.out.println("Advisory Details is displayed.");
		} else {
		    System.out.println("Advisory Details  is not displayed.");
		}
		boolean ss1=AdvisoryDetails.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Advisory Details is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 77)
	public void TC_BackButton()
	{
		test=extent.createTest("TC_BackButton");
		Functions.wait(4000);
		AdvisoryDetailsPage.clickOnBackBtn();
		test.info("click on back button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	
	@Test(priority = 78)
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

	@Test(priority = 79)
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
		LoginPage.clickAndSendMobileNumber("9860900333");
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");
	}	 

	@Test(priority = 80)
	public void TC_AgroOTPPageTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroOTPPageTest");
		test=extent.createTest("TC_AgroOTPPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("3013");
		test.info("send four digit otp in four boxes");
		//  Dashboard page use here 
		Thread.sleep(2000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
//		Thread.sleep(1000);
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");

	}
	
	@Test(priority = 81)
	public void TC_AgroNameTest()
	{
		test=extent.createTest("TC_AgroNameTest");
		Functions.wait(5000);
		WebElement Agro = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Welcome Mr. Suhas Kshirsagar')]")); 
		if (Agro.isDisplayed()) {
		    System.out.println("Agro Kshirsagar is displayed.");
		} else {
		    System.out.println("Agro Kshirsagar is not displayed.");
		}
		boolean ss1=Agro.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Agro Kshirsagar is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	

	@Test(priority = 82)
	public void TC_AgroMenubarPageTest() throws Exception {
		test=extent.createTest("TC_AgroMenubarPageTest");
		Functions.wait(2000);
		AgroViewAdvisory.clickOnMenuBar();
		test.info("click on menubar");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 83)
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

	@Test(priority = 84)
	public void TC_AgroPendingAdvisoryTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_AgroPendingAdvisoryTest");
		test=extent.createTest("TC_AgroPendingAdvisoryTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
		AgroPendingAdvisory.clickOnPalavaFarm(); // palava or Wtc farm
		test.info("click on farm");
	}

	@Test(priority = 85)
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
		Functions.scrollUpElement("//android.widget.Button[@content-desc='Submit']");
		System.out.println("Scroll till the Submit Button");
		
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
	@Test(priority = 86)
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

	@Test(priority = 87)
	public void Tc_FarmerLoginTest() throws Exception{
		Set_Up();
		Map<String, String> data = Functions.getDataFromSheet("Tc_FarmerLoginTest");
		test=extent.createTest("Tc_FarmerLoginTest");
		Thread.sleep(2000);
		LoginPage.clickOnSkipBtn();
		test.info("click on the skip button");
		LoginPage.clickOnContinueBtn();
		test.info("click on the continue button");
		LoginPage.clickAndSendMobileNumber("9890792979");
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnProceedBtn();
		test.info("click on proceed button");

	}
	@Test(priority = 88)
	public void TC_FarmerOtpPageTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerOtpPageTest");
		test=extent.createTest("TC_FarmerOtpPageTest");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("1946");
		test.info("send four digit otp in four boxes");
	}
	@Test(priority = 89)
	public void TC_FarmerDashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerDashboardTest");
		test=extent.createTest("TC_FarmerDashboardTest");
		Thread.sleep(3000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
//		Thread.sleep(1000);
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");
//		Thread.sleep(3000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}


	@Test(priority =90)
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
		    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"palava1\"))"));//WtcFarm
		 //Perform actions on the element
		element.click();
		//AdvisoryPage.clickOnPalava(); // palava1 or wtc 
		test.info("click on farmblock button");
		Functions.wait(5000);		
	}

	@Test(priority = 91)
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
// scroll till the create response
		
		Functions.scrollUpElement("//android.widget.Button[@content-desc='Create Response']");
		System.out.println("Scroll till the create response Button");
		
		
		CreateResponsePage.clickOnCreateResponse();
		test.info("click on create response button");
		Functions.wait(2000);
		
	}
	@Test(priority = 92)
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
	
	@Test(priority = 93)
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
	
	@Test(priority = 94)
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
	
	
	@Test(priority = 95)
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
	
	@Test(priority = 96)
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
	
	@Test(priority = 97)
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
	
	@Test(priority = 98)
	public void TC_FarmerCreateResponseTest() throws Exception {
		Map<String, String> data = Functions.getDataFromSheet("TC_FarmerCreateResponseTest");
		test=extent.createTest("TC_FarmerCreateResponseTest");
		Functions.wait(2000);
		CreateResponsePage.clickAndResponseType("problem solve");
		test.info("click and enter response");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	
	@Test(priority = 99)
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
	
	@Test(priority = 100)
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
	} */


}

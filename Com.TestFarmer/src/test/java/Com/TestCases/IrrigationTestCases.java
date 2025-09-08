package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.MoitureSensors.IrrigationPage;
import Com.MoitureSensors.ViewDataShowGraphPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;

public class IrrigationTestCases extends BaseTest{
	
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
		IrrigationPage.clickOnMoitureSensor();
		test.info("click on Moiture Sensor dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement  Irrigation= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Irrigation']")); 
		Functions.wait(500);
		if (Irrigation.isDisplayed()) {
		    System.out.println("Irrigation is displayed.");
		} else {
		    System.out.println("Irrigation is not displayed.");
		}
		boolean ss1=Irrigation.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Irrigation is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement Irrigation = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Irrigation']")); 
		if (Irrigation.isEnabled()) {
			System.out.println("Irrigation is enabled.");
		} else {
			System.out.println("Irrigation is not enabled.");
		}
		boolean ss=Irrigation.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Irrigation is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		IrrigationPage.clickOnIrrigation();
		test.info("click on Irrigation");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement FilterBtn= driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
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
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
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
	@Test(priority = 15)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(500);
		IrrigationPage.clickOnFilterBtn();
		test.info("click on Filter Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 16)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(500);
		IrrigationPage.SelectFarm();
		test.info("click on Selct farm");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		IrrigationPage.clickOnAM1Option();
		test.info("click on AM1 Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(500);
		IrrigationPage.clickOnFromDate();
		test.info("click on From Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		IrrigationPage.SendDate("01/25/2025");
		test.info("click Clear and Send Send");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		IrrigationPage.clickOnOKBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		IrrigationPage.clickOnToDate();
		test.info("click on To Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		IrrigationPage.SendDate("01/25/2025");
		test.info("click Clear and Send Send");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		IrrigationPage.clickOnOKBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		WebElement SearchBtn= driver.findElement(By.xpath("//android.widget.Button[@content-desc='Search']")); 
		Functions.wait(500);
		if (SearchBtn.isDisplayed()) {
		    System.out.println("Search Button is displayed.");
		} else {
		    System.out.println("Search Button is not displayed.");
		}
		boolean ss1=SearchBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Search Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		WebElement SearchBtn = driver.findElement(By.xpath("(//android.view.View[@index='2'])[1]")); 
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
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		IrrigationPage.clickOnSearchBtn();
		test.info("click on Search Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		WebElement ClearBtn= driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear']")); 
		Functions.wait(500);
		if (ClearBtn.isDisplayed()) {
		    System.out.println("Clear Button is displayed.");
		} else {
		    System.out.println("Clear Button is not displayed.");
		}
		boolean ss1=ClearBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Clear Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		WebElement ClearBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear']")); 
		if (ClearBtn.isEnabled()) {
			System.out.println("Clear Button is enabled.");
		} else {
			System.out.println("Clear Button is not enabled.");
		}
		boolean ss=ClearBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Clear Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		IrrigationPage.clickOnClearBtn();
		test.info("click on Clear Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		IrrigationPage.clickOnFilterBtn();
		test.info("click on Filter Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 31)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		WebElement AddBtn= driver.findElement(By.xpath("//android.widget.Button[@index='5']")); 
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
	@Test(priority = 32)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(500);
		WebElement AddBtn = driver.findElement(By.xpath("//android.widget.Button[@index='5']")); 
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
	@Test(priority = 33)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		IrrigationPage.clickOnAddBtn();
		test.info("click on Add Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 34)
	public void TC_029()
	{
		test=extent.createTest("TC_029");
		Functions.wait(500);
		WebElement AddIrrigation= driver.findElement(By.xpath("//android.view.View[@content-desc='Add Irrigation']")); 
		Functions.wait(500);
		if (AddIrrigation.isDisplayed()) {
		    System.out.println("Add Irrigation is displayed.");
		} else {
		    System.out.println("Add Irrigationis not displayed.");
		}
		boolean ss1=AddIrrigation.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add Irrigation is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 35)
	public void TC_030()
	{
		test=extent.createTest("TC_030");
		Functions.wait(500);
		WebElement SelectFarm1 = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select Your Farm']")); 
		if (SelectFarm1.isEnabled()) {
			System.out.println("Select Your Farm is enabled.");
		} else {
			System.out.println("Select Your Farm is not enabled.");
		}
		boolean ss=SelectFarm1.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Your Farm is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 36)
	public void TC_031()
	{
		test=extent.createTest("TC_031");
		Functions.wait(500);
		IrrigationPage.SelectFarm1();
		test.info("Select Your Farm");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 37)
	public void TC_032()
	{
		test=extent.createTest("TC_032");
		Functions.wait(500);
		WebElement SelectFarm1 = driver.findElement(By.xpath("//android.view.View[@content-desc='AM/1']")); 
		if (SelectFarm1.isEnabled()) {
			System.out.println("AM/1 farm is enabled.");
		} else {
			System.out.println("AM/1 farm is not enabled.");
		}
		boolean ss=SelectFarm1.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("AM/1 farm is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 38)
	public void TC_033()
	{
		test=extent.createTest("TC_033");
		Functions.wait(500);
		IrrigationPage.clickOnAM1Farm();
		test.info("AM1 farm select");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 39)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(500);
		WebElement  Irrigationtype = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select Irrigation type']")); 
		if (Irrigationtype.isEnabled()) {
			System.out.println("Select Irrigation type is enabled.");
		} else {
			System.out.println("Select Irrigation type is not enabled.");
		}
		boolean ss=Irrigationtype.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Irrigation type is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 40)
	public void TC_035()
	{
		test=extent.createTest("TC_035");
		Functions.wait(500);
		IrrigationPage.clickOnIrrigationType();
		test.info("click on the Select Irrigation type");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 41)
	public void TC_036()
	{
		test=extent.createTest("TC_036");
		Functions.wait(500);
		WebElement  DripIrrigation = driver.findElement(By.xpath("//android.view.View[@content-desc='Drip Irrigation']")); 
		if (DripIrrigation.isEnabled()) {
			System.out.println("Drip Irrigation is enabled.");
		} else {
			System.out.println("Drip Irrigation type is not enabled.");
		}
		boolean ss=DripIrrigation.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Drip Irrigation is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 42)
	public void TC_037()
	{
		test=extent.createTest("TC_037");
		Functions.wait(500);
		IrrigationPage.clickOnDripIrrigation();
		test.info("click on the Drip Irrigation");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 43)
	public void TC_038()
	{
		test=extent.createTest("TC_038");
		Functions.wait(500);
		WebElement  date = driver.findElement(By.xpath("//android.view.View[@index='3']")); 
		if (date.isEnabled()) {
			System.out.println("Date is enabled.");
		} else {
			System.out.println("Date is not enabled.");
		}
		boolean ss=date.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Date is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 44)
	public void TC_039()
	{
		test=extent.createTest("TC_039");
		Functions.wait(500);
		IrrigationPage.clickOnDate();
		test.info("click on the Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 45)
	public void TC_040()
	{
		test=extent.createTest("TC_040");
		Functions.wait(500);
		IrrigationPage.SendDate("01/25/2025");
		test.info("click clear and send Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 46)
	public void TC_041()
	{
		test=extent.createTest("TC_041");
		Functions.wait(500);
		IrrigationPage.clickOnOKBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 47)
	public void TC_042()
	{
		test=extent.createTest("TC_042");
		Functions.wait(500);
		WebElement  FromTime = driver.findElement(By.xpath("//android.view.View[@index='5']")); 
		if (FromTime.isEnabled()) {
			System.out.println("From Time filed is enabled.");
		} else {
			System.out.println("From Time filed is not enabled.");
		}
		boolean ss=FromTime.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("From Time filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 48)
	public void TC_043()
	{
		test=extent.createTest("TC_043");
		Functions.wait(500);
		IrrigationPage.clickOnFromTime();
		test.info("click on Ok From Time");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 49)
	public void TC_044()
	{
		test=extent.createTest("TC_044");
		Functions.wait(500);
		IrrigationPage.clickOnAM();
		test.info("click on AM button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 50)
	public void TC_045()
	{
		test=extent.createTest("TC_045");
		Functions.wait(500);
		IrrigationPage.clickOnPM();
		test.info("click on PM button");
		IrrigationPage.clickOnAM();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 51)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(500);
		IrrigationPage.clickOnOKButton();
		test.info("click on Ok button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 52)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(500);
		WebElement  ToTime = driver.findElement(By.xpath("//android.view.View[@index='7']")); 
		if (ToTime.isEnabled()) {
			System.out.println("To Time filed is enabled.");
		} else {
			System.out.println("To Time filed is not enabled.");
		}
		boolean ss=ToTime.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("To Time filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 53)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(500);
		IrrigationPage.clickOnToTime();
		test.info("click on To Time");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 54)
	public void TC_049()
	{
		test=extent.createTest("TC_049");
		Functions.wait(500);
		IrrigationPage.clickOnAM();
		test.info("click on AM button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 55)
	public void TC_050()
	{
		test=extent.createTest("TC_050");
		Functions.wait(500);
		IrrigationPage.clickOnPM();
		test.info("click on PM button");
		IrrigationPage.clickOnAM();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 56)
	public void TC_051()
	{
		test=extent.createTest("TC_051");
		Functions.wait(500);
		IrrigationPage.clickOnOKButton();
		test.info("click on Ok button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 57)
	public void TC_052()
	{
		test=extent.createTest("TC_052");
		Functions.wait(500);
		WebElement  Quantity = driver.findElement(By.xpath("//android.widget.EditText")); 
		if (Quantity.isEnabled()) {
			System.out.println("Quantity filed is enabled.");
		} else {
			System.out.println("Quantity is not enabled.");
		}
		boolean ss=Quantity.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Quantity filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 58)
	public void TC_053()
	{
		test=extent.createTest("TC_053");
		Functions.wait(500);
		IrrigationPage.clickOnQuantity();
		test.info("click on Quantity filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 59)
	public void TC_054()
	{
		test=extent.createTest("TC_054");
		Functions.wait(500);
		IrrigationPage.sendQuantity("36000");
		test.info("Send Quantity on the text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
//	@Test(priority = 60)
//	public void TC_055()
//	{
//		test=extent.createTest("TC_055");
//		Functions.wait(500);
//		IrrigationPage.clickOnSubmitBtn();
//		test.info("Click on the submit button");
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		Functions.wait(500);
//	}
}

package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.MoitureSensors.FertilizerPesticidePage;
import Com.MoitureSensors.IrrigationPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;

public class FertilizerPesticideTestCases extends BaseTest{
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
		FertilizerPesticidePage.clickOnMoitureSensor();
		test.info("click on Moiture Sensor dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement  Fertilizer= driver.findElement(By.xpath("//android.view.View[@content-desc='Fertilizer / Pesticide']")); 
		Functions.wait(500);
		if (Fertilizer.isDisplayed()) {
		    System.out.println("Fertilizer/Pestiside is displayed.");
		} else {
		    System.out.println("Fertilizer/Pestiside is not displayed.");
		}
		boolean ss1=Fertilizer.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Fertilizer/Pestiside is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement Fertilizer = driver.findElement(By.xpath("//android.view.View[@content-desc='Fertilizer / Pesticide']")); 
		if (Fertilizer.isEnabled()) {
			System.out.println("Fertilizer / Pestiside is enabled.");
		} else {
			System.out.println("Fertilizer / Pestiside is not enabled.");
		}
		boolean ss=Fertilizer.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Fertilizer / Pestiside is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnFertilizer();
		test.info("click on Fertilizer / Pestiside");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement  FertilizerText= driver.findElement(By.xpath("//android.view.View[@content-desc='Fertilizer and Pesticide']")); 
		Functions.wait(500);
		if (FertilizerText.isDisplayed()) {
		    System.out.println("Fertilizer and Pesticide is displayed.");
		} else {
		    System.out.println("Fertilizer and Pesticide is not displayed.");
		}
		boolean ss1=FertilizerText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Fertilizer and Pesticide is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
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
		FertilizerPesticidePage.clickOnFilterBtn();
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
		FertilizerPesticidePage.clickOnFromDate();
		test.info("click on From Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		FertilizerPesticidePage.SendDate("02/04/2025");
		test.info("click Clear and Send Send");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnOKBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnToDate();
		test.info("click on To Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		FertilizerPesticidePage.SendDate("02/04/2025");
		test.info("click Clear and Send Send");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnOKBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		WebElement SubmitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		if (SubmitBtn.isEnabled()) { 
			System.out.println("Submit Button is enabled.");
		} else {
			System.out.println("Submit Button is not enabled.");
		}
		boolean ss=SubmitBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Submit Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnSubmitBtn();
		test.info("click on Submit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		WebElement ClearFilter = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear filter']")); 
		if (ClearFilter.isEnabled()) { 
			System.out.println("ClearFilter Button is enabled.");
		} else {
			System.out.println("ClearFilter Button is not enabled.");
		}
		boolean ss=ClearFilter.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("ClearFilter Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnClearFilterBtn();
		test.info("click on clear filter Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnFilterBtn();
		test.info("click on Filter Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		WebElement AddBtn= driver.findElement(By.xpath("//android.widget.Button[@index='4']")); 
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
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		WebElement AddBtn = driver.findElement(By.xpath("//android.widget.Button[@index='4']")); 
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
	@Test(priority = 31)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnAddBtn();
		test.info("click on Add Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 32)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(500);
		WebElement AddFertilizer= driver.findElement(By.xpath("//android.view.View[@content-desc='Add Fertilizer/Pesticides']")); 
		Functions.wait(500);
		if (AddFertilizer.isDisplayed()) {
		    System.out.println("Add Fertilizer/Pesticides is displayed.");
		} else {
		    System.out.println("Add Fertilizer/Pesticides is not displayed.");
		}
		boolean ss1=AddFertilizer.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add Fertilizer/Pesticides is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 33)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		WebElement Farmblock = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Farmblock']")); 
		if (Farmblock.isEnabled()) {
			System.out.println("Farmblock filed is enabled.");
		} else {
			System.out.println("Farmblock filed is not enabled.");
		}
		boolean ss=Farmblock.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Farmblock filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 34)
	public void TC_029()
	{
		test=extent.createTest("TC_029");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnFarmblock();
		test.info("click on Farmblcok");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 35)
	public void TC_030()
	{
		test=extent.createTest("TC_030");
		Functions.wait(500);
		FertilizerPesticidePage.SelectAMOption();
		test.info("click on AM1 farm from the list");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 36)
	public void TC_031()
	{
		test=extent.createTest("TC_031");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnCropVariety();
		test.info("click on Crop Variety");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 37)
	public void TC_032()
	{
		test=extent.createTest("TC_032");
		Functions.wait(500);
		FertilizerPesticidePage.SelectPomegranate();
		test.info("Select Pomegranate");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 38)
	public void TC_033()
	{
		test=extent.createTest("TC_033");
		Functions.wait(500);
		WebElement PesticidesRadioBtn = driver.findElement(By.xpath("//android.widget.RadioButton[@index='4']")); 
		if (PesticidesRadioBtn.isEnabled()) {
			System.out.println("Pesticides Radio Button is enabled.");
		} else {
			System.out.println("Pesticides Radio Button  is not enabled.");
		}
		boolean ss=PesticidesRadioBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Pesticides Radio Button  is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 39)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(500);
		FertilizerPesticidePage.ClickOnPesticidesRadioBtn();
		test.info("Click On Pesticides Radio Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 40)
	public void TC_035()
	{
		test=extent.createTest("TC_035");
		Functions.wait(500);
		WebElement FertilizerRadioBtn = driver.findElement(By.xpath("//android.widget.RadioButton[@index='2']")); 
		if (FertilizerRadioBtn.isEnabled()) {
			System.out.println("Fertilizer Radio Button is enabled.");
		} else {
			System.out.println("Fertilizer Radio Button  is not enabled.");
		}
		boolean ss=FertilizerRadioBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Fertilizer Radio Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 41)
	public void TC_036()
	{
		test=extent.createTest("TC_036");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnFertilizerRadioBtn();
		test.info("Click On Fertilizer Radio Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 42)
	public void TC_037()
	{
		test=extent.createTest("TC_037");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnDate();
		test.info("Click On Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 43)
	public void TC_038()
	{
		test=extent.createTest("TC_038");
		Functions.wait(500);
		FertilizerPesticidePage.SendDate("04/02/2025");
		test.info("Send date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
		FertilizerPesticidePage.clickOnOKBtn();
		test.info("click on the Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
	}
	
	@Test(priority = 44)
	public void TC_039()
	{
		test=extent.createTest("TC_039");
		Functions.wait(500);
		WebElement FiertilizerName = driver.findElement(By.xpath("//android.widget.EditText[@index='7']")); 
		if (FiertilizerName.isEnabled()) {
			System.out.println("Fertilizer Name text filed is enabled.");
		} else {
			System.out.println("Fertilizer Name text filed  is not enabled.");
		}
		boolean ss=FiertilizerName.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Fertilizer Name text filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 45)
	public void TC_040()
	{
		test=extent.createTest("TC_040");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnFiertilizerName();
		test.info("Click On Fertilizer Name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 46)
	public void TC_041()
	{
		test=extent.createTest("TC_041");
		Functions.wait(500);
		FertilizerPesticidePage.SendFiertilizerName("Fertilizer");
		test.info("Send the Fertilizer Name in text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 47)
	public void TC_042()
	{
		test=extent.createTest("TC_042");
		Functions.wait(500);
		WebElement Areacoverd = driver.findElement(By.xpath("//android.widget.EditText[@index='8']")); 
		if (Areacoverd.isEnabled()) {
			System.out.println("Areacoverd text filed is enabled.");
		} else {
			System.out.println("Areacoverd text filed  is not enabled.");
		}
		boolean ss=Areacoverd.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Areacoverd text filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 48)
	public void TC_043()
	{
		test=extent.createTest("TC_043");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnAreacoverd();
		test.info("Click On Areacoverd");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 49)
	public void TC_044()
	{
		test=extent.createTest("TC_044");
		Functions.wait(500);
		FertilizerPesticidePage.SendAreacoverd("1");
		test.info("Send the Areacoverd in text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 50)
	public void TC_045()
	{
		test=extent.createTest("TC_045");
		Functions.wait(500);
		WebElement QuantityOfFiertilizer = driver.findElement(By.xpath("//android.widget.EditText[@index='9']")); 
		if (QuantityOfFiertilizer.isEnabled()) {
			System.out.println("Quantity Of Fiertilizer text filed is enabled.");
		} else {
			System.out.println("Quantity Of Fiertilizer text filed  is not enabled.");
		}
		boolean ss=QuantityOfFiertilizer.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Quantity Of Fiertilizer text filed is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 51)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(500);
		FertilizerPesticidePage.clickOnQuantityOfFiertilizer();
		test.info("Click On Quantity Of Fiertilizer");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 52)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(500);
		FertilizerPesticidePage.SendQuantityOfFiertilizer("1");
		test.info("Send the Quantity Of Fiertilizer in text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 53)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(500);
		WebElement SubmitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		if (SubmitBtn.isEnabled()) {
			System.out.println("Submit Button is enabled.");
		} else {
			System.out.println("Submit Button is not enabled.");
		}
		boolean ss=SubmitBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Submit Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
//	@Test(priority = 54)
//	public void TC_049()
//	{
//		test=extent.createTest("TC_049");
//		Functions.wait(500);
//		FertilizerPesticidePage.clickOnSubmitBtn();
//		test.info("Click on the submit button");
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		Functions.wait(500);
//	}
	
}

package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.python.antlr.PythonParser.funcdef_return;
import org.sikuli.script.FindFailed;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.MoitureSensors.FertilizerPesticidePage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.meeTAG.ManageMeeTAGsPage;

public class ManageMeeTAGsTestCases extends BaseTest{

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
		ManageMeeTAGsPage.clickOnmeeTAGDropdown();
		test.info("click on meeTAGs dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement  ManagemeeTAGs= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Manage meeTAGs']")); 
		Functions.wait(500);
		if (ManagemeeTAGs.isDisplayed()) {
		    System.out.println("Manage meeTAGs is displayed.");
		} else {
		    System.out.println("Manage meeTAGs is not displayed.");
		}
		boolean ss1=ManagemeeTAGs.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Manage meeTAGs is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement ManagemeeTAGs = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Manage meeTAGs']")); 
		if (ManagemeeTAGs.isEnabled()) {
			System.out.println("Manage meeTAGs is enabled.");
		} else {
			System.out.println("Manage meeTAGs is not enabled.");
		}
		boolean ss=ManagemeeTAGs.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Manage meeTAGs is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnManagemeeTAGs();
		test.info("click on Managemee TAGs");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement  meeTAGPage= driver.findElement(By.xpath("//android.view.View[@content-desc='meeTAG']")); 
		Functions.wait(500);
		if (meeTAGPage.isDisplayed()) {
		    System.out.println("meeTAG Page is displayed.");
		} else {
		    System.out.println("meeTAG Page is not displayed.");
		}
		boolean ss1=meeTAGPage.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("meeTAG Page is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(500);
		WebElement FilterBtn= driver.findElement(By.xpath("//android.view.View[@index='2']")); 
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
		WebElement FilterBtn = driver.findElement(By.xpath("//android.view.View[@index='2']")); 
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
		ManageMeeTAGsPage.clickOnFilterBtn();
		test.info("click on Filter Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		WebElement AddBtn= driver.findElement(By.xpath("//android.view.View[@index='2']")); 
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
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(500);
		WebElement AddBtn = driver.findElement(By.xpath("//android.view.View[@index='2']")); 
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
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnAddBtn();
		test.info("click on Add Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		WebElement AddPackaging= driver.findElement(By.xpath("//android.view.View[@content-desc='Add Packaging']")); 
		Functions.wait(500);
		if (AddPackaging.isDisplayed()) {
		    System.out.println("Add Packaging page is displayed.");
		} else {
		    System.out.println("Add Packaging page is not displayed.");
		}
		boolean ss1=AddPackaging.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add Packaging page is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		WebElement FPO = driver.findElement(By.xpath("//android.widget.Button[@content-desc='FPO']")); 
		if (FPO.isEnabled()) { 
			System.out.println("FPO Dropdown is enabled.");
		} else {
			System.out.println("FPO Dropdown is not enabled.");
		}
		boolean ss=FPO.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("FPO Dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnFPODropdown();
		test.info("click on FPO Dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		WebElement MaanbhumiAgro = driver.findElement(By.xpath("//android.view.View[@content-desc='Maanbhumi Agro Producer Company Limited']")); 
		if (MaanbhumiAgro.isEnabled()) { 
			System.out.println("Maanbhumi Agro Producer Company Limited is enabled.");
		} else {
			System.out.println("Maanbhumi Agro Producer Company Limited is not enabled.");
		}
		boolean ss=MaanbhumiAgro.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Maanbhumi Agro Producer Company Limited is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnMaanbhumiAgro();
		test.info("click on Maanbhumi Agro Producer Company Limited");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		WebElement crop = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Crop']")); 
		if (crop.isEnabled()) { 
			System.out.println("Crop Dropdown is enabled");
		} else {
			System.out.println("Crop Dropdown is not enabled.");
		}
		boolean ss=crop.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Crop Dropdown is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnCropDropdown();
		test.info("click on crop dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		WebElement crop = driver.findElement(By.xpath("//android.view.View[@content-desc='Mango']")); 
		if (crop.isEnabled()) { 
			System.out.println("Mango Option is enabled");
		} else {
			System.out.println("Mango Option is not enabled.");
		}
		boolean ss=crop.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Mango Option is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnMangoOption();
		test.info("click on Mango Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		WebElement cropVariety = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select Crop Variety']")); 
		if (cropVariety.isEnabled()) { 
			System.out.println("Select Crop Variety Dropdown is enabled");
		} else {
			System.out.println("Select Crop Variety Dropdown is not enabled.");
		}
		boolean ss=cropVariety.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Crop Variety Dropdown is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnSelectCropVariety();
		test.info("click on Select Crop Variety dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 31)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		WebElement AlphonsoMango = driver.findElement(By.xpath("//android.view.View[@content-desc='Alphonso Mango']")); 
		if (AlphonsoMango.isEnabled()) { 
			System.out.println("Alphonso Mango Option is enabled");
		} else {
			System.out.println("Alphonso Mango Option is not enabled.");
		}
		boolean ss=AlphonsoMango.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Alphonso Mango Option is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 32)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnAlphonsoMangoOption();
		test.info("click on Alphonso Mango Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 33)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		WebElement Packhouse = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Packhouse']")); 
		if (Packhouse.isEnabled()) { 
			System.out.println("Packhouse Dropdown is enabled");
		} else {
			System.out.println("Packhouse Dropdown is not enabled.");
		}
		boolean ss=Packhouse.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Packhouse Dropdown is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 34)
	public void TC_029()
	{
		test=extent.createTest("TC_029");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnPackhouse();
		test.info("click on Packhose dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 35)
	public void TC_030()
	{
		test=extent.createTest("TC_030");
		Functions.wait(500);
		WebElement TestPackhouse = driver.findElement(By.xpath("//android.view.View[@content-desc='Test Packhouse']")); 
		if (TestPackhouse.isEnabled()) { 
			System.out.println("Test Packhouse Option is enabled");
		} else {
			System.out.println("Test Packhouse Option is not enabled.");
		}
		boolean ss=TestPackhouse.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Test Packhouse Option is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 36)
	public void TC_031()
	{
		test=extent.createTest("TC_031");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnTestPackhouse();
		test.info("click on Test Packhose Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 37)
	public void TC_032()
	{
		test=extent.createTest("TC_032");
		Functions.wait(500);
		WebElement Farm = driver.findElement(By.xpath("//android.widget.Button[@content-desc='FarmBlock']")); 
		if (Farm.isEnabled()) { 
			System.out.println("Farm Dropdown is enabled");
		} else {
			System.out.println("Farm Dropdown is not enabled.");
		}
		boolean ss=Farm.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Farm Dropdown is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 38)
	public void TC_033()
	{
		test=extent.createTest("TC_033");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnFarmBlock();
		test.info("click on Farm dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 39)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(500);
		WebElement Palava1  = driver.findElement(By.xpath("//android.view.View[@content-desc='palava1']")); 
		if (Palava1.isEnabled()) { 
			System.out.println("Palava1 Farm Option is enabled");
		} else {
			System.out.println("Palava1 Farm Option is not enabled.");
		}
		boolean ss=Palava1.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Palava1 Farm Option is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 40)
	public void TC_035()
	{
		test=extent.createTest("TC_035");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnPalava1farm();
		test.info("click on Palava1 Farm Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 41)
	public void TC_036()
	{
		test=extent.createTest("TC_036");
		Functions.wait(500);
		WebElement PackageDate  = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[2]")); 
		if (PackageDate.isEnabled()) { 
			System.out.println("Package Date is enabled");
		} else {
			System.out.println("Package Date is not enabled.");
		}
		boolean ss=PackageDate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Package Date is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 42)
	public void TC_037()
	{
		test=extent.createTest("TC_037");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnPackageDate();
		test.info("click on Package Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 43)
	public void TC_038()
	{
		test=extent.createTest("TC_038");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnEditBtn();
		test.info("click on Edit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 44)
	public void TC_039()
	{
		test=extent.createTest("TC_039");
		Functions.wait(500);
		ManageMeeTAGsPage.clearAndSendDate("6/1/2025");
		test.info("clear and send Package Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 45)
	public void TC_040()
	{
		test=extent.createTest("TC_040");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnOkBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 46)
	public void TC_041()
	{
		test=extent.createTest("TC_041");
		Functions.wait(500);
		WebElement ExpectedDate  = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[3]")); 
		if (ExpectedDate.isEnabled()) { 
			System.out.println("Expected Date is enabled");
		} else {
			System.out.println("Expected Date is not enabled.");
		}
		boolean ss=ExpectedDate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Expected Date is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 47)
	public void TC_042()
	{
		test=extent.createTest("TC_042");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnExpectedDate();
		test.info("click on Expected Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 48)
	public void TC_043()
	{
		test=extent.createTest("TC_043");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnEditBtn();
		test.info("click on Edit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 49)
	public void TC_044()
	{
		test=extent.createTest("TC_044");
		Functions.wait(500);
		ManageMeeTAGsPage.clearAndSendDate("6/20/2025");
		test.info("clear and send Expected Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 50)
	public void TC_045()
	{
		test=extent.createTest("TC_045");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnOkBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 51)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(500);
		WebElement ExpiryDate  = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[4]")); 
		if (ExpiryDate.isEnabled()) { 
			System.out.println("Expiry Date is enabled");
		} else {
			System.out.println("Expiry Date is not enabled.");
		}
		boolean ss=ExpiryDate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Expiry Date is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 52)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnExpiryDate();
		test.info("click on Expiry Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 53)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnEditBtn();
		test.info("click on Edit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 54)
	public void TC_049()
	{
		test=extent.createTest("TC_049");
		Functions.wait(500);
		ManageMeeTAGsPage.clearAndSendDate("6/27/2025");
		test.info("clear and send Expiry Date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 55)
	public void TC_050()
	{
		test=extent.createTest("TC_050");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnOkBtn();
		test.info("click on Ok Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	
	@Test(priority = 56)
	public void TC_051()
	{
		test=extent.createTest("TC_051");
		Functions.wait(3000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='SUBMIT']");
		System.out.println("Scroll till the Submit Button"); 
		test.info("Scroll till the Submit Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 57)
	public void TC_052()
	{
		test=extent.createTest("TC_052");
		Functions.wait(500);
		WebElement FromScan  = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[5]")); 
		if (FromScan.isEnabled()) { 
			System.out.println("From Scan Number is enabled");
		} else {
			System.out.println("From Scan Number is not enabled.");
		}
		boolean ss=FromScan.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("From Scan Number is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 58)
	public void TC_053()
	{
		test=extent.createTest("TC_053");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnFromScanNo();
		test.info("click on From Scan Number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 59)
	public void TC_054()
	{
		test=extent.createTest("TC_054");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnOnlythistime();
		test.info("click on only this time button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 60)
	public void TC_055() throws FindFailed
	{
		test=extent.createTest("TC_055");
		Functions.wait(5000);
	    Functions.SikuliHelper();
	    System.out.println("click image");
	}
	@Test(priority = 61)
	public void TC_056()
	{
		test=extent.createTest("TC_056");
	    Functions.wait(5000);
	    ManageMeeTAGsPage.clickOnQRImage();
		test.info("click on QR Image");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	
	@Test(priority = 62)
	public void TC_057()
	{
		test=extent.createTest("TC_057");
		Functions.wait(500);
		WebElement ToScan  = driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[6]")); 
		if (ToScan.isEnabled()) { 
			System.out.println("To Scan Number is enabled");
		} else {
			System.out.println("To Scan Number is not enabled.");
		}
		boolean ss=ToScan.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("To Scan Number is enabled.");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 63)
	public void TC_058()
	{
		test=extent.createTest("TC_058");
		Functions.wait(500);
		ManageMeeTAGsPage.clickOnToScanNo();
		test.info("click on to scan number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
//	@Test(priority = 64)
//	public void TC_059()
//	{
//		test=extent.createTest("TC_059");
//		Functions.wait(500);
//		ManageMeeTAGsPage.clickOnOnlythistime();
//		test.info("click on only this time button");
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		Functions.wait(500);
//	}
	@Test(priority = 65)
	public void TC_060() throws FindFailed
	{
		test=extent.createTest("TC_060");
		Functions.wait(5000);
	    Functions.SikuliHelper();
	    System.out.println("click image");
	}
	@Test(priority = 66)
	public void TC_061()
	{
		test=extent.createTest("TC_061");
	    Functions.wait(5000);
	    ManageMeeTAGsPage.clickOnQRImage();
		test.info("click on QR Image");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
//	@Test(priority = 67)
//	public void TC_062()
//	{
//		test=extent.createTest("TC_062");
//	    Functions.wait(5000);
//	    ManageMeeTAGsPage.clickOnSubmitBtn();
//		test.info("click on Submit Button");
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		Functions.wait(500);
//	}
}

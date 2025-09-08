package Com.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.ManageProfile.AddViewFarmblockPage;
import Com.MoitureSensors.FertilizerPesticidePage;
import Com.MoitureSensors.IrrigationPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;

public class AddViewFarmblockTestCases extends BaseTest{
	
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
		AddViewFarmblockPage.clickOnManageProfile();
		test.info("click on Manage Profile");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement AddViewFarmblock= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Add/View Farmblock']")); 
		Functions.wait(500);
		if (AddViewFarmblock.isDisplayed()) {
		    System.out.println("Add View Farmblock is displayed.");
		} else {
		    System.out.println("Add View Farmblock is not displayed.");
		}
		boolean ss1=AddViewFarmblock.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add View Farmblock is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement AddViewFarmblock = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Add/View Farmblock']")); 
		if (AddViewFarmblock.isEnabled()) {
			System.out.println("Add View Farmblock is enabled.");
		} else {
			System.out.println("Add View Farmblock is not enabled.");
		}
		boolean ss=AddViewFarmblock.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Add View Farmblock is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnAddViewFarmblock();
		test.info("click on Add View Farmblock");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement MyFarmblock= driver.findElement(By.xpath("//android.view.View[@content-desc='My Farm Blocks']")); 
		Functions.wait(500);
		if (MyFarmblock.isDisplayed()) {
		    System.out.println("My Farm Blocks is displayed.");
		} else {
		    System.out.println("My Farm Blocks is not displayed.");
		}
		boolean ss1=MyFarmblock.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("My Farm Blocks is displayed");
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
		AddViewFarmblockPage.clickOnAddBtn();
		test.info("click on Add Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		WebElement AddFarmBlock= driver.findElement(By.xpath("//android.view.View[@content-desc='Add Farm Block']")); 
		Functions.wait(500);
		if (AddFarmBlock.isDisplayed()) {
		    System.out.println("Add Farm Block is displayed.");
		} else {
		    System.out.println("Add Farm Block is not displayed.");
		}
		boolean ss1=AddFarmBlock.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add Farm Block is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(500);
		WebElement SubmitBtn= driver.findElement(By.xpath("//android.widget.Button[@content-desc='SUBMIT']")); 
		Functions.wait(500);
		if (SubmitBtn.isDisplayed()) {
		    System.out.println("Submit Button is displayed.");
		} else {
		    System.out.println("Submit Button is not displayed.");
		}
		boolean ss1=SubmitBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Submit Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		WebElement SubmitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='SUBMIT']")); 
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
	
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnSubmitBtn();
		test.info("Click on the submit button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		WebElement PleaseFarmblockName= driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter farmblock name']")); 
		Functions.wait(500);
		if (PleaseFarmblockName.isDisplayed()) {
		    System.out.println("Please enter farmblock name is displayed.");
		} else {
		    System.out.println("Please enter farmblock name is not displayed.");
		}
		boolean ss1=PleaseFarmblockName.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please enter farmblock name is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 22)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		WebElement PleaseAcreage= driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter acreage']")); 
		Functions.wait(500);
		if (PleaseAcreage.isDisplayed()) {
		    System.out.println("Please enter acreage is displayed.");
		} else {
		    System.out.println("Please enter acreage is not displayed.");
		}
		boolean ss1=PleaseAcreage.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please enter acreage is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 23)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		WebElement PleaseIrrigation= driver.findElement(By.xpath("//android.view.View[@content-desc='Please Enter Area Under Irrigation']")); 
		Functions.wait(500);
		if (PleaseIrrigation.isDisplayed()) {
		    System.out.println("Please Enter Area Under Irrigation is displayed.");
		} else {
		    System.out.println("Please Enter Area Under Irrigation is not displayed.");
		}
		boolean ss1=PleaseIrrigation.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please Enter Area Under Irrigation is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 24)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		WebElement PleaseAddress= driver.findElement(By.xpath("//android.view.View[@content-desc='Please enter address']")); 
		Functions.wait(500);
		if (PleaseAddress.isDisplayed()) {
		    System.out.println("Please enter address is displayed.");
		} else {
		    System.out.println("Please enter address is not displayed.");
		}
		boolean ss1=PleaseAddress.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please enter address is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 25)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		WebElement PleaseState= driver.findElement(By.xpath("//android.view.View[@content-desc='Please select state']")); 
		Functions.wait(500);
		if (PleaseState.isDisplayed()) {
		    System.out.println("Please select state is displayed.");
		} else {
		    System.out.println("Please select state is not displayed.");
		}
		boolean ss1=PleaseState.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please select state is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 26)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		WebElement PleaseCity= driver.findElement(By.xpath("//android.view.View[@content-desc='Please Select City']")); 
		Functions.wait(500);
		if (PleaseCity.isDisplayed()) {
		    System.out.println("Please Select City is displayed.");
		} else {
		    System.out.println("Please Select City is not displayed.");
		}
		boolean ss1=PleaseCity.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please Select City is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 27)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		WebElement PleasePincode= driver.findElement(By.xpath("//android.view.View[@content-desc='Please Select Pincode']")); 
		Functions.wait(500);
		if (PleasePincode.isDisplayed()) {
		    System.out.println("Please Select Pincode is displayed.");
		} else {
		    System.out.println("Please Select Pincode is not displayed.");
		}
		boolean ss1=PleasePincode.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please Select Pincode is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 28)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(500);
		WebElement EnterFarmblock = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[1]")); 
		if (EnterFarmblock.isEnabled()) {
			System.out.println("Farmblock Name is enabled.");
		} else {
			System.out.println("Farmblock Name is not enabled.");
		}
		boolean ss=EnterFarmblock.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Farmblock Name is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnFarmblock();
		test.info("click on Farmblock Name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 30)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		AddViewFarmblockPage.sendEnterFarmblock("FarmLodha");
		test.info("Send Farmblock Name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 31)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		WebElement EnterAcreage = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[2]")); 
		if (EnterAcreage.isEnabled()) {
			System.out.println("Enter Acreage is enabled.");
		} else {
			System.out.println("Enter Acreage is not enabled.");
		}
		boolean ss=EnterAcreage.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Enter Acreage is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 32)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnAcreage();
		test.info("click on Acreage text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 33)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		AddViewFarmblockPage.sendEnterAcreage("2");
		test.info("Send Acreage");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 34)
	public void TC_029()
	{
		test=extent.createTest("TC_029");
		Functions.wait(500);
		WebElement EnterUnderIrrigation = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[3]")); 
		if (EnterUnderIrrigation.isEnabled()) {
			System.out.println("Under Irrigation is enabled.");
		} else {
			System.out.println("Under Irrigation is not enabled.");
		}
		boolean ss=EnterUnderIrrigation.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Under Irrigation is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 35)
	public void TC_030()
	{
		test=extent.createTest("TC_030");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnUnderIrrigation();
		test.info("click on Under Irrigation text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 36)
	public void TC_031()
	{
		test=extent.createTest("TC_031");
		Functions.wait(500);
		AddViewFarmblockPage.sendEnterUnderIrrigation("1");
		test.info("Send Under Irrigation");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 37)
	public void TC_032()
	{
		test=extent.createTest("TC_032");
		Functions.wait(500);
		WebElement EnterAddress = driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[5]")); 
		if (EnterAddress.isEnabled()) {
			System.out.println("Enter Address is enabled.");
		} else {
			System.out.println("Enter Address is not enabled.");
		}
		boolean ss=EnterAddress.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Enter Address is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 38)
	public void TC_033()
	{
		test=extent.createTest("TC_033");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnAddress();
		test.info("click on Address text filed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 39)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(500);
		AddViewFarmblockPage.sendEnterAddress("Dombivali");
		test.info("Send Address");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 40)
	public void TC_035()
	{
		test=extent.createTest("TC_035");
		Functions.wait(500);
		WebElement SelectState = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select State']")); 
		if (SelectState.isEnabled()) {
			System.out.println("Select State is enabled.");
		} else {
			System.out.println("Select State is not enabled.");
		}
		boolean ss=SelectState.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select State is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 41)
	public void TC_036()
	{
		test=extent.createTest("TC_036");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnStateDropdown();
		test.info("Click on the select State dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 42)
	public void ScrollTillMaharastra()
	{
		test=extent.createTest("ScrollTillMaharastra");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.view.View[@content-desc='Maharashtra']");
		System.out.println("Scroll till the Maharastra");
		test.info("Scroll till the Maharastra");
		Functions.wait(2000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	
	}
	
	@Test(priority = 43)
	public void TC_037()
	{
		test=extent.createTest("TC_037");
		Functions.wait(500);
		AddViewFarmblockPage.SelectMaharashtra();
		test.info("Select Maharashtra Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 44)
	public void TC_038()
	{
		test=extent.createTest("TC_038");
		Functions.wait(500);
		WebElement SelectCity = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select City']")); 
		if (SelectCity.isEnabled()) {
			System.out.println("Select City is enabled.");
		} else {
			System.out.println("Select City is not enabled.");
		}
		boolean ss=SelectCity.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select City is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 45)
	public void TC_039()
	{
		test=extent.createTest("TC_039");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnCityDropdown();
		test.info("Click on the select city dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 46)
	public void TC_040()
	{
		test=extent.createTest("TC_040");
		Functions.wait(500);
		AddViewFarmblockPage.SelectMumbai();
		test.info("Select Mumbai Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 47)
	public void TC_041()
	{
		test=extent.createTest("TC_041");
		Functions.wait(500);
		WebElement SelectPincode = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select Pincode']")); 
		if (SelectPincode.isEnabled()) {
			System.out.println("Select Pincode is enabled.");
		} else {
			System.out.println("Select Pincode is not enabled.");
		}
		boolean ss=SelectPincode.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Pincode is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 48)
	public void TC_042()
	{
		test=extent.createTest("TC_042");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnPincodeDropdown();
		test.info("Click on the select Pincode dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 49)
	public void TC_043()
	{
		test=extent.createTest("TC_043");
		Functions.wait(500);
		AddViewFarmblockPage.SelectPincodeCode();
		test.info("Select Pincode Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 50)
	public void TC_044()
	{
		test=extent.createTest("TC_044");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.view.View[@content-desc='Add Coordinates']");
		System.out.println("Scroll till the Add Coordinates");
		test.info("Scroll till the Add Coordinates");
		Functions.wait(2000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 51)
	public void TC_045()
	{
		test=extent.createTest("TC_045");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnSoilTypeDropdown();
		test.info("Click on the select Soil Type dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 52)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(500);
		AddViewFarmblockPage.SelectBlackSoil();
		test.info("Select Black Soil Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 53)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnWaterDropdown();
		test.info("Click on the select source of Water dropdown");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 54)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(500);
		AddViewFarmblockPage.SelectDripper();
		test.info("Select Dripper Option");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 55)
	public void TC_049()
	{
		test=extent.createTest("TC_049");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnRemark();
		test.info("click on the  Remark");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 56)
	public void TC_050()
	{
		test=extent.createTest("TC_050");
		Functions.wait(500);
		AddViewFarmblockPage.sendRemark("OK");
		test.info("Send Remark");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 57)
	public void TC_051()
	{
		test=extent.createTest("TC_051");
		Functions.wait(500);
		WebElement SelectonMap= driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select on Map']")); 
		Functions.wait(500);
		if (SelectonMap.isDisplayed()) {
		    System.out.println("Select on Map is displayed.");
		} else {
		    System.out.println("Select on Map is not displayed.");
		}
		boolean ss1=SelectonMap.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Select on Map is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 58)
	public void TC_052()
	{
		test=extent.createTest("TC_052");
		Functions.wait(500);
		WebElement SelectonMap = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select on Map']")); 
		if (SelectonMap.isEnabled()) {
			System.out.println("Select on Map is enabled.");
		} else {
			System.out.println("Select on Map is not enabled.");
		}
		boolean ss=SelectonMap.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select on Map is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 59)
	public void TC_053()
	{
		test=extent.createTest("TC_053");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnSelectOnMap();
		test.info("click on select on Map");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 60)
	public void TC_054()
	{
		test=extent.createTest("TC_054");
		Functions.wait(3000);
		AddViewFarmblockPage.clickOnOnlyThisTime();
		test.info("click on Only This Time");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 61)
	public void TC_055()
	{
		test=extent.createTest("TC_055");
		Functions.wait(2000);
		WebElement GoogleMap= driver.findElement(By.xpath("(//android.view.View[@content-desc='Google Map'])[1]")); 
		Functions.wait(500);
		if (GoogleMap.isDisplayed()) {
		    System.out.println("Google Map is displayed.");
		} else {
		    System.out.println("Google Map is not displayed.");
		}
		boolean ss1=GoogleMap.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Google Map is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 62)
	public void TC_056()
	{
		test=extent.createTest("TC_056");
		Functions.wait(1000);
		WebElement ZoomIn= driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Zoom in']")); 
		Functions.wait(500);
		if (ZoomIn.isDisplayed()) {
		    System.out.println("Zoom in is displayed.");
		} else {
		    System.out.println("Zoom in is not displayed.");
		}
		boolean ss1=ZoomIn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Zoom in is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 63)
	public void TC_057()
	{
		test=extent.createTest("TC_057");
		Functions.wait(500);
		WebElement ZoomIn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Zoom in']")); 
		if (ZoomIn.isEnabled()) {
			System.out.println("Zoom in is enabled.");
		} else {
			System.out.println("Zoom in is not enabled.");
		}
		boolean ss=ZoomIn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Zoom in is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 64)
	public void TC_058()
	{
		test=extent.createTest("TC_058");
		Functions.wait(2000);
		AddViewFarmblockPage.clickOnZoomIn();
		test.info("click on Zoom In");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
		AddViewFarmblockPage.clickOnZoomIn();
		Functions.wait(500);
		AddViewFarmblockPage.clickOnZoomIn();
		Functions.wait(500);
		AddViewFarmblockPage.clickOnZoomIn();
		Functions.wait(500);
		AddViewFarmblockPage.clickOnZoomIn();
	}
	@Test(priority = 65)
	public void TC_059()
	{
		test=extent.createTest("TC_059");
		Functions.wait(2000);
		AddViewFarmblockPage.clickOnFirstPoint();
		Functions.wait(2000);
		AddViewFarmblockPage.clickOnSecondPoint();
		Functions.wait(2000);
		AddViewFarmblockPage.clickOnThirdPoint();
		Functions.wait(2000);
		AddViewFarmblockPage.clickOnForthPoint();
		test.info("click on points");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 66)
	public void TC_060()
	{
		test=extent.createTest("TC_060");
		Functions.wait(1000);
		AddViewFarmblockPage.clickOnDoneBtn();
		test.info("click on Done Button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 67)
	public void TC_061()
	{
		test=extent.createTest("TC_061");
		Functions.wait(500);
		AddViewFarmblockPage.clickOnSubmitBtn();
		test.info("Click on the submit button");
		Functions.wait(1000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
	}
	
}

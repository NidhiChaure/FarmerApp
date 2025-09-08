package Com.TestCases;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.Pages.SoilTestingPage;

public class SoilTestingTestCases extends BaseTest{
	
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
		Functions.wait(2000);
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("1946"); //data.get("OTP")
		test.info("send four digit otp in four boxes");
	}

	@Test(priority = 3)
	public void TC_DashboardTest() throws Exception {

		Map<String, String> data = Functions.getDataFromSheet("TC_DashboardTest");
		test=extent.createTest("DashboardTest1");
		Thread.sleep(3000);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");
		Thread.sleep(1000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(2000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 4)
	public void TC_001()
	{
		test=extent.createTest("TC_001");
		Functions.wait(1000);
		WebElement soilTesting = driver.findElement(By.xpath("//android.view.View[@content-desc='Soil Testing']")); 
		if (soilTesting.isDisplayed()) {
		    System.out.println("Soil Testing is displayed.");
		} else {
		    System.out.println("Soil Testing is not displayed.");
		}
		boolean ss1=soilTesting.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Soil Testing is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 5)
	public void TC_002() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_002");
		WebElement soilTesting = driver.findElement(By.xpath("//android.view.View[@content-desc='Soil Testing']")); 
		if (soilTesting.isEnabled()) {
			System.out.println("soil Testing button is enabled.");
		} else {
			System.out.println("soil Testing button is not enabled.");
		}
		boolean ss=soilTesting.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("soil Testing is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 6)
	public void TC_003() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_003");
		WebElement soilTesting = driver.findElement(By.xpath("//android.view.View[@content-desc='Soil Testing']")); 
		String isClickable = soilTesting.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Soil Testing  is clickable.");
		} else {
			System.out.println("Soil Testing  button is not clickable.");
		}
		org.testng.Assert.assertEquals(soilTesting.getAttribute("clickable"), "true", "Soil Testing should be clickable.");
		soilTesting.click();
		test.info("Soil Testing is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 7)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(1000);
		WebElement collectSoil = driver.findElement(By.xpath("//android.view.View[@content-desc='Collect Soil Sample']")); 
		if (collectSoil.isDisplayed()) {
		    System.out.println("Collect Soil Sampleis displayed.");
		} else {
		    System.out.println("Collect Soil Sample is not displayed.");
		}
		boolean ss1=collectSoil.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Collect Soil Sample is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 8)
	public void TC_005() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_005");
		WebElement collectSoil = driver.findElement(By.xpath("//android.view.View[@content-desc='Collect Soil Sample']")); 
		if (collectSoil.isEnabled()) {
			System.out.println("Collect Soil Sample is enabled.");
		} else {
			System.out.println("Collect Soil Sample is not enabled.");
		}
		boolean ss=collectSoil.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Collect Soil Sample is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_006() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_006");
		WebElement collectSoil = driver.findElement(By.xpath("//android.view.View[@content-desc='Collect Soil Sample']")); 
		String isClickable = collectSoil.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Collect Soil Sample is clickable.");
		} else {
			System.out.println("Collect Soil Sample is not clickable.");
		}
		org.testng.Assert.assertEquals(collectSoil.getAttribute("clickable"), "true", "Collect Soil Sample should be clickable.");
		collectSoil.click();
		test.info("Collect Soil Sample is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 10)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(1000);
		WebElement soilData = driver.findElement(By.xpath("//android.view.View[@content-desc='Soil Sample Data']")); 
		if (soilData.isDisplayed()) {
		    System.out.println("Soil Sample Data is displayed.");
		} else {
		    System.out.println("Soil Sample Data is not displayed.");
		}
		boolean ss1=soilData.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Soil Sample Data is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(1000);
		WebElement selectDate = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select date ']")); 
		if (selectDate.isDisplayed()) {
		    System.out.println("Please select date is displayed.");
		} else {
		    System.out.println("Please select date is not displayed.");
		}
		boolean ss1=selectDate.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Please select date is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =12)
	public void TC_009() throws Exception {
		Functions.wait(2000);
		test=extent.createTest("TC_009");
		WebElement FromDate = driver.findElement(By.xpath("(//android.view.View[@index='0'])[6]")); 
		String isClickable = FromDate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("From Date is clickable.");
		} else {
			System.out.println("From Date is not clickable.");
		}
		org.testng.Assert.assertEquals(FromDate.getAttribute("clickable"), "true", "From Date should be clickable.");
		FromDate.click();
		test.info("From Date is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 13)
	public void TC_010() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_010");
		WebElement okBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		String isClickable = okBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok Button is clickable.");
		} else {
			System.out.println("Ok Button is not clickable.");
		}
		org.testng.Assert.assertEquals(okBtn.getAttribute("clickable"), "true", "Ok Button should be clickable.");
		okBtn.click();
		test.info("Ok Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =14)
	public void TC_011() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_011");
		WebElement ToDate = driver.findElement(By.xpath("(//android.view.View[@index='0'])[7]")); 
		String isClickable = ToDate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("To Date is clickable.");
		} else {
			System.out.println("To Date is not clickable.");
		}
		org.testng.Assert.assertEquals(ToDate.getAttribute("clickable"), "true", "To Date should be clickable.");
		ToDate.click();
		test.info("To Date is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 15)
	public void TC_012() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_012");
		WebElement okBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		String isClickable = okBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok Button is clickable.");
		} else {
			System.out.println("Ok Button is not clickable.");
		}
		org.testng.Assert.assertEquals(okBtn.getAttribute("clickable"), "true", "Ok Button should be clickable.");
		okBtn.click();
		test.info("Ok Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 16)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(1000);
		WebElement clearBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear']")); 
		if (clearBtn.isDisplayed()) {
		    System.out.println("Clear Button is displayed.");
		} else {
		    System.out.println("Clear Button is not displayed.");
		}
		boolean ss1=clearBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Clear Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 17)
	public void TC_014() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_014");
		WebElement clearBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear']")); 
		if (clearBtn.isEnabled()) {
			System.out.println("Clear Button is enabled.");
		} else {
			System.out.println("Clear Button is not enabled.");
		}
		boolean ss=clearBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Clear Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void TC_015() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_015");
		WebElement clearBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Clear']")); 
		String isClickable = clearBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Clear Button is clickable.");
		} else {
			System.out.println("Clear Button is not clickable.");
		}
		org.testng.Assert.assertEquals(clearBtn.getAttribute("clickable"), "true", "Clear Button should be clickable.");
		clearBtn.click();
		test.info("Clear Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =19)
	public void TC_016() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_016");
		WebElement FromDate = driver.findElement(By.xpath("(//android.view.View[@index='0'])[6]")); 
		String isClickable = FromDate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("From Date is clickable.");
		} else {
			System.out.println("From Date is not clickable.");
		}
		org.testng.Assert.assertEquals(FromDate.getAttribute("clickable"), "true", "From Date should be clickable.");
		FromDate.click();
		test.info("From Date is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 20)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(1000);
		WebElement OKBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		if (OKBtn.isDisplayed()) {
		    System.out.println("Ok Button is displayed.");
		} else {
		    System.out.println("Ok Button is not displayed.");
		}
		boolean ss1=OKBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Ok Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 21)
	public void TC_018() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_018");
		WebElement OKBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		if (OKBtn.isEnabled()) {
			System.out.println("Ok Button is enabled.");
		} else {
			System.out.println("Ok Button is not enabled.");
		}
		boolean ss=OKBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Ok Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 21)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(1000);
		WebElement CancelBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Cancel']")); 
		if (CancelBtn.isDisplayed()) {
		    System.out.println("Cancel Button is displayed.");
		} else {
		    System.out.println("Cancel Button is not displayed.");
		}
		boolean ss1=CancelBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Cancel Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 22)
	public void TC_020() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_020");
		WebElement CancelBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Cancel']")); 
		if (CancelBtn.isEnabled()) {
			System.out.println("Cancel Button is enabled.");
		} else {
			System.out.println("Cancel Button is not enabled.");
		}
		boolean ss=CancelBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Cancel Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 23)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(1000);
		WebElement EditBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		if (EditBtn.isDisplayed()) {
		    System.out.println("Edit Button is displayed.");
		} else {
		    System.out.println("Edit Button is not displayed.");
		}
		boolean ss1=EditBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Edit Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 24)
	public void TC_022() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_022");
		WebElement EditBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		if (EditBtn.isEnabled()) {
			System.out.println("Edit Button is enabled.");
		} else {
			System.out.println("Edit Button is not enabled.");
		}
		boolean ss=EditBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Edit Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =25)
	public void TC_023() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_023");
		WebElement EditBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		String isClickable = EditBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Edit is clickable.");
		} else {
			System.out.println("Edit is not clickable.");
		}
		org.testng.Assert.assertEquals(EditBtn.getAttribute("clickable"), "true", "Edit should be clickable.");
		EditBtn.click();
		test.info("Edit is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =26)
	public void TC_024() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_024");
		SoilTestingPage.clickOnDate();
		test.info("click on the date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =27)
	public void TC_025() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_025");
		SoilTestingPage.clearOnDate();
		test.info("clear date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =28)
	public void TC_026() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_026");
		SoilTestingPage.SendDate("02/5/2025");
		test.info("send the date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 29)
	public void TC_027() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_027");
		WebElement okBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		String isClickable = okBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok Button is clickable.");
		} else {
			System.out.println("Ok Button is not clickable.");
		}
		org.testng.Assert.assertEquals(okBtn.getAttribute("clickable"), "true", "Ok Button should be clickable.");
		okBtn.click();
		test.info("Ok Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =30)
	public void TC_028() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_028");
		WebElement ToDate = driver.findElement(By.xpath("(//android.view.View[@index='0'])[7]")); 
		String isClickable = ToDate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("To Date is clickable.");
		} else {
			System.out.println("To Date is not clickable.");
		}
		org.testng.Assert.assertEquals(ToDate.getAttribute("clickable"), "true", "To Date should be clickable.");
		ToDate.click();
		test.info("To Date is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =31)
	public void TC_029() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_029");
		WebElement EditBtn = driver.findElement(By.xpath("//android.widget.Button[@index='0']")); 
		String isClickable = EditBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Edit is clickable.");
		} else {
			System.out.println("Edit is not clickable.");
		}
		org.testng.Assert.assertEquals(EditBtn.getAttribute("clickable"), "true", "Edit should be clickable.");
		EditBtn.click();
		test.info("Edit is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =32)
	public void TC_030() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_030");
		SoilTestingPage.clickOnDate();
		test.info("click on the date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =33)
	public void TC_031() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_031");
		SoilTestingPage.clearOnDate();
		test.info("clear date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =34)
	public void TC_032() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_032");
		SoilTestingPage.SendDate("02/5/2025");
		test.info("send the date");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =35)
	public void TC_033() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_032");
		WebElement okBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")); 
		String isClickable = okBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Ok Button is clickable.");
		} else {
			System.out.println("Ok Button is not clickable.");
		}
		org.testng.Assert.assertEquals(okBtn.getAttribute("clickable"), "true", "Ok Button should be clickable.");
		okBtn.click();
		test.info("Ok Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	
	
	@Test(priority = 36)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(1000);
		WebElement SelectBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select']")); 
		if (SelectBtn.isDisplayed()) {
		    System.out.println("Select Button is displayed.");
		} else {
		    System.out.println("Select Button is not displayed.");
		}
		boolean ss1=SelectBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Select button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 37)
	public void TC_035() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_035");
		WebElement SelectBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select']")); 
		if (SelectBtn.isEnabled()) {
			System.out.println("Select button Button is enabled.");
		} else {
			System.out.println("Select button Button is not enabled.");
		}
		boolean ss=SelectBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select button Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =38)
	public void TC_036() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_036");
		WebElement SelectBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select']")); 
		String isClickable = SelectBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Select button is clickable.");
		} else {
			System.out.println("Select button is not clickable.");
		}
		org.testng.Assert.assertEquals(SelectBtn.getAttribute("clickable"), "true", "Select button should be clickable.");
		SelectBtn.click();
		test.info("Select button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 39)
	public void MenubarTest1() throws Exception {
		test=extent.createTest("MenubarTest1");
		Functions.wait(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on Menubar button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 40)
	public void TC_037() throws Exception {
		Functions.wait(500);
		test=extent.createTest("TC_037");
		WebElement soilTesting = driver.findElement(By.xpath("//android.view.View[@content-desc='Soil Testing']")); 
		String isClickable = soilTesting.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Soil Testing  is clickable.");
		} else {
			System.out.println("Soil Testing  button is not clickable.");
		}
		org.testng.Assert.assertEquals(soilTesting.getAttribute("clickable"), "true", "Soil Testing should be clickable.");
		soilTesting.click();
		test.info("Soil Testing is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 41)
	public void TC_038()
	{
		test=extent.createTest("TC_038");
		Functions.wait(1000);
		WebElement FpoCompany = driver.findElement(By.xpath("//android.view.View[@content-desc='FPO/Company Soil Test Mapping']")); 
		if (FpoCompany.isDisplayed()) {
		    System.out.println("FPO/Company Soil Test Mapping is displayed.");
		} else {
		    System.out.println("FPO/Company Soil Test Mapping is not displayed.");
		}
		boolean ss1=FpoCompany.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("FPO/Company Soil Test Mapping is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 42)
	public void TC_039() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_039");
		WebElement FpoCompany = driver.findElement(By.xpath("//android.view.View[@content-desc='FPO/Company Soil Test Mapping']")); 
		if (FpoCompany.isEnabled()) {
			System.out.println("FPO/Company Soil Test Mapping is enabled.");
		} else {
			System.out.println("FPO/Company Soil Test Mapping is not enabled.");
		}
		boolean ss=FpoCompany.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("FPO/Company Soil Test Mapping is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 43)
	public void TC_040() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_040");
		WebElement FpoCompany = driver.findElement(By.xpath("//android.view.View[@content-desc='FPO/Company Soil Test Mapping']")); 
		String isClickable = FpoCompany.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("FPO/Company Soil Test Mapping is clickable.");
		} else {
			System.out.println("FPO/Company Soil Test Mapping is not clickable.");
		}
		org.testng.Assert.assertEquals(FpoCompany.getAttribute("clickable"), "true", "FPO/Company Soil Test Mapping should be clickable.");
		FpoCompany.click();
		test.info("FPO/Company Soil Test Mapping is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 44)
	public void TC_041()
	{
		test=extent.createTest("TC_041");
		Functions.wait(1000);
		WebElement soilMapping = driver.findElement(By.xpath("//android.view.View[@content-desc='Soil Test Mapping']")); 
		if (soilMapping.isDisplayed()) {
		    System.out.println("Soil Test Mapping is displayed.");
		} else {
		    System.out.println("Soil Test Mapping is not displayed.");
		}
		boolean ss1=soilMapping.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Soil Test Mapping is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test(priority = 45)
	public void TC_042()
	{
		test=extent.createTest("TC_042");
		Functions.wait(1000);
		WebElement selectFPO = driver.findElement(By.xpath("//android.widget.EditText")); 
		if (selectFPO.isDisplayed()) {
		    System.out.println("select FPO dropdown is displayed.");
		} else {
		    System.out.println("select FPO dropdown is not displayed.");
		}
		boolean ss1=selectFPO.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("select FPO dropdown is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 46)
	public void TC_043() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_043");
		WebElement selectFPO = driver.findElement(By.xpath("//android.widget.EditText")); 
		if (selectFPO.isEnabled()) {
			System.out.println("select FPO dropdown is enabled.");
		} else {
			System.out.println("select FPO dropdown is not enabled.");
		}
		boolean ss=selectFPO.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info(" select FPO dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 47)
	public void TC_044() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_044");
		WebElement selectFPO = driver.findElement(By.xpath("//android.widget.EditText")); 
		String isClickable = selectFPO.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("select FPO dropdown is clickable.");
		} else {
			System.out.println("select FPO dropdown is not clickable.");
		}
		org.testng.Assert.assertEquals(selectFPO.getAttribute("clickable"), "true", "select FPO dropdown should be clickable.");
		selectFPO.click();
		test.info("select FPO dropdown is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 48)
	public void TC_045() throws Exception {
		Functions.wait(1000);
		test=extent.createTest("TC_045");
		WebElement selectfertilizer = driver.findElement(By.xpath("//android.view.View[@content-desc='Saini Fertilizers']")); 
		String isClickable = selectfertilizer.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Saini Fertilizers is clickable.");
		} else {
			System.out.println("Saini Fertilizers is not clickable.");
		}
		org.testng.Assert.assertEquals(selectfertilizer.getAttribute("clickable"), "true", "Saini Fertilizers should be clickable.");
		selectfertilizer.click();
		test.info("Saini Fertilizers is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 49)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(1000);
		WebElement submitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		Functions.wait(100);
		if (submitBtn.isDisplayed()) {
		    System.out.println("Submit button is displayed.");
		} else {
		    System.out.println("Submit button is not displayed.");
		}
		boolean ss1=submitBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Submit button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 50)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(1000);
		WebElement submitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		if (submitBtn.isEnabled()) {
			System.out.println("Submit Button is enabled.");
		} else {
			System.out.println("Submit Button is not enabled.");
		}
		boolean ss=submitBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Submit Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =51)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(1000);
		WebElement submitBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")); 
		String isClickable = submitBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Submit Button is clickable.");
		} else {
			System.out.println("Submit Button is not clickable.");
		}
		org.testng.Assert.assertEquals(submitBtn.getAttribute("clickable"), "true", "Submit Button should be clickable.");
		submitBtn.click();
		test.info("Submit Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 52)
	public void MenuTest2()
	{
		test=extent.createTest("MenuTest2");
		Functions.wait(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(1000);
	}
	
	@Test(priority = 53)
	public void ScrollLogoutTest()
	{
		test=extent.createTest("ScrollLogoutTest");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.widget.ImageView[@content-desc='Log Out']");
		System.out.println("Scroll till the Logout");
		test.info("Scroll till the Logout");
		Functions.wait(500);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 54)
	public void TC_049()
	{
		test=extent.createTest("TC_049");
		Functions.wait(1000);
		WebElement LogoutBtn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Log Out']")); 
		Functions.wait(1000);
		if (LogoutBtn.isDisplayed()) {
		    System.out.println("Logout Button is displayed.");
		} else {
		    System.out.println("Logout Button is not displayed.");
		}
		boolean ss1=LogoutBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Logout Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
	@Test(priority = 55)
	public void TC_050()
	{
		test=extent.createTest("TC_050");
		Functions.wait(1000);
		WebElement LogoutBtn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Log Out']")); 
		if (LogoutBtn.isEnabled()) {
			System.out.println("Logout Button is enabled.");
		} else {
			System.out.println("Logout Button is not enabled.");
		}
		boolean ss=LogoutBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Logout Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =56)
	public void TC_051()
	{
		test=extent.createTest("TC_051");
		Functions.wait(1000);
		WebElement LogoutBtn = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Log Out']")); 
		String isClickable = LogoutBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Logout Button is clickable.");
		} else {
			System.out.println("Logout Button is not clickable.");
		}
		org.testng.Assert.assertEquals(LogoutBtn.getAttribute("clickable"), "true", "Logout Button should be clickable.");
		LogoutBtn.click();
		test.info("Logout Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 57)
	public void TC_052()
	{
		test=extent.createTest("TC_052");
		Functions.wait(1000);
		WebElement SureText = driver.findElement(By.xpath("//android.view.View[@content-desc='Are you sure you want to Logout?']")); 
		Functions.wait(1000);
		if (SureText.isDisplayed()) {
		    System.out.println("Are you sure you want to logout text is displayed.");
		} else {
		    System.out.println("Are you sure you want to logout text is not displayed.");
		}
		boolean ss1=SureText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Are you sure you want to logout text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 58)
	public void TC_053()
	{
		test=extent.createTest("TC_053");
		Functions.wait(1000);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='No']")); 
		Functions.wait(1000);
		if (NoBtn.isDisplayed()) {
		    System.out.println("No button is displayed.");
		} else {
		    System.out.println("No button is not displayed.");
		}
		boolean ss1=NoBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("No button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 59)
	public void TC_054()
	{
		test=extent.createTest("TC_054");
		Functions.wait(1000);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='No']")); 
		if (NoBtn.isEnabled()) {
			System.out.println("No Button is enabled.");
		} else {
			System.out.println("No Button is not enabled.");
		}
		boolean ss=NoBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("No Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 60)
	public void TC_055()
	{
		test=extent.createTest("TC_055");
		Functions.wait(1000);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		Functions.wait(1000);
		if (YesBtn.isDisplayed()) {
		    System.out.println("Yes button is displayed.");
		} else {
		    System.out.println("Yes button is not displayed.");
		}
		boolean ss1=YesBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Yes button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 61)
	public void TC_056()
	{
		test=extent.createTest("TC_056");
		Functions.wait(1000);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		if (YesBtn.isEnabled()) {
			System.out.println("Yes Button is enabled.");
		} else {
			System.out.println("Yes Button is not enabled.");
		}
		boolean ss=YesBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Yes Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =62)
	public void TC_057()
	{
		test=extent.createTest("TC_057");
		Functions.wait(1000);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		String isClickable = YesBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Yes Button is clickable.");
		} else {
			System.out.println("Yes Button is not clickable.");
		}
		org.testng.Assert.assertEquals(YesBtn.getAttribute("clickable"), "true", "Yes Button should be clickable.");
		YesBtn.click();
		test.info("Yes Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	

}

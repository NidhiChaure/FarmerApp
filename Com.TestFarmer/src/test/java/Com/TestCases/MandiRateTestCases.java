package Com.TestCases;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.MandiRatePage;
import Com.Pages.OTPPage;

public class MandiRateTestCases  extends BaseTest{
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
	
//	@Test(priority = 6)
//	public void ScrollLogoutTest()
//	{
//		test=extent.createTest("ScrollLogoutTest");
//		Functions.wait(1000);
//		Functions.scrollUpElement("//android.view.View[@content-desc='Log Out']");
//		System.out.println("Scroll till the Logout");
//		test.info("Scroll till the Logout");
//		Functions.wait(2000);
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//	}
	@Test(priority = 7)
	public void TC_002()
	{
		test=extent.createTest("TC_002");
		Functions.wait(500);
		WebElement mandirate = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Mandi Rate']")); 
		Functions.wait(500);
		if (mandirate.isDisplayed()) {
		    System.out.println("The Mandi Rate is displayed.");
		} else {
		    System.out.println("The Mandi Rate is not displayed.");
		}
		boolean ss1=mandirate.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Mandi Rate is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 8)
	public void TC_003()
	{
		test=extent.createTest("TC_003");
		Functions.wait(1000);
		WebElement mandirate = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Mandi Rate']")); 
		if (mandirate.isEnabled()) {
			System.out.println("Mandi Rate is enabled.");
		} else {
			System.out.println("Mandi Rate is not enabled.");
		}
		boolean ss=mandirate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Mandi Rate is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 9)
	public void TC_004()
	{
		test=extent.createTest("TC_004");
		Functions.wait(500);
		WebElement mandirate = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Mandi Rate']")); 
		String isClickable = mandirate.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Mandi Rate is clickable.");
		} else {
			System.out.println("Mandi Rate is not clickable.");
		}
		org.testng.Assert.assertEquals(mandirate.getAttribute("clickable"), "true", "Mandi Rate should be clickable.");
		mandirate.click();
		test.info("Mandi Rate is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 10)
	public void TC_005()
	{
		test=extent.createTest("TC_005");
		Functions.wait(500);
		WebElement Watchlist = driver.findElement(By.xpath("//android.view.View[@content-desc='Watchlist']")); 
		Functions.wait(500);
		if (Watchlist.isDisplayed()) {
		    System.out.println("The Watchlist is displayed.");
		} else {
		    System.out.println("The Watchlist is not displayed.");
		}
		boolean ss1=Watchlist.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Watchlist is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 11)
	public void TC_006()
	{
		test=extent.createTest("TC_006");
		Functions.wait(500);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.Button[@index='2']")); 
		Functions.wait(500);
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
	@Test(priority = 12)
	public void TC_007()
	{
		test=extent.createTest("TC_007");
		Functions.wait(500);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.Button[@index='2']")); 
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
	@Test(priority =13)
	public void TC_008()
	{
		test=extent.createTest("TC_008");
		Functions.wait(500);
		WebElement addButton = driver.findElement(By.xpath("//android.widget.Button[@index='2']")); 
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
	@Test(priority = 14)
	public void TC_009()
	{
		test=extent.createTest("TC_009");
		Functions.wait(500);
		WebElement AddToWatchlist = driver.findElement(By.xpath("//android.view.View[@content-desc='Add to watchlist']")); 
		Functions.wait(500);
		if (AddToWatchlist.isDisplayed()) {
		    System.out.println("The Add To Watchlist text is displayed.");
		} else {
		    System.out.println("The Add To Watchlist text is not displayed.");
		}
		boolean ss1=AddToWatchlist.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Add To Watchlist text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 15)
	public void TC_010()
	{
		test=extent.createTest("TC_010");
		Functions.wait(500);
		WebElement continueBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")); 
		Functions.wait(500);
		if (continueBtn.isDisplayed()) {
		    System.out.println("The Continue button is displayed.");
		} else {
		    System.out.println("The Continue button is not displayed.");
		}
		boolean ss1=continueBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Continue button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 16)
	public void TC_011()
	{
		test=extent.createTest("TC_011");
		Functions.wait(500);
		WebElement continueBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")); 
		if (continueBtn.isEnabled()) {
			System.out.println("Continue button is enabled.");
		} else {
			System.out.println("Continue button is not enabled.");
		}
		boolean ss=continueBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Continue button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =17)
	public void TC_012()
	{
		test=extent.createTest("TC_012");
		Functions.wait(500);
		WebElement continueBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")); 
		String isClickable = continueBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Continue button is clickable.");
		} else {
			System.out.println("Continue button is not clickable.");
		}
		org.testng.Assert.assertEquals(continueBtn.getAttribute("clickable"), "true", "Continue button should be clickable.");
		continueBtn.click();
		test.info("Continue button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 18)
	public void TC_013()
	{
		test=extent.createTest("TC_013");
		Functions.wait(500);
		WebElement state = driver.findElement(By.xpath("//android.view.View[@content-desc='Please Select State']")); 
		Functions.wait(500);
		if (state.isDisplayed()) {
		    System.out.println("The State text is displayed.");
		} else {
		    System.out.println("The State text is not displayed.");
		}
		boolean ss1=state.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("State text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 19)
	public void TC_014()
	{
		test=extent.createTest("TC_014");
		Functions.wait(500);
		WebElement crop = driver.findElement(By.xpath("//android.view.View[@content-desc='Please select crop']")); 
		Functions.wait(500);
		if (crop.isDisplayed()) {
		    System.out.println("The crop text is displayed.");
		} else {
		    System.out.println("The crop text is not displayed.");
		}
		boolean ss1=crop.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Crop text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 20)
	public void TC_015()
	{
		test=extent.createTest("TC_015");
		Functions.wait(500);
		WebElement selectSate = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select State']")); 
		if (selectSate.isEnabled()) {
			System.out.println("Select State dropdown is enabled.");
		} else {
			System.out.println("Select State dropdown is not enabled.");
		}
		boolean ss=selectSate.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select State dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =21)
	public void TC_016()
	{
		test=extent.createTest("TC_016");
		Functions.wait(500);
		WebElement selectSate = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Select State']")); 
		selectSate.click();
		System.out.println("Select State dropdown is clickable.");
		test.info("Select State dropdown is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 22)
	public void ScrollStateTest()
	{
		test=extent.createTest("ScrollStateTest");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.view.View[@content-desc='Maharashtra']");
		System.out.println("Scroll till the Maharastra");
		test.info("Scroll till the Maharastra");
		Functions.wait(2000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =23)
	public void TC_017()
	{
		test=extent.createTest("TC_017");
		Functions.wait(500);
		WebElement SateOption = driver.findElement(By.xpath("//android.view.View[@content-desc='Maharashtra']")); 
		SateOption.click();
		System.out.println("Maharastra option is clickable.");
		test.info("Maharastra option is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 24)
	public void TC_018()
	{
		test=extent.createTest("TC_018");
		Functions.wait(500);
		WebElement selectCrop = driver.findElement(By.xpath("//android.widget.EditText")); 
		if (selectCrop.isEnabled()) {
			System.out.println("Select Crop dropdown is enabled.");
		} else {
			System.out.println("Select Crop dropdown is not enabled.");
		}
		boolean ss=selectCrop.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Select Crop dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =25)
	public void TC_019()
	{
		test=extent.createTest("TC_019");
		Functions.wait(500);
		WebElement selectCrop = driver.findElement(By.xpath("//android.widget.EditText")); 
		selectCrop.click();
		System.out.println("Select crop dropdown is clickable.");
		test.info("Select crop dropdown is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =26)
	public void TC_020()
	{
		test=extent.createTest("TC_020");
		Functions.wait(500);
		WebElement cropOption = driver.findElement(By.xpath("//android.view.View[@content-desc='Ajwan']")); 
		cropOption.click();
		System.out.println("crop option is clickable.");
		test.info("crop option is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =27)
	public void TC_021()
	{
		test=extent.createTest("TC_021");
		Functions.wait(500);
		WebElement continueBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")); 
		String isClickable = continueBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Continue button is clickable.");
		} else {
			System.out.println("Continue button is not clickable.");
		}
		org.testng.Assert.assertEquals(continueBtn.getAttribute("clickable"), "true", "Continue button should be clickable.");
		continueBtn.click();
		test.info("Continue button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 28)
	public void TC_022()
	{
		test=extent.createTest("TC_022");
		Functions.wait(500);
		WebElement filterBtn = driver.findElement(By.xpath("//android.widget.Button[@index='2']")); 
		Functions.wait(500);
		if (filterBtn.isDisplayed()) {
		    System.out.println("The Filter Button is displayed.");
		} else {
		    System.out.println("The Filter Button is not displayed.");
		}
		boolean ss1=filterBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Filter Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 29)
	public void TC_023()
	{
		test=extent.createTest("TC_023");
		Functions.wait(1000);
		WebElement filterBtn = driver.findElement(By.xpath("//android.widget.Button[@index='2']")); 
		if (filterBtn.isEnabled()) {
			System.out.println("Filter Button is enabled.");
		} else {
			System.out.println("Filter Button is not enabled.");
		}
		boolean ss=filterBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Filter Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 30)
	public void TC_024()
	{
		test=extent.createTest("TC_024");
		Functions.wait(500);
		WebElement filterBtn = driver.findElement(By.xpath("//android.widget.Button[@index='2']")); 
		String isClickable = filterBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Filter Button is clickable.");
		} else {
			System.out.println("Filter Button is not clickable.");
		}
		org.testng.Assert.assertEquals(filterBtn.getAttribute("clickable"), "true", "Filter Button should be clickable.");
		filterBtn.click();
		test.info("Filter Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 31)
	public void TC_025()
	{
		test=extent.createTest("TC_025");
		Functions.wait(500);
		WebElement filter = driver.findElement(By.xpath("//android.view.View[@content-desc='Filter']")); 
		Functions.wait(500);
		if (filter.isDisplayed()) {
		    System.out.println("The Filter text is displayed.");
		} else {
		    System.out.println("The Filter text is not displayed.");
		}
		boolean ss1=filter.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Filter Text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
	@Test(priority = 32)
	public void TC_026()
	{
		test=extent.createTest("TC_026");
		Functions.wait(500);
		WebElement DistrictBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='District']")); 
		Functions.wait(500);
		if (DistrictBtn.isDisplayed()) {
		    System.out.println("The District Button is displayed.");
		} else {
		    System.out.println("The District Button is not displayed.");
		}
		boolean ss1=DistrictBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("District Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 33)
	public void TC_027()
	{
		test=extent.createTest("TC_027");
		Functions.wait(1000);
		WebElement DistrictBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='District']")); 
		if (DistrictBtn.isEnabled()) {
			System.out.println("District Button is enabled.");
		} else {
			System.out.println("District Button is not enabled.");
		}
		boolean ss=DistrictBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("District Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 34)
	public void TC_028()
	{
		test=extent.createTest("TC_028");
		Functions.wait(500);
		WebElement DistrictBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='District']")); 
		String isClickable = DistrictBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("District Button is clickable.");
		} else {
			System.out.println("District Button is not clickable.");
		}
		org.testng.Assert.assertEquals(DistrictBtn.getAttribute("clickable"), "true", "District Button should be clickable.");
		DistrictBtn.click();
		test.info("District Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 35)
	public void TC_029()
	{
		test=extent.createTest("TC_029");
		Functions.wait(500);
		WebElement MandiBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Mandi']")); 
		Functions.wait(500);
		if (MandiBtn.isDisplayed()) {
		    System.out.println("The Mandi Button is displayed.");
		} else {
		    System.out.println("The Mandi Button is not displayed.");
		}
		boolean ss1=MandiBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Mandi Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 36)
	public void TC_030()
	{
		test=extent.createTest("TC_030");
		Functions.wait(1000);
		WebElement MandiBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Mandi']")); 
		if (MandiBtn.isEnabled()) {
			System.out.println("Mandi Button is enabled.");
		} else {
			System.out.println("Mandi Button is not enabled.");
		}
		boolean ss=MandiBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Mandi Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 37)
	public void TC_031()
	{
		test=extent.createTest("TC_031");
		Functions.wait(500);
		WebElement MandiBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Mandi']")); 
		String isClickable = MandiBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Mandi Button is clickable.");
		} else {
			System.out.println("Mandi Button is not clickable.");
		}
		org.testng.Assert.assertEquals(MandiBtn.getAttribute("clickable"), "true", "Mandi Button should be clickable.");
		MandiBtn.click();
		test.info("Mandi Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 38)
	public void TC_032()
	{
		test=extent.createTest("TC_032");
		Functions.wait(500);
		WebElement varietyBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Variety']")); 
		Functions.wait(500);
		if (varietyBtn.isDisplayed()) {
		    System.out.println("The Variety Button is displayed.");
		} else {
		    System.out.println("The Variety Button is not displayed.");
		}
		boolean ss1=varietyBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Variety Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 39)
	public void TC_033()
	{
		test=extent.createTest("TC_033");
		Functions.wait(1000);
		WebElement varietyBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Variety']")); 
		if (varietyBtn.isEnabled()) {
			System.out.println("Variety Button is enabled.");
		} else {
			System.out.println("Variety Button is not enabled.");
		}
		boolean ss=varietyBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Variety Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 40)
	public void TC_034()
	{
		test=extent.createTest("TC_034");
		Functions.wait(500);
		WebElement varietyBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Variety']")); 
		String isClickable = varietyBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Variety Button is clickable.");
		} else {
			System.out.println("Variety Button is not clickable.");
		}
		org.testng.Assert.assertEquals(varietyBtn.getAttribute("clickable"), "true", "Variety Button should be clickable.");
		varietyBtn.click();
		test.info("Variety Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 41)
	public void TC_035()
	{
		test=extent.createTest("TC_035");
		Functions.wait(500);
		WebElement GradeBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Grade']")); 
		Functions.wait(500);
		if (GradeBtn.isDisplayed()) {
		    System.out.println("The Grade Button is displayed.");
		} else {
		    System.out.println("The Grade Button is not displayed.");
		}
		boolean ss1=GradeBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Grade Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 42)
	public void TC_036()
	{
		test=extent.createTest("TC_036");
		Functions.wait(1000);
		WebElement GradeBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Grade']")); 
		if (GradeBtn.isEnabled()) {
			System.out.println("Grade Button is enabled.");
		} else {
			System.out.println("Grade Button is not enabled.");
		}
		boolean ss=GradeBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Grade Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 43)
	public void TC_037()
	{
		test=extent.createTest("TC_037");
		Functions.wait(500);
		WebElement GradeBtn = driver.findElement(By.xpath("//android.view.View[@content-desc='Grade']")); 
		String isClickable = GradeBtn.getAttribute("clickable");

		if (isClickable.equalsIgnoreCase("true")) {
			System.out.println("Grade Button is clickable.");
		} else {
			System.out.println("Grade Button is not clickable.");
		}
		org.testng.Assert.assertEquals(GradeBtn.getAttribute("clickable"), "true", "Grade Button should be clickable.");
		GradeBtn.click();
		test.info("Grade Button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 44)
	public void TC_038()
	{
		test=extent.createTest("TC_038");
		Functions.wait(1000);
		WebElement ApplyBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Apply']")); 
		if (ApplyBtn.isEnabled()) {
			System.out.println("Apply Button is enabled.");
		} else {
			System.out.println("Apply Button is not enabled.");
		}
		boolean ss=ApplyBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Apply Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 45)
	public void TC_039()
	{
		test=extent.createTest("TC_039");
		Functions.wait(500);
		WebElement ApplayBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Apply']")); 
		Functions.wait(500);
		if (ApplayBtn.isDisplayed()) {
		    System.out.println("The Applay Button is displayed.");
		} else {
		    System.out.println("The Applay Button is not displayed.");
		}
		boolean ss1=ApplayBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Applay Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 46)
	public void TC_040()
	{
		test=extent.createTest("TC_040");
		Functions.wait(1000);
		WebElement ResetBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Reset']")); 
		if (ResetBtn.isEnabled()) {
			System.out.println("Reset Button is enabled.");
		} else {
			System.out.println("Reset Button is not enabled.");
		}
		boolean ss=ResetBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Reset Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 47)
	public void TC_041()
	{
		test=extent.createTest("TC_041");
		Functions.wait(500);
		WebElement ResetBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Reset']")); 
		if (ResetBtn.isDisplayed()) {
		    System.out.println("The Reset Button is displayed.");
		} else {
		    System.out.println("The Reset Button is not displayed.");
		}
		boolean ss1=ResetBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Reset Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 48)
	public void TC_042()
	{
		test=extent.createTest("TC_042");
		Functions.wait(500);
		WebElement CrossBtn = driver.findElement(By.xpath("(//android.view.View[@index='1'])[1]")); 
		if (CrossBtn.isDisplayed()) {
		    System.out.println("The Cross Button is displayed.");
		} else {
		    System.out.println("The Cross Button is not displayed.");
		}
		boolean ss1=CrossBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Cross Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 49)
	public void TC_043()
	{
		test=extent.createTest("TC_043");
		Functions.wait(1000);
		WebElement CrossBtn = driver.findElement(By.xpath("(//android.view.View[@index='1'])[1]")); 
		if (CrossBtn.isEnabled()) {
			System.out.println("Cross Button is enabled.");
		} else {
			System.out.println("Cross Button is not enabled.");
		}
		boolean ss=CrossBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Cross Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =50)
	public void TC_044()
	{
		test=extent.createTest("TC_044");
		Functions.wait(500);
		WebElement crossBtn = driver.findElement(By.xpath("(//android.view.View[@index='1'])[1]")); 
		crossBtn.click();
		System.out.println("cross button is clickable.");
		test.info("cross button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =51)
	public void TC_045()
	{
		test=extent.createTest("TC_045");
		Functions.wait(2000);
		MandiRatePage.clickOnAddToWatchlist();
		System.out.println("Add To Watchlist button is clickable.");
		test.info("Add To Watchlist button is clickable");
		Functions.wait(20000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 52)
	public void TC_046()
	{
		test=extent.createTest("TC_046");
		Functions.wait(500);
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isDisplayed()) {
		    System.out.println("The Back Button is displayed.");
		} else {
		    System.out.println("The Back Button is not displayed.");
		}
		boolean ss1=BackBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Back Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 53)
	public void TC_047()
	{
		test=extent.createTest("TC_047");
		Functions.wait(1000);
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isEnabled()) {
			System.out.println("Back Button is enabled.");
		} else {
			System.out.println("Back Button is not enabled.");
		}
		boolean ss=BackBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Back Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =54)
	public void TC_048()
	{
		test=extent.createTest("TC_048");
		Functions.wait(500);
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		BackBtn.click();
		System.out.println("Back button is clickable.");
		test.info("Back button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 55)
	public void TC_049()
	{
		test=extent.createTest("TC_049");
		Functions.wait(500);
		WebElement AjwanBtn = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Ajwan')]")); 
		if (AjwanBtn.isDisplayed()) {
		    System.out.println("The Ajwan Button is displayed.");
		} else {
		    System.out.println("The Ajwan Button is not displayed.");
		}
		boolean ss1=AjwanBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Ajwan Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 56)
	public void TC_050()
	{
		test=extent.createTest("TC_050");
		Functions.wait(1000);
		WebElement AjwanBtn = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Ajwan')]")); 
		if (AjwanBtn.isEnabled()) {
			System.out.println("Ajwan Button is enabled.");
		} else {
			System.out.println("Ajwan Button is not enabled.");
		}
		boolean ss=AjwanBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Ajwan Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =57)
	public void TC_051()
	{
		test=extent.createTest("TC_051");
		Functions.wait(500);
		WebElement AjwanBtn = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Ajwan')]")); 
		AjwanBtn.click();
		System.out.println("Ajwan button is clickable.");
		test.info("Ajwan button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 58)
	public void TC_052()
	{
		test=extent.createTest("TC_052");
		Functions.wait(500);
		WebElement mandiRateText = driver.findElement(By.xpath("//android.view.View[@content-desc='Mandi Rate']")); 
		if (mandiRateText.isDisplayed()) {
		    System.out.println("The mandi RateText is displayed.");
		} else {
		    System.out.println("The Mmandi Rate Text is not displayed.");
		}
		boolean ss1=mandiRateText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Mandi Rate Text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 59)
	public void TC_053()
	{
		test=extent.createTest("TC_053");
		Functions.wait(500);
		WebElement YesterdayDrop = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yesterday']")); 
		if (YesterdayDrop.isDisplayed()) {
		    System.out.println("The Yesterday Dropdown is displayed.");
		} else {
		    System.out.println("The Yesterday Dropdown is not displayed.");
		}
		boolean ss1=YesterdayDrop.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Yesterday Dropdown is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 60)
	public void TC_054()
	{
		test=extent.createTest("TC_054");
		Functions.wait(1000);
		WebElement YesterdayDrop = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yesterday']")); 
		if (YesterdayDrop.isEnabled()) {
			System.out.println("Yesterday Dropdown is enabled.");
		} else {
			System.out.println("Yesterday Dropdown is not enabled.");
		}
		boolean ss=YesterdayDrop.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Yesterday Dropdown is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =61)
	public void TC_055()
	{
		test=extent.createTest("TC_055");
		Functions.wait(500);
		WebElement YesterdayDrop = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yesterday']")); 
		YesterdayDrop.click();
		System.out.println("Yesterday Dropdown is clickable.");
		test.info("Yesterday Dropdown is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =62)
	public void TC_056()
	{
		test=extent.createTest("TC_056");
		Functions.wait(500);
		WebElement YesterdayOption = driver.findElement(By.xpath("//android.view.View[@content-desc='Yesterday']")); 
		YesterdayOption.click();
		System.out.println("Ajwan button is clickable.");
		test.info("Ajwan button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 63)
	public void TC_057()
	{
		test=extent.createTest("TC_057");
		Functions.wait(500);
		WebElement GraphText = driver.findElement(By.xpath("//android.view.View[@content-desc='Graph']")); 
		if (GraphText.isDisplayed()) {
		    System.out.println("The Graph Text is displayed.");
		} else {
		    System.out.println("Graph Text is not displayed.");
		}
		boolean ss1=GraphText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Graph Text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 64)
	public void TC_058()
	{
		test=extent.createTest("TC_058");
		Functions.wait(500);
		WebElement TableText = driver.findElement(By.xpath("//android.view.View[@content-desc='Table']")); 
		if (TableText.isDisplayed()) {
		    System.out.println("The Table Text is displayed.");
		} else {
		    System.out.println("The Table Text is not displayed.");
		}
		boolean ss1=TableText.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Table Text is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 65)
	public void TC_059()
	{
		test=extent.createTest("TC_059");
		Functions.wait(1000);
		WebElement SwitchBtn = driver.findElement(By.xpath("//android.widget.Switch")); 
		if (SwitchBtn.isEnabled()) {
			System.out.println("Switch Button is enabled.");
		} else {
			System.out.println("Switch Button is not enabled.");
		}
		boolean ss=SwitchBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Switch Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =66)
	public void TC_060()
	{
		test=extent.createTest("TC_060");
		Functions.wait(500);
		WebElement SwitchBtn = driver.findElement(By.xpath("//android.widget.Switch")); 
		SwitchBtn.click();
		System.out.println("Switch button is clickable.");
		test.info("Switch button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 67)
	public void TC_061()
	{
		test=extent.createTest("TC_061");
		Functions.wait(500);
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isDisplayed()) {
		    System.out.println("The Back Button is displayed.");
		} else {
		    System.out.println("The Back Button is not displayed.");
		}
		boolean ss1=BackBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Back Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 68)
	public void TC_062()
	{
		test=extent.createTest("TC_062");
		Functions.wait(1000);
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		if (BackBtn.isEnabled()) {
			System.out.println("Back Button is enabled.");
		} else {
			System.out.println("Back Button is not enabled.");
		}
		boolean ss=BackBtn.isEnabled();
		org.testng.Assert.assertTrue(ss);
		test.info("Back Button is enabled");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority =69)
	public void TC_063()
	{
		test=extent.createTest("TC_063");
		Functions.wait(500);                                  
		WebElement BackBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Back']")); 
		BackBtn.click();
		System.out.println("Back button is clickable.");
		test.info("Back button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority =70)
	public void TC_064()
	{
		test=extent.createTest("TC_064");
		Functions.wait(500);                                  
		MandiRatePage.clickOnRemoveBtn();
		System.out.println("Remove button is clickable.");
		test.info("Remove button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	
	@Test(priority = 71)
	public void TC_065()
	{
		test=extent.createTest("TC_065");
		Functions.wait(500);
		WebElement RemoveItem = driver.findElement(By.xpath("//android.view.View[@content-desc='Remove Item?']")); 
		Functions.wait(1000);
		if (RemoveItem.isDisplayed()) {
		    System.out.println("Remove Item is displayed.");
		} else {
		    System.out.println("Remove Item is not displayed.");
		}
		boolean ss1=RemoveItem.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Remove Item is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
	@Test(priority = 72)
	public void TC_066()
	{
		test=extent.createTest("TC_066");
		Functions.wait(500);
		WebElement RemoveWatchlist = driver.findElement(By.xpath("//android.view.View[@content-desc='Do you want to remove item from watch list?']")); 
		Functions.wait(1000);
		if (RemoveWatchlist.isDisplayed()) {
		    System.out.println("Do you want to remove item from watch list? is displayed.");
		} else {
		    System.out.println("Do you want to remove item from watch list? is not displayed.");
		}
		boolean ss1=RemoveWatchlist.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Do you want to remove item from watch list? is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
	@Test(priority = 73)
	public void TC_067()
	{
		test=extent.createTest("TC_067");
		Functions.wait(500);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='No']")); 
		Functions.wait(1000);
		if (NoBtn.isDisplayed()) {
		    System.out.println("No Button is displayed.");
		} else {
		    System.out.println("No Button is not displayed.");
		}
		boolean ss1=NoBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("No Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 74)
	public void TC_068()
	{
		test=extent.createTest("TC_068");
		Functions.wait(500);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='No']")); 
		Functions.wait(1000);
		if (NoBtn.isEnabled()) {
		    System.out.println("No Button is enabled.");
		} else {
		    System.out.println("No Button is not enabled.");
		}
		boolean ss1=NoBtn.isEnabled();
		org.testng.Assert.assertTrue(ss1);
		test.info("No Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 75)
	public void TC_069()
	{
		test=extent.createTest("TC_069");
		Functions.wait(500);
		WebElement NoBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		Functions.wait(1000);
		if (NoBtn.isDisplayed()) {
		    System.out.println("Yes Button is displayed.");
		} else {
		    System.out.println("Yes Button is not displayed.");
		}
		boolean ss1=NoBtn.isDisplayed();
		org.testng.Assert.assertTrue(ss1);
		test.info("Yes Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	@Test(priority = 76)
	public void TC_070()
	{
		test=extent.createTest("TC_070");
		Functions.wait(500);
		WebElement YesBtn = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Yes']")); 
		Functions.wait(1000);
		if (YesBtn.isEnabled()) {
		    System.out.println("Yes Button is enabled.");
		} else {
		    System.out.println("Yes Button is not enabled.");
		}
		boolean ss1=YesBtn.isEnabled();
		org.testng.Assert.assertTrue(ss1);
		test.info("Yes Button is displayed");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
	@Test(priority =77)
	public void TC_071()
	{
		test=extent.createTest("TC_071");
		Functions.wait(500);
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
		
	@Test(priority = 78)
	public void MenuTest1()
	{
		test=extent.createTest("MenuTest1");
		Functions.wait(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(500);
	}
	@Test(priority = 79)
	public void ScrollLogoutTest1()
	{
		test=extent.createTest("ScrollLogoutTest1");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.widget.ImageView[@content-desc='Log Out']");
		System.out.println("Scroll till the Logout");
		test.info("Scroll till the Logout");
		Functions.wait(2000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test(priority = 80)
	public void TC_072()
	{
		test=extent.createTest("TC_072");
		Functions.wait(500);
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
	
	@Test(priority = 81)
	public void TC_073()
	{
		test=extent.createTest("TC_073");
		Functions.wait(500);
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
	@Test(priority =82)
	public void TC_074()
	{
		test=extent.createTest("TC_074");
		Functions.wait(500);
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
	@Test(priority = 83)
	public void TC_075()
	{
		test=extent.createTest("TC_075");
		Functions.wait(2000);
		WebElement SureText = driver.findElement(By.xpath("//android.view.View[@content-desc='Are you sure you want to logout?']")); 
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
	@Test(priority = 84)
	public void TC_076()
	{
		test=extent.createTest("TC_076");
		Functions.wait(500);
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
	@Test(priority = 85)
	public void TC_077()
	{
		test=extent.createTest("TC_077");
		Functions.wait(500);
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
	@Test(priority = 86)
	public void TC_078()
	{
		test=extent.createTest("TC_078");
		Functions.wait(500);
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
	@Test(priority = 87)
	public void TC_079()
	{
		test=extent.createTest("TC_079");
		Functions.wait(500);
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
	@Test(priority =88)
	public void TC_080()
	{
		test=extent.createTest("TC_080");
		Functions.wait(500);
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

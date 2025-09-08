package Com.TestCases;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Com.FarmerHindi.LoginPage;
import Com.FarmerHindi.ProfilePage;
import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.DashboardPage;
import Com.Pages.OTPPage;
import io.appium.java_client.MobileBy;

public class HindiTestCases extends BaseTest{
	public static By hindi=By.xpath("//android.view.View[@index='3']");
	public static By JariRakhe=By.xpath("//android.widget.Button[@content-desc='जारी रखें']");
	public static By loginId=By.xpath("//android.view.View[@content-desc='आपके लॉग इन आईडी से शुरू करते हैं']");
	public static By AageBadeBtn=By.xpath("//android.widget.Button[@content-desc='आगे बढ़ें']");
	public static By Welcome=By.xpath("//android.view.View[contains(@content-desc,'आपका स्वागत है श्री. सुहास क्षीरसागर')]"); ////android.view.View[contains(@content-desc,'आपका स्वागत है Mr. Rajaram Sakhare')]
	public static By KisanJode=By.xpath("//android.view.View[@content-desc='नया किसान जोड़ें']");
	public static By WithoutAaddhar=By.xpath("//android.view.View[contains(@content-desc,'बिना आधार के किसान पंजीकरण करें')]");
	public static By register=By.xpath("//android.view.View[@content-desc='रजिस्टर']");
	public static By FPO=By.xpath("//android.widget.Button[@content-desc='एफपीओ']");
	public static By Female=By.xpath("//android.widget.ScrollView/android.widget.RadioButton[2]");
			
	@Test
	public void Tc_001() throws MalformedURLException
	{
		Set_Up();
		test=extent.createTest("Tc_001");
		Functions.wait(4000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		LoginPage.clickOnSkipBtn();
		test.info("click on skip button");
	}
	@Test
	public void Tc_002()
	{
		test=extent.createTest("Tc_002");
		Functions.wait(1000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Boolean actual=Functions.isElementEnabled(driver, hindi , "hindi button");
		Assert.assertTrue(actual, "hindi button is enable" + " is not enabled.");
		test.info("Hindi button is enable");
	}
	@Test
	public void Tc_003()
	{
		test=extent.createTest("Tc_003");
		Functions.wait(3000);
		boolean isClickable = Functions.isElementClickable(driver, hindi, 10,  "hindi button");
		Assert.assertTrue(isClickable, "hindi button" + " is not clickable.");
		LoginPage.clickOnHindiBtn();
		test.info("Hindi button is clickable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_004()
	{
		test=extent.createTest("Tc_004");
		Functions.wait(1000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Boolean actual=Functions.isElementEnabled(driver, JariRakhe , "जारी रखें button");
		Assert.assertTrue(actual, "जारी रखें button is enable" + " is not enabled.");
		test.info("जारी रखें button is enable");  
	}
	@Test
	public void Tc_005()
	{
		test=extent.createTest("Tc_005");
		Functions.wait(1000);
		boolean isClickable = Functions.isElementClickable(driver, JariRakhe, 10,  "जारी रखें button");
		Assert.assertTrue(isClickable, "जारी रखें button" + " is not clickable.");
		LoginPage.clickJariRakheOnBtn();
		test.info("जारी रखें button is clickable"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_006()
	{
		test=extent.createTest("Tc_006");
		Functions.wait(1000);
		boolean isDisplayed =Functions.isElementDisplayed(driver, loginId, "आपके लॉग इन आईडी से शुरू करते हैं");
		Assert.assertTrue(isDisplayed, "आपके लॉग इन आईडी से शुरू करते हैं" + " is not displayed."); 
		test.info("आपके लॉग इन आईडी से शुरू करते हैं is displayed"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_007()
	{
		test=extent.createTest("Tc_007");
		Functions.wait(1000);
		LoginPage.clickAndSendMobileNumber("9860900333");  //9097044991
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_008()
	{
		test=extent.createTest("Tc_008");
		Functions.wait(1000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Boolean actual=Functions.isElementEnabled(driver, AageBadeBtn , "आगे बढ़ें button");
		Assert.assertTrue(actual, "आगे बढ़ें button is enable" + " is not enabled.");
		test.info("आगे बढ़ें button is enable"); 
	}
	@Test
	public void Tc_009()
	{
		test=extent.createTest("Tc_009");
		Functions.wait(1000);
		boolean isClickable = Functions.isElementClickable(driver, AageBadeBtn, 10,  "आगे बढ़ें button");
		Assert.assertTrue(isClickable, "आगे बढ़ें button" + " is not clickable.");
		LoginPage.clickAageBadeOnBtn();
		test.info("आगे बढ़ें button is clickable"); 
		Functions.wait(1000);
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_010()
	{
		test=extent.createTest("Tc_010");
		OTPPage.clickOnOtp();
		test.info("click on otp boxes");
		OTPPage.sendOtp("3013");   //2655
		test.info("send four digit otp in four boxes");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_011()
	{
		test=extent.createTest("Tc_011");
		Functions.wait(1000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
//		DashboardPage.clickOnLaterBtn();
//		test.info("click on later button");
		Functions.wait(3000);
		boolean isDisplayed =Functions.isElementDisplayed(driver, Welcome, "आपका स्वागत है श्री. सुहास क्षीरसागर");
		Assert.assertTrue(isDisplayed, "आपका स्वागत है श्री. सुहास क्षीरसागर" + " is not displayed."); 
		test.info("आपका स्वागत है श्री. सुहास क्षीरसागर is displayed"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_012()
	{
		test=extent.createTest("Tc_012");
		Functions.wait(1000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_013()
	{
		test=extent.createTest("Tc_013");
		Functions.wait(2000);
		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='किसानों का मैनेजमेंट']")).click();
		test.info("किसानों का मैनेजमेंट करें is clickable"); 
		Functions.wait(5000);
		boolean isDisplayed =Functions.isElementDisplayed(driver,KisanJode , "नया किसान जोड़ें");
		Assert.assertTrue(isDisplayed, "नया किसान जोड़ें" + " is not displayed."); 
		test.info("नया किसान जोड़ें is displayed"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_014()
	{
		test=extent.createTest("Tc_014");
		Functions.wait(4000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='नया किसान जोड़ें']")).click();
		test.info("नया किसान जोड़ें is clickable"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_015()
	{
		test=extent.createTest("Tc_015");
		Functions.wait(3000);
		boolean isDisplayed =Functions.isElementDisplayed(driver,WithoutAaddhar , "बिना आधार के किसान पंजीकरण करें");
		Assert.assertTrue(isDisplayed, "बिना आधार के किसान पंजीकरण करें" + " is not displayed."); 
		test.info("बिना आधार के किसान पंजीकरण करें is displayed"); 
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'बिना आधार के किसान पंजीकरण करें')]")).click();
		test.info("बिना आधार के किसान पंजीकरण करें is clickable"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_016()
	{
		test=extent.createTest("Tc_016");
		Functions.wait(2000);
		boolean isDisplayed =Functions.isElementDisplayed(driver,register , "रजिस्टर");
		Assert.assertTrue(isDisplayed, "रजिस्टर" + " is not displayed."); 
		test.info("रजिस्टर is displayed"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}

	@Test
	public void Tc_017()
	{
		test=extent.createTest("Tc_017");
		Functions.wait(1000);
		Boolean actual=Functions.isElementEnabled(driver, FPO , "एफपीओ");
		Assert.assertTrue(actual, "एफपीओ is enable" + " is not enabled.");
		test.info("एफपीओ is enable"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_018()
	{
		test=extent.createTest("Tc_018");
		Functions.wait(2000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='एफपीओ']")).click();
		test.info("एफपीओ is clickable"); 
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		driver.findElement(By.xpath("//android.view.View[@content-desc='तलासरी तालुका किसान उत्पादक कंपनी लिमिटेड']")).click();  ////android.view.View[@content-desc='अनीश फार्म']
		test.info("तलासरी तालुका किसान उत्पादक कंपनी लिमिटेड is clickable");
	}
	@Test
	public void Tc_019()
	{
		test=extent.createTest("Tc_019");
		Functions.wait(2000);
		ProfilePage.clickOnCameraBtn();
		test.info("click on camera button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		ProfilePage.clickOnGallery();
		test.info("click on gallery");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		ProfilePage.clickOnimage();
		test.info("click on image");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_020()
	{
		test=extent.createTest("Tc_020");
		Functions.wait(2000);
		ProfilePage.clickAndSendFirstName("रोशनी123");
		test.info("click and send first name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		ProfilePage.clickAndSendLastName("झा@#");
		test.info("click and send first name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='सबमिट करें']");
		test.info("Scroll submit button");
		Functions.wait(2000);
		ProfilePage.clickOnSubmitBtn();
		test.info("click on submit button");
		Functions.wait(3000);
//		Functions.scrollUpElement("//android.widget.ScrollView/android.widget.Button[1]");
//		test.info("Scroll camera button");
		
		WebElement element = driver.findElement(MobileBy.AndroidUIAutomator(
			    "new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList().scrollIntoView(new UiSelector().description(\"कृपया पहला नाम को संख्या या विशेष वर्णों के बिना सही दर्ज करें।\"))"));
	}
	@Test
	public void Tc_021()
	{
		test=extent.createTest("Tc_021");
		Functions.wait(3000);
		WebElement ele=	driver.findElement(By.xpath("//android.view.View[@content-desc='कृपया पहला नाम को संख्या या विशेष वर्णों के बिना सही दर्ज करें।']"));
		test.info("कृपया पहला नाम को संख्या या विशेष वर्णों के बिना सही दर्ज करें।");	
		String actual= ele.getAttribute("content-desc");
		System.out.println(actual);
		String expect="कृपया पहला नाम को संख्या या विशेष वर्णों के बिना सही दर्ज करें।";
		Functions.wait(2000);
		Assert.assertEquals(actual, expect);
	}
	@Test
	public void Tc_022()
	{
		test=extent.createTest("Tc_022");
		Functions.wait(3000);
		WebElement ele=	driver.findElement(By.xpath("//android.view.View[@content-desc='स्पेशल कैरेक्टर लिखने की अनुमति नहीं है']"));
		test.info("स्पेशल कैरेक्टर लिखने की अनुमति नहीं है");	
		String actual= ele.getAttribute("content-desc");
		System.out.println(actual);
		String expect="स्पेशल कैरेक्टर लिखने की अनुमति नहीं है";
		Functions.wait(2000);
		Assert.assertEquals(actual, expect);
	}
	@Test
	public void Tc_023()
	{
		test=extent.createTest("Tc_023");
		Functions.wait(5000);
		ProfilePage.clearFirstName();
		test.info("clear first name");	
		Functions.wait(3000);
		ProfilePage.clearLastName();
		test.info("clear last name");	
	}
	@Test
	public void Tc_024()
	{
		test=extent.createTest("Tc_024");
		Functions.wait(3000);
		ProfilePage.clickOnSalutation();
		test.info("click on अभिवादन");
		ProfilePage.clickOnMiss();
		test.info("click on श्रीमती");
	}
	
	@Test
	public void Tc_025()
	{
		test=extent.createTest("Tc_025");
		Functions.wait(3000);
		ProfilePage.clickAndSendFirstName("रोशनी");
		test.info("click and send first name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		ProfilePage.clickAndSendLastName("झा");
		test.info("click and send first name");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
	}
	@Test
	public void Tc_026()
	{
		test=extent.createTest("Tc_026");
		Functions.wait(3000);
		Boolean actual=Functions.isElementEnabled(driver, Female , "महिला Radio button");
		Assert.assertTrue(actual, "महिला radio button is enable" + " is not enabled.");
		test.info("महिला radio button is enable");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
	}
	
	@Test
	public void Tc_027()
	{
		test=extent.createTest("Tc_027");
		Functions.wait(3000);
		ProfilePage.clickOnFemaleBtn();
		test.info("click on महिला radio button ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_028()
	{
		test=extent.createTest("Tc_028");
		Functions.wait(3000);
		ProfilePage.clickOnEducationBtn();
		test.info("click on कृपया शिक्षा स्तर चुनें button ");
		Functions.wait(2000);
		ProfilePage.clickOngraduationBtn();
		test.info("click on स्नातक button ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_029()
	{
		test=extent.createTest("Tc_029");
		Functions.wait(2000);
		ProfilePage.clickOnDOB("12/04/1997");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
	}
	@Test
	public void Tc_030()
	{
    	test=extent.createTest("Tc_030");
		Functions.wait(2000);
		ProfilePage.clickOnAddress("नवी मुंबई");
		test.info("click and send नवी मुंबई ");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
		Functions.scrollUpElement("//android.widget.Button[@content-desc='सबमिट करें']");
	}
	@Test
	public void Tc_031()
	{
    	test=extent.createTest("Tc_031");
		Functions.wait(2000);
		ProfilePage.clickOnStae();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
	}
	@Test
	public void Tc_032()
	{
    	test=extent.createTest("Tc_032");
		Functions.wait(2000);
		ProfilePage.clickOnCity();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
	}
	@Test
	public void Tc_033()
	{
    	test=extent.createTest("Tc_033");
		Functions.wait(2000);
		ProfilePage.clickOnPincode();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
	}
	@Test
	public void Tc_034()
	{
    	test=extent.createTest("Tc_034");
		Functions.wait(2000);
		ProfilePage.clickOnDistrict();
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
	}
	@Test
	public void Tc_035()
	{
    	test=extent.createTest("Tc_035");
		Functions.wait(2000);
		ProfilePage.clickAndSendMobile("7889898989");
		test.info("click and send mobile number");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		Functions.wait(2000);
	}
	@Test
	public void Tc_036()
	{
    	test=extent.createTest("Tc_036");
		Functions.wait(2000);
		ProfilePage.clickAndSendAcre("1.23");
		test.info("click and send Acare");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
	}
//	@Test
//	public void Tc_037()
//	{
//    	test=extent.createTest("Tc_037");
//		Functions.wait(2000);
//		ProfilePage.clickOnSubmitBtn();
//		test.info("click on submit button");
//		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
//		
//	}
	






}

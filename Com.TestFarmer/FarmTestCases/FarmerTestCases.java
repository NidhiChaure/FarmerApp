package Com.FarmTestCases;

import java.util.Map;

import org.testng.annotations.Test;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import Com.Pages.AddFarmerPage;
import Com.Pages.DashboardPage;
import Com.Pages.LoginPage;
import Com.Pages.OTPPage;
import Com.Pages.RegisterPage;


public class FarmerTestCases extends BaseTest{
	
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
		Thread.sleep(3000);
		DashboardPage.clickOnAllowBtn();
		test.info("click on Allow button");
		Thread.sleep(3000);
		DashboardPage.clickOnLaterBtn();
		test.info("click on later button");
		Thread.sleep(3000);
		DashboardPage.clickOnHumburgerMenuBtn();
		test.info("click on humberger menu button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());
		
		DashboardPage.clickOnManageFarmerBtn();
		test.info("click on manage farmers button");
		Thread.sleep(3000);
		DashboardPage.clickOnAddFarmerBtn();
		test.info("click on Add farmers button");
		test.addScreenCaptureFromBase64String(Functions.getScreenshot());

	}
	
    @Test(priority = 4)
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
	
	@Test(priority = 6)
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

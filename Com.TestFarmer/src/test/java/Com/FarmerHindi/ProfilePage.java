package Com.FarmerHindi;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import freemarker.core.Macro;
import io.appium.java_client.android.AndroidDriver;

public class ProfilePage extends BaseTest{
	private static By cameraBtn=By.xpath("//android.widget.ScrollView/android.widget.Button[1]"); // click on camera button
	private static By gallery=By.xpath("//android.view.View[@content-desc='गैलरी']"); // click on it gallery
	private static By image=By.xpath("(//android.widget.ImageView[@index='0'])[2]"); // click on image 
	
	// first name
	private static By firstName=By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
	private static By lastName=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	private static By submitBtn=By.xpath("//android.widget.Button[@content-desc='सबमिट करें']  ");
	
	//clear First and lastName
	private static By clearfirst=By.xpath("//android.widget.EditText[@text='रोशनी123']");
	private static By clearlast=By.xpath("//android.widget.EditText[@text='झा@#']");
	// अभिवादन
	private static By salutaion=By.xpath("//android.widget.Button[contains(@content-desc,'अभिवादन')]"); // click on it
	private static By miss=By.xpath("//android.view.View[@content-desc='श्रीमती']"); // click on it
	//Radio button 
	public static By Female=By.xpath("//android.widget.ScrollView/android.widget.RadioButton[2]");
	
//   कृपया शिक्षा स्तर चुनें
	public static By education=By.xpath("//android.widget.Button[@content-desc='कृपया शिक्षा स्तर चुनें']");
	public static By graduation=By.xpath("//android.view.View[@content-desc='स्नातक']");
	
	//dob
	public static By DOB=By.xpath("//android.widget.ScrollView/android.view.View[11]");
	public static By editBtn=By.xpath("//android.widget.Button[@index='0']");
	public static By Date=By.xpath("//android.widget.EditText[@index='1']");
	public static By OkBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	// Address
	public static By Address=By.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
	// State
	public static By state=By.xpath("//android.widget.ScrollView/android.widget.Button[1]");
	public static By maharastra=By.xpath("//android.view.View[@content-desc='महाराष्ट्र']");
	//// city
	public static By city=By.xpath("//android.widget.ScrollView/android.widget.Button[2]");
	public static By mumbai=By.xpath("//android.view.View[@content-desc='मुंबई']");
   
	//pincode
	public static By pincode=By.xpath("//android.widget.ScrollView/android.widget.Button[3]");
	public static By codeNum=By.xpath("//android.view.View[@content-desc='400605']"); //244789
	
	// District
	private static By District=By.xpath("//android.widget.ScrollView/android.widget.Button[4]");
	private static By Thane=By.xpath("//android.view.View[@content-desc='Thane']"); //244789
	
	
	//mobile number
	public static By mobileNum=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	//Acre
	public static By Acare=By.xpath("//android.widget.ScrollView/android.widget.EditText[6]");
	//submit button
	public static By submit=By.xpath("//android.widget.Button[@content-desc='सबमिट करें'] ");
	
	
	public ProfilePage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnCameraBtn() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(cameraBtn));	
		
	}
	public static void clickOnGallery() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(gallery));	
	}
	public static void clickOnimage() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(image));	
	}
	
	public static void clickAndSendFirstName(String value) {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(firstName));	
		Functions.sendkeys(Functions.waitforElement(firstName),value);		
	}
	public static void clickAndSendLastName(String value) {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(lastName));	
		Functions.sendkeys(Functions.waitforElement(lastName),value);		
	}
	public static void clickOnSubmitBtn() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(submitBtn));	
	}
	public static void clearFirstName() {
		Functions.click(Functions.waitforElement(clearfirst));	
		Functions.wait(1000);
		Functions.clear(Functions.waitforElement(clearfirst));	
	}
	public static void clearLastName() {
		Functions.click(Functions.waitforElement(clearlast));
		Functions.wait(1000);
		Functions.clear(Functions.waitforElement(clearlast));	
	}
	public static void clickOnSalutation() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(salutaion));	
	}
	public static void clickOnMiss() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(miss));	
	}
	public static void clickOnFemaleBtn() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Female));	
	}
	public static void clickOnEducationBtn() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(education));	
	}
	public static void clickOngraduationBtn() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(graduation));	
	}
	public static void clickOnDOB(String value) {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(DOB));	
		test.info("click on dob");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(editBtn));	
		test.info("click on edit buttton");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Date));	
		test.info("click on Date");
		Functions.wait(1000);
		Functions.clear(Functions.waitforElement(Date));
		test.info("clear Date");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(Date),value);	
		test.info("Send date");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(OkBtn));	
		
	}
	public static void clickOnAddress(String value) {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Address));	
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(Address),value);	
	}
	public static void clickOnStae() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(state));
		test.info("click on state");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.view.View[@content-desc='महाराष्ट्र']");
		test.info("Scroll till the maharastra visible");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(maharastra));	
		test.info("click on maharastra");
	}
	public static void clickOnCity() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(city));
		test.info("click on city");
		Functions.wait(1000);
		Functions.scrollUpElement("//android.view.View[@content-desc='मुंबई']");
		test.info("scroll till mumbai");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(mumbai));
		test.info("click on mumbai");
	}
	public static void clickOnPincode() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(pincode));
		test.info("click on pincode");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(codeNum));	
		test.info("click on code");
	}
	public static void clickOnDistrict() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(District));
		test.info("click on District");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Thane));	
		test.info("click on Thane");
	}
	public static void clickAndSendMobile(String value) {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(mobileNum));	
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(mobileNum),value);	
	}
	public static void clickAndSendAcre(String value) {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Acare));	
		Functions.wait(4000);
		Functions.sendkeys(Functions.waitforElement(Acare),value);	
	}
	

}

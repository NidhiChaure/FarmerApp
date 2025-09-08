package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class RegisterPage  extends BaseTest{
	
	public static By FPOBtn=By.xpath("//android.widget.Button[@content-desc='FPO ']");
	public static By farmClick=By.xpath("//android.view.View[@content-desc='ANISH FARMS']");
	private static By salutationBtn=By.xpath("//android.widget.Button[contains(@content-desc,'Salutation')]");
	private static By MsBtn=By.xpath("//android.view.View[@content-desc='Ms.']");
	
	private static By FirstName=By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
	private static By MiddleName=By.xpath("	//android.widget.ScrollView/android.widget.EditText[2]");
	private static By LastName=By.xpath("	//android.widget.ScrollView/android.widget.EditText[3]");
	
	private static By radioFemaleBtn=By.xpath("//android.widget.ScrollView/android.widget.RadioButton[2]");
	private static By educationLevelBtn=By.xpath("//android.widget.Button[@content-desc='Please Select Education Level']");
	private static By graduationBtn=By.xpath("//android.view.View[@content-desc='Graduation 1']");
	
	//Calender locators
	private static By calenderBtn=By.xpath("//android.widget.ScrollView/android.view.View[11]");
	private static By EditBtn=By.xpath("//android.view.View[contains(@content-desc,'Select date')]/android.view.View/android.widget.Button");
	private static By currentdateClear =By.xpath("//android.widget.EditText[@index='1']");
	private static By DateSend=By.xpath("//android.widget.EditText[@index='1']");
	private static By OkBtn =By.xpath("//android.widget.Button[@content-desc='OK']");
	
	//Street1 locators
	private static By AddressStreet=By.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
	
	//state locators
	private static By  stateBtn=By.xpath("//android.widget.ScrollView/android.widget.Button[1]");
	private static By  maharshtraBtn=By.xpath("//android.view.View[@content-desc='Maharashtra']");
	//city locators
	private static By  cityBtn=By.xpath("//android.widget.ScrollView/android.widget.Button[2]");
	private static By  kalyanBtn=By.xpath("//android.view.View[@content-desc='Kalyan']");
	//pincode locators
	private static By  pincodeBtn=By.xpath("//android.widget.ScrollView/android.widget.Button[3]");
	private static By  codeSend=By.xpath("//android.view.View[@content-desc='233789']");
	//mobileNumber
	private static By  mobileNumber=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	private static By  AlternateNumber=By.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
	//total acerage locators
	private static By  totalAcerage=By.xpath("//android.widget.ScrollView/android.widget.EditText[6]");
	private static By  submitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
	
	
	
	
	
	public RegisterPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnFPOBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(FPOBtn));
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(farmClick));
	}
	public static void clickOnSalutationBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(salutationBtn));
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(MsBtn));
	}
	
	public static void clickAndSendFirstName(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(FirstName));
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(FirstName),value);
	}
	public static void clickAndSendMiddleName(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(MiddleName));
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(MiddleName),value);
	}
	public static void clickAndSendLastName(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(LastName));
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(LastName),value);
	}
	public static void clickOnRadioFemaleBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(radioFemaleBtn));
	}
	public static void clickOnEducationBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(educationLevelBtn));
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(graduationBtn));
	}
	
	public static void clickOnCalenderBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(calenderBtn));
	}
	public static void clickOnEditBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(EditBtn));
	}
	public static void clearCurrentDate()
	{	
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(currentdateClear));
		Functions.wait(3000);
		Functions.clear(Functions.waitforElement(currentdateClear));
	}
	public static void SendDate(String value)
	{
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(DateSend),value);
	}
	public static void clickOnOkBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(OkBtn));
	}
	public static void clickAndSendStreet1(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(AddressStreet));
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(AddressStreet),value);
	}
	public static void scrollIntoSubmitBtn()
	{
		Functions.wait(3000);
		Functions.scrollToElementByDescription("Submit");//scrollinto submit
	}
	public static void clickOnStateBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(stateBtn));
	}
	public static void clickOnMaharashtraBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(maharshtraBtn));
	}
	public static void clickOnCityBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(cityBtn));
	}
	public static void clickOnKalyanBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(kalyanBtn));
	}
	public static void clickOnPincodeBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(pincodeBtn));
	}
	public static void clickOnCodeBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(codeSend));
	}
	public static void clickAndSendMobile(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(mobileNumber));
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(mobileNumber),value);
		
	}
	public static void clickAndSendAlternate(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(AlternateNumber));
		Functions.wait(3000);
		Functions.sendkeys(Functions.waitforElement(AlternateNumber),value);
	}
	public static void clickAndSendTotalAcerage(String value)
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(totalAcerage));
		Functions.sendkeys(Functions.waitforElement(totalAcerage),value);
	}
	public static void clickOnSubmitBtn()
	{
		Functions.wait(3000);
		Functions.click(Functions.waitforElement(submitBtn));
	}

}

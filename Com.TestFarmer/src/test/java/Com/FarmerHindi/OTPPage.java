package Com.FarmerHindi;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class OTPPage extends BaseTest{
	
	private static By otpBtn=By.xpath("//android.widget.EditText");
	
	
	public OTPPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickOnOtp() {
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(otpBtn));	
	}
public static void sendOtp(String value ) {
		
	Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(otpBtn),value);	
	}
	

}

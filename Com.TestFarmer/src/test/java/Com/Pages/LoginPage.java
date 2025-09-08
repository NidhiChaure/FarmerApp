package Com.Pages;

import java.awt.print.PageFormat;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class LoginPage extends BaseTest{
	private static By SkipBtn=By.xpath("//android.view.View[@content-desc='Skip']");
	private static By contiueBtn=By.xpath("//android.widget.Button[@content-desc='Continue']");
	
	
	private static By mobileNumber=By.xpath("//android.widget.EditText");
	
	private static By proceedBtn=By.xpath("//android.widget.Button[@content-desc='PROCEED']");
	
	public LoginPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnSkipBtn()
	{
		//Functions.wait(2000);
		Functions.click(Functions.waitforElement(SkipBtn));
	}
	public static void clickOnContinueBtn()
	{
		//Functions.wait(2000);
		Functions.click(Functions.waitforElement(contiueBtn));
	}
	
	public static void clickAndSendMobileNumber(String value)
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(mobileNumber));
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(mobileNumber), value);
	}
	public static void clickOnProceedBtn()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(proceedBtn));
	}

}

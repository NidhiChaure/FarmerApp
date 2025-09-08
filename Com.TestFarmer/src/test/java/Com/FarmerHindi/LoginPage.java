package Com.FarmerHindi;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class LoginPage extends BaseTest{
	private static By SkipBtn=By.xpath("//android.view.View[@content-desc='Skip']");
	private static By hindi=By.xpath("//android.view.View[@index='3']");
	private static By JariRakhe=By.xpath("//android.widget.Button[@content-desc='जारी रखें']");
	private static By mobileNumber=By.xpath("//android.widget.EditText");
	public static By AageBadeBtn=By.xpath("//android.widget.Button[@content-desc='आगे बढ़ें']");
	
	
	
	
	public LoginPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public static void clickOnSkipBtn()
	{
		Functions.click(Functions.waitforElement(SkipBtn));
	}
	public static void clickOnHindiBtn()
	{
		Functions.click(Functions.waitforElement(hindi));
	}
	public static void clickJariRakheOnBtn()
	{
		Functions.click(Functions.waitforElement(JariRakhe));
	}
	
	public static void clickAndSendMobileNumber(String value)
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(mobileNumber));
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(mobileNumber), value);
	}
	public static void clickAageBadeOnBtn()
	{
		Functions.click(Functions.waitforElement(AageBadeBtn));
	}
}

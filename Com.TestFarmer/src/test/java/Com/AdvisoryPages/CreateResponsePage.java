package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class CreateResponsePage extends BaseTest {
	private static By responseType=By.xpath("//android.widget.EditText");
	private static By createResponse=By.xpath("//android.widget.Button[@content-desc='Create Response']");
	private static By closeCom=By.xpath("//android.widget.Button[@content-desc='Close Communication']");
	private static By YesBtn=By.xpath("//android.widget.Button[@content-desc='Yes']");
	
	public CreateResponsePage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickAndResponseType(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(responseType));
		Functions.sendkeys(Functions.waitforElement(responseType), value);
	}
	
	public static void clickOnCreateResponse()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(createResponse));
	}
	public static void clickOnCloseCom()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(closeCom));
	}
	public static void clickOnYesBtn()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(YesBtn));
	}

}

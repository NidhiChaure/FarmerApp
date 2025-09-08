package Com.ManageProfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class FPORequestPage extends BaseTest{

	private static By ManageProfile=By.xpath("//android.widget.ImageView[@content-desc='Manage Profile']");
	private static By FPOrequest=By.xpath("//android.widget.ImageView[@content-desc='FPO Requests']");
	private static By FPORequestText=By.xpath("//android.view.View[@content-desc='FPO Requests']");
	
	public FPORequestPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnManageProfile()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(ManageProfile));
	}
	public static void clickOnFPORequest()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(FPOrequest));
	}
	
}

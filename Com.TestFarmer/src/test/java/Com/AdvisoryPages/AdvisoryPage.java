package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AdvisoryPage extends BaseTest{
	
	
	private static By menubar=By.xpath("//android.widget.Button[@content-desc='Open navigation menu']");
	private static By Advisory=By.xpath("//android.widget.ImageView[@content-desc='Advisory']");
	private static  By selectFarmblock =By.xpath("//android.widget.Button[contains(@content-desc,'Please select farmblock')]");
	//private static By palava1=By.xpath("//android.view.View[@content-desc='WtcFarm']");
	private static By palava1=By.xpath("//android.view.View[@content-desc='palava1']");
	
	private static By AddBtn=By.xpath("(//android.widget.Button[@index='2'])[1]");

	
	public AdvisoryPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickOnAdvisory()
	{
		Functions.click(Functions.waitforElement(Advisory));
	}
	public static void clickOnSelectFarmBlock()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(selectFarmblock));
	}
	public static void clickOnPalava()
	{
		Functions.click(Functions.waitforElement(palava1));
	}
	public static void clickOnAddButton()
	{
		Functions.click(Functions.waitforElement(AddBtn));
	}
		

}



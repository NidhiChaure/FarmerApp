package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AgroPendingAdvisory extends BaseTest{
	
private static By palava1Farm= By.xpath("//android.view.View[contains(@content-desc,'Mr. Amol Gaikwad')]");
	
	//private static By palava1Farm=By.xpath("//android.view.View[contains(@content-desc,'palava1')]");
	//private static By palava1Farm=By.xpath("//android.view.View[contains(@content-desc,'PalavaFarm2')]");
	//private static By palava1Farm=By.xpath("//android.view.View[contains(@content-desc,'WtcFarm')]");
	
	
	public AgroPendingAdvisory(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickOnPalavaFarm()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(palava1Farm));
	}

}

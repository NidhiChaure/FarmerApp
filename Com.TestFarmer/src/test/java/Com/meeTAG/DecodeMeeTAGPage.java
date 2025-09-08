package Com.meeTAG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class DecodeMeeTAGPage extends BaseTest{

	private static By meeTAG=By.xpath("//android.widget.ImageView[@content-desc='meeTAG']");
	private static By DecodemeeTAGs =By.xpath("//android.widget.ImageView[@content-desc='Decode meeTAG']");
	private static By Onlythistime=By.xpath("//android.widget.Button[@text='Only this time']");
	private static By DecodeImage =By.xpath("(//android.widget.ImageView[@index='0'])[4]");
	private static By QRDecode =By.xpath("//android.view.View[@content-desc='QR Code']");
	private static By  code=By.xpath("//android.view.View[@content-desc='2023084911']");
	
	public DecodeMeeTAGPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnmeeTAGDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(meeTAG));
	}
	public static void clickOnDecodemeeTAGs()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(DecodemeeTAGs));
	}
	public static void clickOnOnlythistime()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Onlythistime));
	}
	public static void clickOnDecodeImage()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(DecodeImage));
	}
	
}

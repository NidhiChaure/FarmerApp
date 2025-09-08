package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AddFarmerPage extends BaseTest{
	
	private static By addFarmerwithoutaddar =By.xpath("//android.view.View[contains(@content-desc,'Register Farmer without Aadhaar')]");
	private static By profileBtn =By.xpath("//android.widget.ScrollView/android.widget.Button[1]");
	private static By GalleryBtn =By.xpath("//android.view.View[@content-desc='Gallery']");
	private static By imageBtn =By.xpath("//android.widget.ImageView[@resource-id='com.google.android.providers.media.module:id/icon_thumbnail']");
	//android.view.View[@content-desc='Gallery']
	
	public AddFarmerPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnAddFarmerwithoutaddar()
	{
	Functions.wait(1000);
		driver.findElement(addFarmerwithoutaddar).click();	
	}
	public static void clickOnProfileBtn()
	{
	Functions.wait(2000);
		driver.findElement(profileBtn).click();	
	}
	public static void clickOnGalleryBtn()
	{
	Functions.wait(2000);
		driver.findElement(GalleryBtn).click();	
	}
	public static void clickOnImageBtn()
	{
	Functions.wait(2000);
		driver.findElement(imageBtn).click();	
	}
}

package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class ProfilePage extends BaseTest{
	
	private static By profileBtn =By.xpath("//android.widget.ScrollView/android.widget.Button[1]");
	private static By galleryBtn =By.xpath("//android.view.View[@content-desc='Gallery']");
	private static By imageganesh =By.xpath("//android.widget.ImageView[@resource-id='com.google.android.providers.media.module:id/icon_thumbnail']");
	
	public ProfilePage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnprofileBtn()
	{
	Functions.wait(1000);
		driver.findElement(profileBtn).click();	
	}
	public static void clickOnGalleryBtn()
	{
	Functions.wait(1000);
		driver.findElement(galleryBtn).click();	
	}
	public static void clickOnImageBtn()
	{
	Functions.wait(1000);
		driver.findElement(imageganesh).click();	
	}
	

}

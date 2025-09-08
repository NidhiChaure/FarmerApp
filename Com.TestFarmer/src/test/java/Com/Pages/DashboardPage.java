package Com.Pages;

import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class DashboardPage extends BaseTest{
	
	private static By allowBtn=By.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']");
	private static By laterBtn=By.xpath("//android.widget.Button[@content-desc='LATER']");
	private static By humburgerMenu=By.xpath("//android.widget.Button[@content-desc='Open navigation menu']");
	private static By ManageFarmer=By.xpath("//android.widget.ImageView[@content-desc='Manage Farmers']");
	private static By AddFarmer=By.xpath("//android.widget.ImageView[@content-desc='Add Farmer']");
	
	
	public DashboardPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnAllowBtn()
	{
	Functions.wait(1000);
	Functions.click(Functions.waitforElement(allowBtn));
		
	}
	public static void clickOnLaterBtn()
	{
		//Functions.wait(4000);
		Functions.click(Functions.waitforElement(laterBtn));	
	}
	public static void clickOnHumburgerMenuBtn()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(humburgerMenu));
	}
	public static void clickOnManageFarmerBtn()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(ManageFarmer));	
	}
	public static void scrollIntoViewBtn()
	{
		Functions.wait(1000);
		Functions.scrollToElementByDescription("View Farmers");
	}
	public static void clickOnAddFarmerBtn()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(AddFarmer));
	}

}

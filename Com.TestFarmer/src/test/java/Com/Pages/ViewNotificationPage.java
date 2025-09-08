package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class ViewNotificationPage extends BaseTest{
	public static By viewNotification=By.xpath("//android.widget.ImageView[@content-desc='View Notifications']");
	public static By Notification=By.xpath("//android.view.View[@content-desc='Notifications']");
	public static By ScrollTillDate=By.xpath("(//android.view.View[contains(@content-desc,'07-Mar-2025')])[1]");
	public static By NotificationDetails =By.xpath("//android.view.View[@content-desc='Notification Detail']");
	public static By ViewBtn =By.xpath("//android.widget.Button[@content-desc='View']");
	public static By AdvisoryDetails =By.xpath("//android.view.View[@content-desc='Advisory Details']"); //scroll till last element
	public static By BackBtn =By.xpath("//android.widget.Button[@content-desc='Back']"); // two times back button click
	public static By filterBtn =By.xpath("(//android.view.View[@index='2'])[1]"); 
	public static By fromDate =By.xpath("(//android.view.View[@index='1'])[2]"); 
	public static By OKBtn1 =By.xpath("//android.widget.Button[@content-desc='OK']"); 
	public static By CancelBtn =By.xpath("//android.widget.Button[@content-desc='Cancel']"); 
	public static By EditBtn =By.xpath("//android.widget.Button[@index='0']"); 
	public static By ClearDateBtn =By.xpath("//android.widget.EditText[@index='1']"); 
	public static By OKBtn2 =By.xpath("//android.widget.Button[@content-desc='OK']");
	// To date locators
	
	public static By ToDate =By.xpath("(//android.view.View[@index='2'])[2]"); 
	public static By OKBtn3 =By.xpath("//android.widget.Button[@content-desc='OK']"); 
	public static By CancelBtn1 =By.xpath("//android.widget.Button[@content-desc='Cancel']"); 
	public static By EditBtn1 =By.xpath("//android.widget.Button[@index='0']"); 
	public static By ClearDateBtn1 =By.xpath("//android.widget.EditText[@index='1']"); 
	public static By OKBtn4 =By.xpath("//android.widget.Button[@content-desc='OK']");
	
	public static By SubmitBtn =By.xpath("//android.widget.Button[@content-desc='Submit']");
	public static By ClearFilterBtn =By.xpath("//android.widget.Button[@content-desc='Clear filter']");
	public static By filterBtn1 =By.xpath("(//android.view.View[@index='2'])[1]"); 
	
	public ViewNotificationPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void ClearDate()
	{
		Functions.wait(1000);
	   Functions.clear(Functions.waitforElement(ClearDateBtn));
	}
	public static void SendDate(String value)
	{
		Functions.wait(1000);
	   Functions.sendkeys(Functions.waitforElement(ClearDateBtn),value);
	}

}

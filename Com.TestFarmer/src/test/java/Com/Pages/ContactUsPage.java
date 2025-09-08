package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class ContactUsPage extends BaseTest{
	
	private static By contactUs=By.xpath("//android.widget.ImageView[@content-desc='Contact Us']");
	private static By ContactUsPage=By.xpath("//android.view.View[@content-desc='Contact Us']");
	
	public ContactUsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnContactUs()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(contactUs));
	}
}

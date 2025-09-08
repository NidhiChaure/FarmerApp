package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AgroAdvisoryPage extends BaseTest{
	//SwipUP and then all
		private static  By registerTicket =By.xpath("//android.widget.ImageView[contains(@content-desc,'Registered')]");
		private static  By responseType =By.xpath("//android.widget.EditText");//click and send
		private static  By AddBtn =By.xpath("(//android.view.View[@index='0'])[9]");
		private static  By GallaryBtn =By.xpath("//android.view.View[@content-desc='Gallery']");
		private static  By image =By.xpath("(//android.widget.ImageView[@index='0'])[2]");
		private static By AddfirstItem=By.xpath("//android.widget.Button[contains(@resource-id,'button_add')]");
		private static By submitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
		private static By BackBtn =By.xpath("//android.widget.Button[@content-desc='Back']");

		
		public AgroAdvisoryPage(AndroidDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		public static void clickOnRegister()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(registerTicket));
		}
		public static void clickAndSendRespons(String value)
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(responseType));
			Functions.sendkeys(Functions.waitforElement(responseType),value);
		}
		public static void clickOnAddBtn()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(AddBtn));
		}
		public static void clickOnGallery()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(GallaryBtn));
		}
		public static void clickOnImage()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(image));
		}
		public static void clickOnAddFirst()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(AddfirstItem));
		}
		public static void clickOnSubmitBtn()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(submitBtn));
		}
		
		public static void clickOnBackBtn()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(BackBtn));
		}
		

}

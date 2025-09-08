package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AdvisoryDetailsPage extends BaseTest {
	//throgh the index
		//private static By TicketNum=By.xpath("//android.widget.ImageView[@index='0']");
		private static By TicketNum=By.xpath("//android.widget.ImageView[contains(@content-desc,'Registered')]");
		private static By reviewedByagro=By.xpath("//android.widget.ImageView[contains(@content-desc,'Replied By Agronomist')]");
		private static By adDetails=By.xpath("//android.view.View[@content-desc='Advisory Details']");
		private static By BackBtn=By.xpath("//android.widget.Button[@content-desc='Back']");
		
		// Menubar click and logout
		
		private static By menubar=By.xpath("//android.widget.Button[@content-desc='Open navigation menu']");
		private static By logoutBtn=By.xpath("//android.widget.ImageView[@content-desc='Log Out']");
		private static By YesBtn=By.xpath("//android.widget.Button[@content-desc='Yes']");

		
		public AdvisoryDetailsPage(AndroidDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		public static void clickOnTicketNum()
		{
			Functions.wait(2000);
			Functions.click(Functions.waitforElement(TicketNum));
		}
		public static void clickOnReviewedBy()
		{
			Functions.wait(2000);
			Functions.click(Functions.waitforElement(reviewedByagro));
		}
		public static void clickOnBackBtn()
		{
			Functions.wait(2000);
			Functions.click(Functions.waitforElement(BackBtn));
		}
		public static void clickOnMenuBarBtn()
		{
			Functions.wait(2000);
			Functions.click(Functions.waitforElement(menubar));
		}
		public static void clickOnLogoutBtn()
		{
			Functions.wait(2000);
			Functions.click(Functions.waitforElement(logoutBtn));
		}
		public static void clickOnYesBtn()
		{
			Functions.wait(2000);
			Functions.click(Functions.waitforElement(YesBtn));
		}
}

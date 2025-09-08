package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AgroViewAdvisory extends BaseTest{
	//AgroNomist
		private static By menubar=By.xpath("//android.widget.Button[@content-desc='Open navigation menu']");
		private static By viewAdvisory=By.xpath("//android.widget.ImageView[@content-desc='View Advisory']");
		private static By PendingAdvisory=By.xpath("//android.widget.ImageView[@content-desc='Pending Advisory']");
		private static By palava1Farm=By.xpath("//android.view.View[contains(@content-desc,'palava1')]");
		
		//swipUp to see advisory
		//private static By IndexThrough=By.xpath("//android.widget.ImageView[@index='0']");
		private static  By registerTicket =By.xpath("//android.widget.ImageView[contains(@content-desc,'Registered')]");
		private static  By responseType =By.xpath("//android.widget.EditText");//click and send
		private static  By AddBtn =By.xpath("(//android.view.View[@index='0'])[9]");
		private static  By GallaryBtn =By.xpath("//android.view.View[@content-desc='Gallery']");
		private static  By image =By.xpath("(//android.widget.ImageView[@index='0'])[2]");
		private static By AddfirstItem=By.xpath("//android.widget.Button[contains(@resource-id,'button_add')]");
		private static By submitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
		private static By BackBtn =By.xpath("//android.widget.Button[@content-desc='Back']");
		//logout and menubar
		private static By menubarBtn=By.xpath("//android.widget.Button[@content-desc='Open navigation menu']");
		private static By logoutBtn=By.xpath("//android.widget.ImageView[@content-desc='Log Out']");
		private static By YesBtn=By.xpath("//android.widget.Button[@content-desc='Yes']");

		public AgroViewAdvisory(AndroidDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		public static void clickOnMenuBar()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(menubar));
		}
		public static void clickOnVieAdvisory()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(viewAdvisory));
		}
		public static void clickOnPendingAdvisory()
		{
			Functions.wait(1000);
			Functions.click(Functions.waitforElement(PendingAdvisory));
		}
}

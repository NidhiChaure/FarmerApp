package Com.AdvisoryPages;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AgroLogoutPage extends BaseTest{
	//logout and menubar
			private static By menubarBtn=By.xpath("//android.widget.Button[@content-desc='Open navigation menu']");
			private static By logoutBtn=By.xpath("//android.widget.ImageView[@content-desc='Log Out']");
			private static By YesBtn=By.xpath("//android.widget.Button[@content-desc='Yes']");

			public AgroLogoutPage(AndroidDriver driver)
			{
				PageFactory.initElements(driver, this);
			}
			
			public static void clickOnMenuBtn()
			{
				Functions.wait(1000);
				Functions.click(Functions.waitforElement(menubarBtn));
			}
			public static void clickOnLogout()
			{
				Functions.wait(1000);
				Functions.click(Functions.waitforElement(logoutBtn));
			}
			public static void clickOnYesBtn()
			{
				Functions.wait(1000);
				Functions.click(Functions.waitforElement(YesBtn));
			}
}

package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class MandiRatePage extends BaseTest{
	
	private static By mandirate=By.xpath("//android.widget.ImageView[@content-desc='Mandi Rate']");//dis,ena,click
	private static By watchlist=By.xpath("//android.view.View[@content-desc='Watchlist']");//dis
	private static By AddBtn=By.xpath("//android.widget.Button[@index='2']");//dis,ena,click
	private static By AddToWatchlist=By.xpath("//android.view.View[@content-desc='Add to watchlist']");//dis
	private static By state=By.xpath("//android.view.View[@content-desc='Please Select State']");//dis
	private static By crop=By.xpath("//android.view.View[@content-desc='Please select crop']");//dis
	private static By selectSate=By.xpath("//android.widget.Button[@content-desc='Select State']");//dis,enable,click
	private static By stateOption=By.xpath("//android.view.View[@content-desc='Maharashtra']");// scroll,dis,enable,click
	private static By SelectCrop=By.xpath("//android.widget.EditText");//dis,enable,click
	private static By cropOption=By.xpath("//android.view.View[@content-desc='Ajwan']");// scroll,dis,enable,click
	private static By continueBtn=By.xpath("//android.widget.Button[@content-desc='Continue']");//dis,ena,click
	
	// click Filter button
	private static By filterBtn=By.xpath("//android.widget.Button[@index='2']");// dis,enable,click
	private static By filterText=By.xpath("//android.view.View[@content-desc='Filter']");// dis
	private static By districtBtn=By.xpath("//android.view.View[@content-desc='District']");
	private static By mandiBtn=By.xpath("//android.view.View[@content-desc='Mandi']");// 
	private static By viraetyBtn=By.xpath("//android.view.View[@content-desc='Variety']");
	private static By gradeBtn=By.xpath("//android.view.View[@content-desc='Grade']");
	private static By ApplayBtn=By.xpath("//android.widget.Button[@content-desc='Apply']");
	private static By ResetBtn=By.xpath("//android.widget.Button[@content-desc='Reset']");
	private static By CrossBtn=By.xpath("(//android.view.View[@index='1'])[1]");
	// click on Add To Watchlist button find co-ordinate
	private static By BackBtn=By.xpath("//android.widget.Button[@content-desc='Back']");
	private static By AjwanClick=By.xpath("//android.view.View[contains(@content-desc,'Ajwan')]");//dis,ena.click
	private static By MandiRatetext =By.xpath("//android.view.View[@content-desc='Mandi Rate']");//dis
	private static By Yesterday =By.xpath("//android.widget.Button[@content-desc='Yesterday']");//dis,ena.click
	private static By YesterdayOption=By.xpath("//android.view.View[@content-desc='Yesterday']");//
	private static By GraphText=By.xpath("//android.view.View[@content-desc='Graph']");//
	private static By TableTExt=By.xpath("//android.view.View[@content-desc='Table']");//
	private static By switchBtn=By.xpath("//android.widget.Switch");//
	private static By Backbtn=By.xpath("//android.widget.Button[@content-desc='Back']");//
	// remove button co-ordinate 
	private static By RemoveItem=By.xpath("//android.view.View[@content-desc='Remove Item?']");
	private static By RemoveText=By.xpath("//android.view.View[@content-desc='Do you want to remove item from watch list?']");
	private static By YesBtn=By.xpath("//android.widget.Button[@content-desc='Yes']");
	private static By NoBtn=By.xpath("//android.widget.Button[@content-desc='No']");

	
	
	public MandiRatePage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickOnAddToWatchlist()
	{
		Functions.clickAtCoordinates(driver, 811, 1342);
	}
	
	public static void clickOnRemoveBtn()
	{
		Functions.clickAtCoordinates(driver, 1049, 380);
	}

}

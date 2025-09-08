package Com.meeTAG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class FeedbackMeeTagPage extends BaseTest{
	
	private static By meeTAG=By.xpath("//android.widget.ImageView[@content-desc='meeTAG']");
	private static By Feedback =By.xpath("//android.widget.ImageView[@content-desc='Feedback']");
	private static By FeedbackList =By.xpath("//android.view.View[@content-desc='Feedback List']");
	private static By FilterBtn =By.xpath("(//android.view.View[@index='2'])[1]");
	private static By FromDate =By.xpath("(//android.view.View[@index='1'])[2]");
	private static By EditBtn =By.xpath("//android.widget.Button[@index='0']");
	private static By  ClearBox=By.xpath("//android.widget.EditText[@index='1']");
	private static By  OKBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	private static By  ToDate=By.xpath("(//android.view.View[@index='2'])[2]");
	private static By  ResetBtn=By.xpath("//android.widget.Button[@content-desc='Reset']");
	private static By  SearchBtn=By.xpath("//android.widget.Button[@content-desc='Search']");
	

	public FeedbackMeeTagPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnmeeTAGDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(meeTAG));
	}
	public static void clickOnFeedback()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Feedback));
	}
	public static void clickOnFilterBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FilterBtn));
	}
	public static void clickOnFromDate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FromDate));
	}
	public static void clickOnEditBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EditBtn));
	}
	public static void clickOnClearBox()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ClearBox));
	}
	public static void ClearFromDateBox()
	{
		Functions.wait(500);
		Functions.clear(Functions.waitforElement(ClearBox));
	}
	public static void SendFromDate(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(ClearBox),value);
	}
	public static void clickOnOkBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(OKBtn));
	}
	public static void clickOnToDateBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ToDate));
	}
	public static void clickOnResetBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ResetBtn));
	}
	public static void clickOnSearchBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SearchBtn));
	}
	
}

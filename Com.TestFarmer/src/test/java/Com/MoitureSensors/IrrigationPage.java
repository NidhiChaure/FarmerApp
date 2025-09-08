package Com.MoitureSensors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class IrrigationPage extends BaseTest{
	
	private static By MoitureSensor=By.xpath("//android.widget.ImageView[@content-desc='Moisture Sensors']");
	private static By Irrigation=By.xpath("//android.widget.ImageView[@content-desc='Irrigation']");
	private static By FilterBtn=By.xpath("(//android.view.View[@index='2'])[1]");
	private static By SelectFarm=By.xpath("//android.widget.Button[@content-desc='Select Your Farm']");
	private static By AM1Option=By.xpath("//android.view.View[@content-desc='AM/1']");
	private static By FromDate=By.xpath("(//android.view.View[@index='2'])[2]");
	private static By ToDate=By.xpath("(//android.view.View[@index='3'])[1]");
	private static By EditBtn=By.xpath("//android.widget.Button[@index='0']");
	private static By EnterDate=By.xpath("//android.widget.EditText[@index='1']");//click clear and sendkey 25/01/25
	private static By OKBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	private static By SearchBtn=By.xpath("//android.widget.Button[@content-desc='Search']");
	private static By ClearBtn=By.xpath("//android.widget.Button[@content-desc='Clear']");//againclick on filterbtn
	private static By AddBtn=By.xpath("//android.widget.Button[@index='5']");
	private static By AddIrrigation=By.xpath("//android.view.View[@content-desc='Add Irrigation']");
	
	// Add Irrigation Page locators
	private static By SelectFarm1=By.xpath("//android.widget.Button[@content-desc='Select Your Farm']");
	private static By AM1Farm=By.xpath("//android.view.View[@content-desc='AM/1']");
	private static By IrrigationType=By.xpath("//android.widget.Button[@content-desc='Select Irrigation type']");
	private static By DripIrrigation=By.xpath("//android.view.View[@content-desc='Drip Irrigation']");
	private static By Date=By.xpath("//android.view.View[@index='3']");
	private static By FromTime=By.xpath("//android.view.View[@index='5']");
	private static By AM=By.xpath("//android.widget.RadioButton[@content-desc='AM']");
	private static By PM=By.xpath("//android.widget.RadioButton[@content-desc='PM']");
	private static By OKButton=By.xpath("//android.widget.Button[@content-desc='OK']");
	private static By ToTime=By.xpath("//android.view.View[@index='7']");
	private static By Quantity=By.xpath("//android.widget.EditText");
	private static By SubmitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
	//private static By =By.xpath("");
	
	
	public IrrigationPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnMoitureSensor()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(MoitureSensor));
	}
	public static void clickOnIrrigation()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Irrigation));
	}
	public static void clickOnFilterBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FilterBtn));
	}
	public static void SelectFarm()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectFarm));
	}
	public static void clickOnAM1Option()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AM1Option));
	}
	public static void clickOnFromDate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FromDate));
	}
	public static void SendDate(String value)
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EditBtn));
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EnterDate));
		Functions.wait(500);
		Functions.clear(Functions.waitforElement(EnterDate));
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(EnterDate),value);
	}
	public static void clickOnToDate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ToDate));
	}
	public static void clickOnOKBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(OKBtn));
	}
	public static void clickOnSearchBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SearchBtn));
	}
	public static void clickOnClearBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ClearBtn));
	}
	public static void clickOnAddBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AddBtn));
	}
	public static void SelectFarm1()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectFarm1));
	}
	public static void clickOnAM1Farm()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AM1Farm));
	}
	public static void clickOnIrrigationType()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(IrrigationType));
	}
	public static void clickOnDripIrrigation()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(DripIrrigation));
	}
	public static void clickOnDate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Date));
	}
	public static void clickOnFromTime()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FromTime));
	}
	public static void clickOnAM()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AM));
	}
	public static void clickOnPM()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(PM));
	}
	public static void clickOnOKButton()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(OKButton));
	}
	public static void clickOnToTime()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ToTime));
	}

	public static void clickOnQuantity()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Quantity));
	}
	public static void sendQuantity(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(Quantity),value);
	}
	public static void clickOnSubmitBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SubmitBtn));
	}
}

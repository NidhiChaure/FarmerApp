package Com.MoitureSensors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class FertilizerPesticidePage extends BaseTest{
	
	private static By MoitureSensor=By.xpath("//android.widget.ImageView[@content-desc='Moisture Sensors']");
	private static By Fertilizer=By.xpath("//android.view.View[@content-desc='Fertilizer / Pesticide']");
	private static By FertilizerText=By.xpath("//android.view.View[@content-desc='Fertilizer and Pesticide']");
	private static By FilterBtn=By.xpath("(//android.view.View[@index='2'])[1]");
	private static By FromDate=By.xpath("(//android.view.View[@index='1'])[2]");
	private static By ToDate=By.xpath("(//android.view.View[@index='2'])[2]");
	private static By EditBtn=By.xpath("//android.widget.Button[@index='0']");
	private static By EnterDate=By.xpath("//android.widget.EditText[@index='1']");//click clear and sendkey 25/01/25
	private static By OKBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	private static By SubmitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
	private static By ClearFilterBtn=By.xpath("//android.widget.Button[@content-desc='Clear filter']");
	private static By AddBtn=By.xpath("//android.widget.Button[@index='4']");
	
	// Add Fertilizer/Pesticides
	private static By AddFertilizer=By.xpath("//android.view.View[@content-desc='Add Fertilizer/Pesticides']");
	private static By Farmblock =By.xpath("//android.widget.Button[@content-desc='Farmblock']");
	private static By AMOption=By.xpath("//android.view.View[@content-desc='AM/1']");
	private static By CropVariety=By.xpath("//android.widget.Button[@content-desc='Crop Variety']");
	private static By Pomegranate=By.xpath("//android.view.View[@content-desc='Pomegranate - Bhagwa']");
	private static By PesticidesRadioBtn=By.xpath("//android.widget.RadioButton[@index='4']");
	private static By FertilizerRadioBtn=By.xpath("//android.widget.RadioButton[@index='2']");
	private static By Date=By.xpath("//android.view.View[@index='6']");
	private static By FiertilizerName=By.xpath("//android.widget.EditText[@index='7']");
	private static By Areacoverd=By.xpath("//android.widget.EditText[@index='8']");
	private static By QuantityOfFiertilizer=By.xpath("//android.widget.EditText[@index='9']");
	
	
	public FertilizerPesticidePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnMoitureSensor()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(MoitureSensor));
	}
	public static void clickOnFertilizer()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Fertilizer));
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
	public static void clickOnSubmitBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SubmitBtn));
	}
	public static void clickOnClearFilterBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ClearFilterBtn));
	}
	public static void clickOnAddBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AddBtn));
	}
	public static void clickOnFarmblock()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Farmblock));
	}
	public static void SelectAMOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AMOption));
	}
	public static void clickOnCropVariety()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(CropVariety));
	}
	public static void SelectPomegranate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Pomegranate));
	}
	public static void ClickOnPesticidesRadioBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(PesticidesRadioBtn));
	}
	public static void clickOnFertilizerRadioBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FertilizerRadioBtn));
	}
	public static void clickOnDate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Date));
	}
	public static void clickOnFiertilizerName()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FiertilizerName));
	}
	public static void SendFiertilizerName(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(FiertilizerName),value);
	}
	public static void clickOnAreacoverd()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Areacoverd));
	}
	public static void SendAreacoverd(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(Areacoverd),value);
	}
	public static void clickOnQuantityOfFiertilizer()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(QuantityOfFiertilizer));
	}
	public static void SendQuantityOfFiertilizer(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(QuantityOfFiertilizer),value);
	}

	
}


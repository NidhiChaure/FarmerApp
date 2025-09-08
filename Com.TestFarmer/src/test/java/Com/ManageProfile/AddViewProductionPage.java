package Com.ManageProfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class AddViewProductionPage extends BaseTest{

	private static By ManageProfile=By.xpath("//android.widget.ImageView[@content-desc='Manage Profile']");
	private static By AddViewProduction=By.xpath("//android.widget.ImageView[@content-desc='Add/View Production']");
	private static By FarmerProduction=By.xpath("//android.view.View[@content-desc='Farmer Production']");
	private static By AddBtn=By.xpath("//android.widget.Button[@index='3']");
	private static By AddCropData=By.xpath("//android.view.View[@content-desc='Add Crop Data']");
	private static By SelectCrop=By.xpath("//android.widget.Button[@content-desc='Select Crop']");
	private static By BrinjalOption=By.xpath("//android.view.View[@content-desc='Brinjal']");
	private static By SelectCropVariety=By.xpath("//android.widget.Button[@content-desc='Select Crop Variety']");
	private static By NaveenOption=By.xpath("//android.view.View[@content-desc='Naveen']");
	private static By CropYear=By.xpath("//android.widget.Button[@content-desc='Crop Year']");
	private static By yearOption=By.xpath("//android.view.View[@content-desc='2025']");
	private static By CropSeason=By.xpath("//android.widget.Button[@content-desc='Crop Season']");
	private static By KharifOption=By.xpath("//android.view.View[@content-desc='Kharif']");
	private static By QuantityInKg=By.xpath("//android.widget.EditText[@index='4']");
	private static By RateinRs=By.xpath("//android.widget.EditText[@index='5']");
	private static By SubmitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
	//android.widget.EditText[@index='4']
	
	public AddViewProductionPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnManageProfile()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ManageProfile));
	}
	public static void clickOnAddViewProduction()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AddViewProduction));
	}
	public static void clickOnAddBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AddBtn));
	}
	public static void SelectCrop()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectCrop));
	}
	public static void clickOnBrinjalOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(BrinjalOption));
	}
	public static void SelectCropVariety()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectCropVariety));
	}
	public static void clickOnNaveenOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(NaveenOption));
	}
	public static void SelectCropYear()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(CropYear));
	}
	public static void clickOnYearOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(yearOption));
	}
	public static void SelectCropSeason()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(CropSeason));
	}
	public static void clickOnKharifOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(KharifOption));
	}
	public static void clickOnQuantityInKg()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(QuantityInKg));
	}
	public static void sendQuantityInKg(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(QuantityInKg),value);
	}
	public static void clickOnRateinRs()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(RateinRs));
	}
	public static void sendRateinRs(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(RateinRs),value);
	}
	public static void clickOnSubmitBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SubmitBtn));
	}
}

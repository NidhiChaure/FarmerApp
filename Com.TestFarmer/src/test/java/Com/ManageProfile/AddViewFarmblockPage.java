package Com.ManageProfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class AddViewFarmblockPage extends BaseTest {

	private static By ManageProfile=By.xpath("//android.widget.ImageView[@content-desc='Manage Profile']");
	private static By AddViewFarmblock=By.xpath("//android.widget.ImageView[@content-desc='Add/View Farmblock']");
	private static By MyFarmblock=By.xpath("//android.view.View[@content-desc='My Farm Blocks']");
	private static By AddBtn=By.xpath("//android.widget.Button[@index='3']");
	private static By AddFarmBlock =By.xpath("//android.view.View[@content-desc='Add Farm Block']");
	private static By SubmitBtn =By.xpath("//android.widget.Button[@content-desc='SUBMIT']");
	private static By PleaseFarmblockName =By.xpath("//android.view.View[@content-desc='Please enter farmblock name']");
	private static By PleaseAcreage =By.xpath("//android.view.View[@content-desc='Please enter acreage']");
	private static By PleaseIrrigation =By.xpath("//android.view.View[@content-desc='Please Enter Area Under Irrigation']");
	private static By PleaseAddress =By.xpath("//android.view.View[@content-desc='Please enter address']");
	private static By PleaseState =By.xpath("//android.view.View[@content-desc='Please select state']");
	private static By PleaseCity =By.xpath("//android.view.View[@content-desc='Please Select City']");
	private static By PleasePincode=By.xpath("//android.view.View[@content-desc='Please Select Pincode']");
	private static By PleaseSoilType=By.xpath("//android.view.View[@content-desc='Please Select Soil Type']");
	
	// fill the details in all the fileds
	
	private static By EnterFarmblock=By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
	private static By EnterAcreage=By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
	private static By EnterUnderIrrigation=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	private static By EnterAddress=By.xpath("//android.widget.ScrollView/android.widget.EditText[5]");
	private static By SelectState=By.xpath("//android.widget.Button[@content-desc='Select State']");
	private static By Maharashtra=By.xpath("//android.view.View[@content-desc='Maharashtra']");
	private static By SelectCity=By.xpath("//android.widget.Button[@content-desc='Select City']");
	private static By Mumbai=By.xpath("//android.view.View[@content-desc='Mumbai']");
	private static By SelectPincode=By.xpath("//android.widget.Button[@content-desc='Select Pincode']");
	private static By PincodeCode=By.xpath("//android.view.View[@content-desc='400605']");
	private static By SelectSoilType=By.xpath("//android.widget.Button[@content-desc='Select Soil Type']");
	private static By BlackSoil=By.xpath("//android.view.View[@content-desc='Black Soil']");
	private static By SelectWater=By.xpath("//android.widget.Button[@content-desc='Select Source Of Water']");
	private static By Dripper=By.xpath("//android.view.View[@content-desc='Dripper']");
	private static By Remark=By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
	
	//google map locators
	
	private static By OnlyThisTime=By.xpath("//android.widget.Button[@text='Only this time']");
	private static By SelectOnMap=By.xpath("//android.widget.Button[@content-desc='Select on Map']");
	private static By GoogleMap=By.xpath("(//android.view.View[@content-desc='Google Map'])[1]");
	private static By ZoomIn=By.xpath("//android.widget.ImageView[@content-desc='Zoom in']"); // 5 times click
	private static By DoneBtn=By.xpath("//android.widget.Button[@content-desc='Done']"); 
	
//	1. 408 1287
//	2. 344 1003
//	3. 472 962
//	4. 536 1241
	
	
	public AddViewFarmblockPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnManageProfile()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ManageProfile));
	}
	public static void clickOnAddViewFarmblock()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AddViewFarmblock));
	}
	public static void clickOnAddBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AddBtn));
	}
	public static void clickOnSubmitBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SubmitBtn));
	}
	public static void clickOnFarmblock()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EnterFarmblock));
	}
	public static void sendEnterFarmblock(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(EnterFarmblock),value);
	}
	public static void clickOnAcreage()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EnterAcreage));
	}
	public static void sendEnterAcreage(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(EnterAcreage),value);
	}
	public static void clickOnUnderIrrigation()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EnterUnderIrrigation));
	}
	public static void sendEnterUnderIrrigation(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(EnterUnderIrrigation),value);
	}
	public static void clickOnAddress()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EnterAddress));
	}
	public static void sendEnterAddress(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(EnterAddress),value);
	}
	public static void clickOnStateDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectState));
	}
	public static void SelectMaharashtra()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Maharashtra));
	}
	public static void clickOnCityDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectCity));
	}
	public static void SelectMumbai()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Mumbai));
	}
	public static void clickOnPincodeDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectPincode));
	}
	public static void SelectPincodeCode()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(PincodeCode));
	}
	public static void clickOnSoilTypeDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectSoilType));
	}
	public static void SelectBlackSoil()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(BlackSoil));
	}
	public static void clickOnWaterDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectWater));
	}
	public static void SelectDripper()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Dripper));
	}
	public static void clickOnRemark()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Remark));
	}
	public static void sendRemark(String value)
	{
		Functions.wait(500);
		Functions.sendkeys(Functions.waitforElement(Remark),value);
	}
	public static void clickOnSelectOnMap()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectOnMap));
	}
	public static void clickOnOnlyThisTime()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(OnlyThisTime));
	}
	public static void clickOnZoomIn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(ZoomIn));
	}
	public static void clickOnFirstPoint()
	{
		Functions.wait(1000);
		Functions.clickAtCoordinates(driver,408,1287);
	}
	public static void clickOnSecondPoint()
	{
		Functions.wait(1000);
		Functions.clickAtCoordinates(driver,344,1003);
	}
	public static void clickOnThirdPoint()
	{
		Functions.wait(1000);
		Functions.clickAtCoordinates(driver,472,962);
	}
	public static void clickOnForthPoint()
	{
		Functions.wait(1000);
		Functions.clickAtCoordinates(driver,536,1241);
	}
	public static void clickOnDoneBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(DoneBtn));
	}
}

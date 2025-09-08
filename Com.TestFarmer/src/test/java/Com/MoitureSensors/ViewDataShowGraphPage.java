package Com.MoitureSensors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class ViewDataShowGraphPage extends BaseTest{

	private static By MoitureSensor=By.xpath("//android.widget.ImageView[@content-desc='Moisture Sensors']");
	private static By ViewDataShowGraph=By.xpath("//android.widget.ImageView[@content-desc='View Data - Show Graph']");
	private static By MoistourText=By.xpath("//android.view.View[@content-desc='Moisture Sensors']");
	private static By selectFarmAM1=By.xpath("//android.widget.Button[contains(@content-desc,'AM/1')]");
	private static By palava1option=By.xpath("//android.view.View[contains(@content-desc,'palava1 - node 1')]");
	private static By selectPalava1=By.xpath("//android.widget.Button[@content-desc='palava1 node 1']");
	private static By AM1Option=By.xpath("//android.view.View[contains(@content-desc,'AM/1')]");
	
	private static By ViewWeature=By.xpath("//android.view.View[contains(@content-desc,'VIEW WEATHER')]");
	private static By WeatureDetails=By.xpath("//android.view.View[@content-desc='Weather Details']");
	private static By BackBtn=By.xpath("//android.widget.Button[@content-desc='Back']");
	private static By SelectDay=By.xpath("//android.widget.Button[@content-desc='Day']");
	private static By Weekoption=By.xpath("//android.view.View[@content-desc='Week']");
	private static By SelectWeek=By.xpath("//android.widget.Button[@content-desc='Week']");
	private static By MonthOption=By.xpath("//android.view.View[@content-desc='Month']");
	private static By TableSwitch=By.xpath("//android.widget.Switch");
	private static By Chart=By.xpath("//android.view.View[@content-desc='Chart']");
	private static By Table=By.xpath("//android.view.View[@content-desc='Table']");
	
	
	public ViewDataShowGraphPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickOnMoitureSensor()
	{
		Functions.click(Functions.waitforElement(MoitureSensor));
	}
	public static void clickOnViewDataShowGraph()
	{
		Functions.click(Functions.waitforElement(ViewDataShowGraph));
	}
	public static void clickOnselectFarmAM1()
	{
		Functions.click(Functions.waitforElement(selectFarmAM1));
	}
	public static void clickOnPalava1Option()
	{
		Functions.click(Functions.waitforElement(palava1option));
	}
	public static void clickOnselectPalava1()
	{
		Functions.click(Functions.waitforElement(selectPalava1));
	}
	public static void clickOnAM1Option()
	{
		Functions.click(Functions.waitforElement(AM1Option));
	}
	public static void clickOnViewWeature()
	{
		Functions.click(Functions.waitforElement(ViewWeature));
	}
	public static void clickOnBackBtn()
	{
		Functions.click(Functions.waitforElement(BackBtn));
	}
	public static void SelectDay()
	{
		Functions.click(Functions.waitforElement(SelectDay));
	}
	public static void clickOnWeekoption()
	{
		Functions.click(Functions.waitforElement(Weekoption));
	}
	public static void SelectWeek()
	{
		Functions.click(Functions.waitforElement(SelectWeek));
	}
	public static void clickOnMonthOption()
	{
		Functions.click(Functions.waitforElement(MonthOption));
	}
	public static void clickOnTableSwitch()
	{
		Functions.click(Functions.waitforElement(TableSwitch));
	}
	
}

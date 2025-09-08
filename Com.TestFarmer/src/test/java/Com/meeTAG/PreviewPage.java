package Com.meeTAG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class PreviewPage extends BaseTest{
	
	private static By meeTAG=By.xpath("//android.widget.ImageView[@content-desc='meeTAG']");
	private static By Preview =By.xpath("//android.widget.ImageView[@content-desc='Preview']");
	private static By PreviewText =By.xpath("//android.view.View[@content-desc='Preview']");
	private static By FPO=By.xpath("//android.widget.Button[@content-desc='FPO']");
	private static By MaanbhumiAgro=By.xpath("//android.view.View[@content-desc='Maanbhumi Agro Producer Company Limited']");
	private static By Crop=By.xpath("//android.widget.Button[@content-desc='Crop']");
	private static By Mango=By.xpath("//android.view.View[@content-desc='Mango']");
	private static By SelectCropVariety=By.xpath("//android.widget.Button[@content-desc='Select Crop Variety']");
	private static By AlphonsoMango=By.xpath("//android.view.View[@content-desc='Alphonso Mango']");
	private static By Packhouse=By.xpath("//android.widget.Button[@content-desc='Packhouse']");
	private static By TestPackhouse=By.xpath("//android.view.View[@content-desc='Test Packhouse']");
	private static By FarmBlock=By.xpath("//android.widget.Button[@content-desc='FarmBlock']");
	private static By palava1farm=By.xpath("//android.view.View[@content-desc='palava1']");
	private static By PackageDate=By.xpath("//android.widget.ScrollView/android.view.View[2]");
	private static By EditBtn=By.xpath("//android.widget.Button[@index='0']");
	private static By ClearBox=By.xpath("//android.widget.EditText[@index='1']");
	private static By OkBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	private static By PreviewBtn =By.xpath("//android.widget.Button[@content-desc='PREVIEW']");
	
	public PreviewPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnmeeTAGDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(meeTAG));
	}
	public static void clickOnPreviewDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Preview));
	}
	public static void clickOnFPODropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FPO));
	}
	public static void clickOnMaanbhumiAgro()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(MaanbhumiAgro));
	}
	public static void clickOnCropDropdown()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Crop));
	}
	public static void clickOnMangoOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Mango));
	}
	public static void clickOnSelectCropVariety()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(SelectCropVariety));
	}
	public static void clickOnAlphonsoMangoOption()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(AlphonsoMango));
	}
	public static void clickOnPackhouse()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(Packhouse));
	}
	public static void clickOnTestPackhouse()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(TestPackhouse));
	}
	public static void clickOnFarmBlock()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(FarmBlock));
	}
	public static void clickOnPalava1farm()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(palava1farm));
	}
	public static void clickOnPackageDate()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(PackageDate));
	}
	public static void clickOnEditBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(EditBtn));
	}
	public static void clearAndSendDate(String value)
	{
		Functions.wait(500);
		Functions.clear(Functions.waitforElement(ClearBox));
		Functions.sendkeys(Functions.waitforElement(ClearBox), value);
	}
	public static void clickOnOkBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(OkBtn));
	}
	public static void clickOnPreviewBtn()
	{
		Functions.wait(500);
		Functions.click(Functions.waitforElement(PreviewBtn));
	}

}

package Com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class SoilTestingPage extends BaseTest {
	
	public static By SoilTesting=By.xpath("//android.view.View[@content-desc='Soil Testing']");
	public static By collectSoil=By.xpath("//android.view.View[@content-desc='Collect Soil Sample']");
	//public static By FPOCompany=By.xpath("//android.view.View[@content-desc='FPO/Company Soil Test Mapping']");
	public static By soilData=By.xpath("//android.view.View[@content-desc='Soil Sample Data']");
	public static By SelectDate=By.xpath("//android.view.View[@content-desc='Please select date ']");
	
	// buttons locators
	public static By clear=By.xpath("//android.widget.Button[@content-desc='Clear']");
	public static By Select=By.xpath("//android.widget.Button[@content-desc='Select']");
	
	// from and to date locators
	public static By FromDate =By.xpath("(//android.view.View[@index='0'])[6]"); //from date
	public static By ToDate=By.xpath("(//android.view.View[@index='0'])[7]");  // To date
	public static By OkBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	public static By CancelBtn=By.xpath("//android.widget.Button[@content-desc='Cancel']");
	
	//editbutton locators
	public static By EditBtn=By.xpath("//android.widget.Button[@index='0']");
	public static By ClearDate=By.xpath("//android.widget.EditText[@index='1']");
	public static By OkBtn1=By.xpath("//android.widget.Button[@content-desc='OK']");
	
	// FPO/company soil test mapping
    public static By SoilTesting1=By.xpath("//android.view.View[@content-desc='Soil Testing']");
	public static By FPOCompany=By.xpath("//android.view.View[@content-desc='FPO/Company Soil Test Mapping']");
	public static By soilTestMapping=By.xpath("//android.view.View[@content-desc='Soil Test Mapping']");
	public static By SelectFPO=By.xpath("//android.widget.EditText");
	public static By selectfertilizer=By.xpath("//android.view.View[@content-desc='Saini Fertilizers']");
	public static By submitBtn =By.xpath("//android.widget.Button[@content-desc='Submit']");
	
	
	public SoilTestingPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
   public static void clickOnDate()
   {
	Functions.wait(1000);
	Functions.click(Functions.waitforElement(ClearDate));
 }
   public static void clearOnDate()
   {
	Functions.wait(1000);
	Functions.clear(Functions.waitforElement(ClearDate));
 }
   public static void SendDate(String value)
   {
	Functions.wait(1000);
	Functions.sendkeys(Functions.waitforElement(ClearDate),value);
 }
	
}

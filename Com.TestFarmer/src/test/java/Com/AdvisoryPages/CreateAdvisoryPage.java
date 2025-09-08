package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;

public class CreateAdvisoryPage extends BaseTest{
	
	private static By camera=By.xpath("//android.widget.ScrollView/android.view.View[4]");
	private static By onlythisBtn=By.xpath("//android.widget.Button[@text='Only this time']");
	private static By cameraBtn=By.xpath("//android.widget.ImageView[@content-desc='Shutter']"); //android.widget.ImageView[@content-desc='Shutter']
	private static By doneRightBtn=By.xpath("//android.widget.ImageButton[@content-desc='Done']");//android.widget.ImageButton[@content-desc='Done']
	
	private static By onlythis=By.xpath("//android.widget.Button[@text='Only this time']");
	private static By Remark=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]"); //click and send remark
	private static By selectCrop=By.xpath("//android.widget.Button[@content-desc='Select Crop']"); //click 
	private static By sweetBasil=By.xpath("//android.view.View[@content-desc='Sweet Basil']"); //click
	
	private static By cropVariety=By.xpath("//android.widget.Button[@content-desc='Select Crop Variety']"); //click
	private static By DemoBasil =By.xpath("//android.view.View[@content-desc='Demo Basil As Variety']"); //click
	private static By submitBtn=By.xpath("//android.widget.Button[@content-desc='Submit']");
	
	
	public CreateAdvisoryPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public static void clickOnCamera()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(camera));
	}
	public static void clickOnOnlyThisBtn()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(onlythisBtn));
	}
	public static void clickOnCameraBtn()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(cameraBtn));
	}
	public static void clickOnDoneBtn()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(doneRightBtn));	
	}
	public static void clickOnOnlyThis()
	{
		Functions.wait(2000);
		WebElement ele= driver.findElement(By.xpath("//android.widget.TextView[@text='Allow MeeroLink to access this device’s location?']"));
		System.out.println(ele.getText());
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(onlythis));

	}
	public static void clickAndSendRemark(String value)
	{
		Functions.wait(4000);
		Functions.click(Functions.waitforElement(Remark));
		Functions.wait(2000);
		Functions.sendkeys(Functions.waitforElement(Remark),value);
	}
	public static void clickOnSelectCrop()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(selectCrop));	
	}
	public static void clickOnSweetBasil()
	{
		Functions.click(Functions.waitforElement(sweetBasil));	
	}
	public static void clickOnCropVariety()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(cropVariety));	
	}
	public static void clickOnDemoBasil()
	{
		Functions.click(Functions.waitforElement(DemoBasil));	
	}
	public static void clickOnSubmitBtn()
	{
		Functions.click(Functions.waitforElement(submitBtn));	
	}
	
	
}

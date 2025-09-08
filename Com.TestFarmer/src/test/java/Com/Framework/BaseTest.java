package Com.Framework;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class BaseTest {
	
	public static DesiredCapabilities caps;
	public static URL url;
	public static AndroidDriver<WebElement>  driver;
	public static ExtentSparkReporter spark;
	public static ExtentReports extent;
	public static ExtentTest test;

	//@BeforeMethod
	//@Test
	public static void Set_Up() throws MalformedURLException {
		caps = new DesiredCapabilities();
		caps.setCapability("appium:platformName", "Android"); 
		caps.setCapability("appium:platformVersion", "15"); 
		caps.setCapability("appium:deviceName", "Medium Phone API 35");
		caps.setCapability("appium:udid", "emulator-5554"); 
		caps.setCapability("appium:automationName", "UiAutomator2"); 
		caps.setCapability("app", "C:\\Users\\NidhiChaure\\Downloads\\app-release1.apk");
		url = new URL("http://127.0.0.1:4723/");
		 driver = new AndroidDriver(url, caps);

		System.out.println("DONE");
	
	}

	@BeforeSuite
	public static void startExtentReport()
	{
		String date=new SimpleDateFormat("dd_MMMM_yyyy").format(new Date());
		String time=new SimpleDateFormat("_HH_mm_ss").format(new Date());
		String path=System.getProperty("user.dir")+File.separator+"Reports"+File.separator+"HTMLReport"+File.separator+"MeeroFarmerTest"+date+time+".html";
		spark=new ExtentSparkReporter(path);
		extent=new ExtentReports();
		extent.attachReporter(spark);
		// test =extent.createTest("");
		
	}

	@AfterSuite
	public static void endtExtentReport() {
		extent.flush();
	}
	
	
	//@Test
	public void test1() throws Exception {
		System.out.println("success");
		Thread.sleep(8000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='Skip']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='Choose Your Preferred Language']"));
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Continue']")).click();
		//android.view.View[@content-desc="Let's start with your Login Id"]           //verify
		//android.widget.EditText                                              //click and send mobile number
		//android.widget.Button[@content-desc='PROCEED']                          //click on proceed button
//		2)284 1997
//		6)453 1997
//      5)623 1997
//		5)792 2002
		//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button'] // allow btn click
		//android.widget.Button[@content-desc='Open navigation menu']  //click on menubar
		//android.widget.ImageView[@content-desc='Manage Farmers'] //click on manage farmer
		//android.widget.ImageView[@content-desc='Add Farmer']  click on add farmer
		//android.view.View[contains(@content-desc,'Register Farmer without Aadhaar')] //click on without
		//android.widget.ScrollView/android.widget.Button[1] //profile click
		//android.view.View[@content-desc='Gallery']     //click on gallery
		//android.widget.ImageView[@resource-id='com.google.android.providers.media.module:id/icon_thumbnail'] //image click ganpatibapa
		//android.widget.Button[@content-desc='FPO '] //click on fpo
		//android.view.View[@content-desc='ANISH FARMS'] //click on 
		//android.widget.Button[contains(@content-desc,'Salutation')] //click on salutaion
		//android.view.View[@content-desc='Ms.'] //click on ms
		//android.widget.ScrollView/android.widget.EditText[1] //click and send firstname
		//android.widget.ScrollView/android.widget.EditText[2] //click and send middle
		//android.widget.ScrollView/android.widget.EditText[3] //click on lastname
		//android.widget.ScrollView/android.widget.RadioButton[2] //click on radio btn female
		//android.widget.Button[@content-desc='Please Select Education Level'] //click on education
		//android.view.View[@content-desc='Graduation 1'] //click on graduation
		//android.widget.ScrollView/android.view.View[11] //click on DOB
		
		//android.view.View[contains(@content-desc,'Select date')]/android.view.View/android.widget.Button // edit btn click
		//android.widget.EditText[@index='1'] //date clear
		//android.widget.EditText[@index='1'] // send date
		
		
		
		
	
		Thread.sleep(8000);
		Functions.enterDigitsUsingCoordinates(driver);
		
		// dashboard page locators
		Thread.sleep(8000);
		driver.findElement(By.xpath("//android.widget.Button[@text='Allow']")).click();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='LATER']")).click();	
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Open navigation menu']")).click();	
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Manage Farmers']")).click();
		Functions.wait(6000);
		Functions.scrollToElementByDescription("View Farmers");
		Functions.wait(3000);
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='View Farmers']")).click();	
		Functions.wait(3000);
		//Add button
		driver.findElement(By.xpath("(//android.widget.Button[@index='2'])[2]")).click();// add button
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Add Farmer Without Aadhaar']")).click();//without aadhar
		Functions.wait(3000);
		
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[1]")).click();//profile picture click
		driver.findElement(By.xpath("//android.view.View[@content-desc='Gallery']")).click();
		Functions.wait(10000);
		driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.google.android.providers.media.module:id/icon_thumbnail']")).click();		
		
		Functions.wait(5000);
		driver.findElement(By.xpath("//android.widget.Button[@index='1']")).click();//salutations
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='Miss.']")).click();//miss
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[1]")).click();//firstname
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[1]")).sendKeys("kiran");//firstname
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[2]")).click();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[2]")).sendKeys("ramesh");//middlename
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[3]")).click();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[3]")).sendKeys("joshi");//lastname
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.RadioButton[2]")).click();//radiobutton female
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Please Select Education Level']")).click();//education level
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='Graduation 1']")).click();//graduation
		Functions.wait(3000);
		
		driver.findElement(By.xpath("//android.widget.ScrollView/android.view.View[11]")).click();//calender click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@index='0']")).click();//edit button click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.EditText[@index='1']")).clear();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.EditText[@index='1']")).sendKeys("11/24/1999");
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='OK']")).click();
		Functions.wait(3000);
		
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[5]")).click();
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[5]")).sendKeys("At ghansoli");//street1 sendkeys
		Functions.wait(3000);
		
		Functions.scrollToElementByDescription("Submit");//scrollinto submit
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[1]")).click();//state click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='Maharashtra']")).click();// maharashtra click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[2]")).click();//city click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='Kalyan']")).click();//kalyan click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.Button[3]")).click();//pincode click
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.view.View[@content-desc='400006']")).click();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[3]")).click();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[3]")).sendKeys("7645638364");//mobile number
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[4]")).click();//alternate number
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[4]")).sendKeys("9878655432");//alternate number
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[6]")).click();
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.ScrollView/android.widget.EditText[6]")).sendKeys("1.2");//total acerage
		Functions.wait(3000);
		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Submit']")).click();//submit button
		
	
		

	}

}

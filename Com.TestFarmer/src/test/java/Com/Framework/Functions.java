package Com.Framework;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;

import static java.time.Duration.ofSeconds;


import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Screen;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;
import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

import Com.Framework.Functions;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.events.api.general.JavaScriptEventListener;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class Functions extends BaseTest{

	public static void wait(int wait)
	{
		try {
			Thread.sleep(wait);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	public static  MobileElement scrollToElementByDescription(String descriptionValue) {
		try {

			return (MobileElement) driver.findElement(
					MobileBy.AndroidUIAutomator(
							"new UiScrollable(new UiSelector().scrollable(true))" +
									".scrollIntoView(new UiSelector().description(\"" + descriptionValue + "\"));"
							)
					);
		} catch (Exception e) {
			throw new RuntimeException("Element with description '" + descriptionValue + "' not found!", e);
		}

	}

	public static String scrollToElementByTextContainsAndGetText(String textContainsValue) {
		try {
			// Scroll to the element where the text contains the specified substring
			MobileElement element = (MobileElement) driver.findElement(
					MobileBy.AndroidUIAutomator(
							"new UiScrollable(new UiSelector().scrollable(true))" +
									".scrollIntoView(new UiSelector().textContains(\"" + textContainsValue + "\"));"
							)
					);

			// Retrieve and return the text of the element
			return element.getText();
		} catch (Exception e) {
			throw new RuntimeException("Element containing text '" + textContainsValue + "' not found or not accessible!", e);
		}
	}



	public static void enterDigitsUsingCoordinates(AppiumDriver driver) {
		// Define the coordinates for each box
		int[][] boxCoordinates = {
				{284, 1997}, // Box 1 coordinates (x, y)
				{449, 1992}, // Box 2 coordinates (x, y)
				{614, 1992}, // Box 3 coordinates (x, y)
				{788, 1983}  // Box 4 coordinates (x, y)
		};

		// Digits to enter in each box
		String[] digits = {"2", "6", "5", "5"};

		// Create a TouchAction instance
		TouchAction<?> touchAction = new TouchAction<>(driver);

		for (int i = 0; i < boxCoordinates.length; i++) {
			// Tap on the box using its coordinates
			touchAction.tap(PointOption.point(boxCoordinates[i][0], boxCoordinates[i][1])).perform();

			// Enter the digit in the tapped box
			driver.getKeyboard().sendKeys(digits[i]);
		}
	}


	public static String getScreenshot() {
		TakesScreenshot tc=(TakesScreenshot)driver;
		String base64code=tc.getScreenshotAs(OutputType.BASE64);
		return base64code;	
	}

	public static WebElement waitForElement(By ele) {

		WebElement element = null;
		WebDriverWait wait = new WebDriverWait(driver, 50);

		try {
			element = wait.until(ExpectedConditions.presenceOfElementLocated(ele));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(ele));
			// System.out.println("Element is clickable using : elementToBeClickable");

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("locator not found");
			//			saveResult("locator not found", "");

		}
		return element;


	}

	public static void Mob_click(WebElement ele)
	{
		ele.click();
	}
	public static void Mob_clear(WebElement ele)
	{
		ele.clear();
	}
	public static void Mob_Sendkeys(WebElement ele,String value)
	{
		ele.sendKeys(value);
	}

	public static void scrollUpElement(String Xpath) {

		while (true) {
			try {
				new WebDriverWait(driver, 5).until(ExpectedConditions.presenceOfElementLocated(By.xpath(Xpath)));
				break;
			} catch (Exception e) {
				System.out.println("Scrolling....");
				swipUp1(driver);
			}
		}

	}

	public static void swipUp1(AndroidDriver driver) {
		final Dimension size = driver.manage().window().getSize();
		int starty = (int) (size.height * 0.8);
		int endy = (int) (size.height * 0.3);
		int startx = size.width / 2;

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startx, starty));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(
				finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startx, endy));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));

	}
	public static Map<String, String> getDataFromSheet(String testCaseNo) {

		Connection connect = null;
		Fillo fillo = null;

		Map<String, String> allData = new HashMap();

		try {
			fillo = new Fillo();
			String sheetPath = System.getProperty("user.dir") + File.separator + "Test Data" + File.separator
					+ "Data Sheet.xlsx";
			connect = fillo.getConnection(sheetPath);

			String Query = "Select * from Sheet1 where Test_case='" + testCaseNo + "' and Run_Status='Y'";
			Recordset recordset = connect.executeQuery(Query);
			ArrayList<String> columnNames = recordset.getFieldNames();

			while (recordset.next()) {

				// String testCase = recordset.getField("Test_case");

				// if (testCase.equalsIgnoreCase(testCaseNo)) {
				for (int i = 0; i < columnNames.size(); i++) {
					allData.put(columnNames.get(i), recordset.getField(columnNames.get(i)));
				}
				// }
			}
			recordset.close();
			connect.close();
		} catch (FilloException e) {
			e.printStackTrace();
		}
		return allData;
	}

	public static WebElement waitforElement(By ele) {

		WebElement element = null;
		WebDriverWait wait = new WebDriverWait(driver, 50);

		try {
			element = wait.until(ExpectedConditions.presenceOfElementLocated(ele));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(ele));
			// System.out.println("Element is clickable using : elementToBeClickable");

		} catch (Exception e) {
			e.printStackTrace();
			//saveResult("locator not found", "");

		}

		return element;

	}

	public static void sendkeys( WebElement ele, String value)
	{
		ele.sendKeys(value);
	}
	public static void JS_sendkeys( WebElement ele, String value)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='"+value+"'", ele);
	}

	public static void click( WebElement ele)
	{
		ele.click();
	}
	public static void JS_click( MobileElement ele)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", ele);
	}
	public static void clear( WebElement ele)
	{
		ele.clear();
	}
	public static void JS_Clear( WebElement ele)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=''", ele);
	}

	public static void scrollUpInBottomSheet(AppiumDriver driver) {
		// Get coordinates for swipe
		WebElement	 bottomSheet = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Swipe up to see advisories')]")); // Replace with actual ID

		int startX = bottomSheet.getLocation().getX() + (bottomSheet.getSize().getWidth() / 2);
		int startY = bottomSheet.getLocation().getY() + (int) (bottomSheet.getSize().getHeight() * 0.8);
		int endY = bottomSheet.getLocation().getY() + (int) (bottomSheet.getSize().getHeight() * 0.2);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Collections.singletonList(swipe));
	}

	public static void swipeUpUntilElementVisible(AppiumDriver driver) {
		//		       
		System.out.println("swip up");
		Functions.wait(8000);
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 490, 2258));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 490, 985));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Collections.singletonList(swipe));


	}    

	
	 public static boolean isElementEnabled(WebDriver driver, By locator, String elementName) {
	        try {
	            WebElement element = driver.findElement(locator);
	            boolean isEnabled = element.isEnabled();
	            System.out.println("Element '" + elementName + "' is " + (isEnabled ? "enabled" : "disabled"));
	            return isEnabled;
	        } catch (Exception e) {
	            System.out.println("Element '" + elementName + "' not found: " + e.getMessage());
	            return false;
	        }
	    }
	
	 public static boolean isElementDisplayed(WebDriver driver, By locator, String elementName) {
	        try {
	            WebElement element = driver.findElement(locator);
	            boolean isDisplayed = element.isDisplayed();
	            System.out.println("Element '" + elementName + "' is " + (isDisplayed ? "displayed" : "not displayed"));
	            return isDisplayed;
	        } catch (Exception e) {
	            System.out.println("Element '" + elementName + "' not found: " + e.getMessage());
	            return false;
	        }
	    }
	
	 public static boolean isElementClickable(WebDriver driver, By locator, int timeoutInSeconds, String elementName) {
	        try {
	            WebDriverWait wait = new WebDriverWait( driver, 50);
	            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
	            System.out.println("Element '" + elementName + "' is clickable.");
	            return true;
	        } catch (Exception e) {
	            System.out.println("Element '" + elementName + "' is not clickable within " + timeoutInSeconds + " seconds: " + e.getMessage());
	            return false;
	        }
	    }
	
	
	
	 public static void clickAtCoordinates(AndroidDriver driver, int x, int y) {
	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
	        Sequence tap = new Sequence(finger, 1);

	        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
	        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Collections.singletonList(tap));
	    }
		
		 public static void sendKeysAtCoordinates(AndroidDriver driver, int x, int y, String text) {
		        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
		        Sequence tap = new Sequence(finger, 1);

		        // Move to the specified coordinates
		        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
		        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		        // Perform the tap action to focus the input field
		        driver.perform(Collections.singletonList(tap));

		        // Send the text input
		        driver.getKeyboard().sendKeys(text);
		    }
		 
		 
		 public static void ScrollTopElemnet()
			{
				test=extent.createTest("TC_054");
				Functions.wait(2000);
				WebElement element = driver.findElement(MobileBy.AndroidUIAutomator(
					    "new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList().scrollIntoView(new UiSelector().description(\"Please Select Crop\"))"));
			     test.info("scroll Up Please Select Crop");
			}
		
	
	public static void SikuliHelper() throws FindFailed  
	{
		Screen screen =new Screen();
		org.sikuli.script.Pattern pat=new org.sikuli.script.Pattern("C:\\Users\\NidhiChaure\\Pictures\\QR1.PNG");
		screen.wait(pat,5000);
		screen.click();
	}
	
	
	
	
	
	

}














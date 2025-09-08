package Com.AdvisoryPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;
import io.appium.java_client.android.AndroidDriver;

public class AditonalAdvisoryPage extends BaseTest{

	private static By Crop=By.xpath("(//android.widget.Button[contains(@content-desc,'Select Crop')])[1]");
	private static By Grappes=By.xpath("//android.view.View[@content-desc='Grapes']");
	private static By CropVariety=By.xpath("//android.widget.Button[contains(@content-desc,'Select Crop Variety')]");
	private static By blackGrapes=By.xpath("//android.view.View[@content-desc='Black Grapes']");

	private static By cropStage=By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
	//plantation date
	private static By PlantaionDate=By.xpath("//android.widget.ScrollView/android.view.View[1]/android.view.View");
	private static By EditBtn=By.xpath("//android.widget.Button[@index='0']");
	private static By clearDate=By.xpath("//android.widget.EditText[@index='1']");
	private static By cancelBtn=By.xpath("//android.widget.Button[@content-desc='Cancel']");
	private static By OkBtn=By.xpath("//android.widget.Button[@content-desc='OK']");
	//plantation distance
	private static By plantDistance=By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
	// no.of plant or acre
	private static By NoOfAcare=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	//canopy level
	private static By radioBtn=By.xpath("//android.widget.ScrollView/android.widget.RadioButton[2]");
	//    Avrage plant height
	private static By AvrageHeight=By.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
	private static By selectDisease=By.xpath("//android.view.View[@content-desc='Selected Disease']");
	
	// plant Diameter
	private static By plantDiameter=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	// please enter No. of fruits or flower/plant
	private static By FruitsAndFlower=By.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
	// color of leaves
	private static By colorofLeaves=By.xpath("//android.widget.Button[contains(@content-desc,'Color of Leaves')]");
	private static By darkGreen=By.xpath("//android.view.View[@content-desc='Dark Green']");
	
	// stress condition
	private static By StressCondition=By.xpath("//android.widget.Button[contains(@content-desc,'Stress Condition')]");
	private static By water=By.xpath("//android.view.View[@content-desc='Excess Water']");
	// stress level
	private static By Stresslevel=By.xpath("//android.widget.Button[@content-desc='Stress Level']");
	private static By medium=By.xpath("//android.view.View[@content-desc='Medium']");
	
	// Disease Name and pest anme
	
	private static By diseaseName=By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
	private static By level1=By.xpath("(//android.widget.Button[@content-desc='Level'])[1]");
	private static By selectMedium=By.xpath("//android.view.View[@content-desc='Medium']");
	private static By AddBtn=By.xpath("//android.widget.ScrollView/android.widget.Button[5]");
	
	//      deleteBtn     (//android.widget.Button[@index='0'])[3]
			
	private static By PestName=By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
	private static By level2=By.xpath("(//android.widget.Button[@content-desc='Level'])[2]");
	private static By selectLow=By.xpath("//android.view.View[@content-desc='Low']");
	private static By AddBtnPest=By.xpath("//android.widget.ScrollView/android.widget.Button[7]");
	// deleteBtn   (//android.widget.Button[@index='0'])[4]
	
	// FruitsQuality
	private static By FruitsQuality=By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
	private static By OverAllPlantHealth=By.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
	
	
			

	

	
	public AditonalAdvisoryPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public static void clickOnCrop()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Crop));
	}
	public static void clickOnGrapes()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Grappes));
	}
	public static void clickOnCropStage()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(cropStage));
	}
	public static void sendCropStage(String value)
	{
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(cropStage),value);
	}
	public static void sendPlantationDate(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(PlantaionDate));
		test.info("click on the plantation date");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(EditBtn));
		test.info("click on Edit button");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(clearDate));
		test.info("click on the Enter date");
		Functions.wait(1000);
		Functions.clear(Functions.waitforElement(clearDate));
		test.info("clear the today's date");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(clearDate),value);

	}
	public static void sendPlantationDistance(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(plantDistance));
		test.info("click on the Plant Distance");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(plantDistance),value);
	}
	public static void sendNumOfAcre(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(NoOfAcare));
		test.info("click on Number of Plan/Acre");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(NoOfAcare),value);
	}
	public static void sendAvrageheight(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(AvrageHeight));
		test.info("click on the Avrage plant Height");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(AvrageHeight),value);
	}
	public static void sendPlantDiameter(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(plantDiameter));
		test.info("click on the Plant Diameter");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(plantDiameter),value);
	}
	public static void sendFruitsAndFlower(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(FruitsAndFlower));
		test.info("click on the Number of fruits and flower");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(FruitsAndFlower),value);
	}
	public static void clickOnColorOfLeaves()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(colorofLeaves));
		test.info("click on the color of leaves");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(darkGreen));
		test.info("click on the Dark Green");
	}
	public static void clickOnStressCondition()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(StressCondition));
		test.info("click on the Strees Condition");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(water));
		test.info("click on the Water");
	}
	public static void clickOnStreslevel()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(Stresslevel));
		test.info("click on the Stress Level");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(medium));
		test.info("click on the Medium");
	}
	
	public static void clickAndSendDiseaseName(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(diseaseName));
		test.info("click on the Diease Name");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(diseaseName),value);
		test.info("Send  the Diease Name");
	}
	public static void clickOnLevel1()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(level1));
		test.info("click on the Level1");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(selectMedium));
		test.info("select medium");
	}
	public static void clickAndSendPestName(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(PestName));
		test.info("click on the Pest Name");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(PestName),value);
		test.info("Send  the Pest Name");
	}
	public static void clickOnLevel2()
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(level2));
		test.info("click on the Level2");
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(selectLow));
		test.info("select Low");
	}
	
	public static void clickAndSendFruitQuality(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(FruitsQuality));
		test.info("click on the Fruit Quality");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(FruitsQuality),value);
		test.info("Send  the Fruits Quality");
	}
	public static void clickAndSendOverAllPlantHealth(String value)
	{
		Functions.wait(1000);
		Functions.click(Functions.waitforElement(OverAllPlantHealth));
		test.info("click on the over all plant Health");
		Functions.wait(1000);
		Functions.sendkeys(Functions.waitforElement(OverAllPlantHealth),value);
		test.info("Send  the over all plant Health");
	}

}

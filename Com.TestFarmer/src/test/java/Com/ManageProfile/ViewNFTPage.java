package Com.ManageProfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Com.Framework.BaseTest;
import Com.Framework.Functions;

public class ViewNFTPage extends BaseTest{
	
	private static By ManageProfile=By.xpath("//android.widget.ImageView[@content-desc='Manage Profile']");
	private static By ViewNft=By.xpath("//android.widget.ImageView[@content-desc='View NFT']");
	private static By NFTText=By.xpath("(//android.view.View[@content-desc='NFT'])[1]");
	private static By ViewExplorer=By.xpath("//android.widget.Button[@content-desc='View on Explorer']");
	
	public ViewNFTPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public static void clickOnManageProfile()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(ManageProfile));
	}
	public static void clickOnViewNFT()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(ViewNft));
	}
	public static void clickOnViewExplorer()
	{
		Functions.wait(2000);
		Functions.click(Functions.waitforElement(ViewExplorer));
	}
}

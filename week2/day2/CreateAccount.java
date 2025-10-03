package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class CreateAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Launch Chrome
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("Guest");
		ChromeDriver driver=new ChromeDriver(opt);
		
		//Load the URL
		driver.get("http://leaftaps.com/opentaps/control/main");
		
		//Login
      driver.findElement(By.id("username")).sendKeys("DemoCSR");
      driver.findElement(By.id("password")).sendKeys("crmsfa");
      driver.findElement(By.className("decorativeSubmit")).click();
      
      //Click on CRM/SFA
      driver.findElement(By.linkText("CRM/SFA")).click();
      
      //Click on Accounts
      driver.findElement(By.linkText("Accounts")).click();
      
      //Click on Create Account
      driver.findElement(By.linkText("Create Account")).click();
      
      //Entering accountName
      driver.findElement(By.id("accountName")).sendKeys("TestLeafTester6");
      
      //Entering Description
      driver.findElement(By.name("description")).sendKeys("Selenium Automation Tester");
      
      //Select the Industry
      WebElement industry=driver.findElement(By.name("industryEnumId"));
      Select industryOption=new Select(industry);
      industryOption.selectByVisibleText("Computer Software");
      
      //Select Ownership
      WebElement ownership=driver.findElement(By.name("ownershipEnumId"));
      Select ownershipOption=new Select(ownership);
      ownershipOption.selectByVisibleText("S-Corporation");
      
      //Select source
      WebElement source=driver.findElement(By.id("dataSourceId"));
      Select sourceOption=new Select(source);
      sourceOption.selectByValue("LEAD_EMPLOYEE");
      
      //Select marketing campaign
      WebElement marketingCampaign =driver.findElement(By.id("marketingCampaignId"));
      Select marketingCampaignOption=new Select(marketingCampaign);
      marketingCampaignOption.selectByIndex(6);
      
      //Select State
      WebElement state=driver.findElement(By.id("generalStateProvinceGeoId"));
      Select stateOption =new Select(state);
      stateOption.selectByValue("TX");
      
      //Click on Submit button
      driver.findElement(By.className("smallSubmit")).click();
      
      //Get the title and print
      String acctName = driver.findElement(By.xpath("//span[contains(text(), 'TestLeafTester')]")).getText();
      String acctNameText = acctName.split(" ")[0];
      System.out.println(acctNameText);
      
      //CLose the driver
      driver.quit();
	}

}

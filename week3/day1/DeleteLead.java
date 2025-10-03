package week3.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebElement;


public class DeleteLead {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Launch Chrome
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("Guest");
		ChromeDriver driver=new ChromeDriver(opt);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Load the URL and maximize the window
		driver.get("http://leaftaps.com/opentaps/");
		driver.manage().window().maximize();
		
		//Login
	      driver.findElement(By.id("username")).sendKeys("DemoSalesManager");
	      driver.findElement(By.id("password")).sendKeys("crmsfa");
	      driver.findElement(By.className("decorativeSubmit")).click();
	      
	      //click on CMR/SFA
	      driver.findElement(By.linkText("CRM/SFA")).click();
	      
	      //Click on Leads
	      driver.findElement(By.linkText("Leads")).click();
	      
	      driver.findElement(By.linkText("Find Leads")).click();
	      
	      driver.findElement(By.xpath("//span[contains(text(),'Phone')]")).click();
	      
	      driver.findElement(By.name("phoneNumber")).sendKeys("97218");
	      driver.findElement(By.xpath("//button[contains(text(),'Find Leads')]")).click();
	      
	      WebElement leadID=driver.findElement(By.linkText("10625"));
	      String str=leadID.getText();
	      System.out.println(str);
	      leadID.click();
	      driver.findElement(By.linkText("Delete")).click();
	      
	      driver.findElement(By.linkText("Find Leads")).click();
	      
	      driver.findElement(By.name("id")).sendKeys(str);
	      
	      driver.findElement(By.xpath("//button[contains(text(),'Find Leads')]")).click();
	      
	      WebElement msg=driver.findElement(By.xpath("//div[text()='No records to display']"));
	      String result=msg.getText();
	      System.out.println(result);
	      driver.quit();
	      
	      
	      
	      

	}

}

package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CreateLead {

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
      
      //click on CMR/SFA
      driver.findElement(By.linkText("CRM/SFA")).click();
      
      //Click on Leads
      driver.findElement(By.linkText("Leads")).click();
      
      //Click on Create leads
	  driver.findElement(By.linkText("Create Lead")).click();
	  
	  //Enter company name
	  driver.findElement(By.id("createLeadForm_companyName")).sendKeys("TestLeaf");
	  
	  //Enter First name and Last name
	  driver.findElement(By.id("createLeadForm_firstName")).sendKeys("Arun");
	  driver.findElement(By.id("createLeadForm_lastName")).sendKeys("Kumar");
	  
	  //Enter Title
	  driver.findElement(By.id("createLeadForm_generalProfTitle")).sendKeys("Tester");
	  
	  //Click on submit
	  driver.findElement(By.className("smallSubmit")).click();
	  
	  //Get the title and print
	  String Str = driver.findElement(By.id("viewLead_generalProfTitle_sp")).getText();
	  
	  System.out.println("The title is "+Str);
	  
	  //Close the driver
	  driver.quit();
      
      
	}

}

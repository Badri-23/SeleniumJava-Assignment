package week3.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class EditLead {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Launch Chrome
				ChromeOptions opt=new ChromeOptions();
				opt.addArguments("Guest");
				ChromeDriver driver=new ChromeDriver(opt);
				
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
			      
			      //Click on Create leads
				  driver.findElement(By.linkText("Create Lead")).click();
				  
				  //Enter company name by xpath
				  driver.findElement(By.xpath("//input[@id='createLeadForm_companyName']")).sendKeys("TestLeafTesting");
				  
				  //Enter first name
				  driver.findElement(By.xpath("//input[@id='createLeadForm_firstName']")).sendKeys("Saravana");
				  
				  //Enter Last name
				  driver.findElement(By.xpath("//input[@id='createLeadForm_lastName']")).sendKeys("Kumar");
				  
				  //Enter first name(local)
				  driver.findElement(By.xpath("//input[@id='createLeadForm_firstNameLocal']")).sendKeys("Jeeva");
				  
				//Enter Title
				  driver.findElement(By.id("createLeadForm_generalProfTitle")).sendKeys("Tester");
				  
				  //Enter Department name
				  driver.findElement(By.id("createLeadForm_departmentName")).sendKeys("QA");
				  
				  //Enter Description
				  driver.findElement(By.id("createLeadForm_description")).sendKeys("This is for Testing");
				  
				  //Enter email
				  driver.findElement(By.id("createLeadForm_primaryEmail")).sendKeys("saravanasample@mail.com");
				  
				  //Enter state/Province
				  
				  WebElement state=driver.findElement(By.id("createLeadForm_generalStateProvinceGeoId"));
				  Select stateOption=new Select(state);
				  stateOption.selectByVisibleText("New York");
				  
				  //Click on submit
				  driver.findElement(By.className("smallSubmit")).click();
				  
				  //Click on edit button
				  driver.findElement(By.linkText("Edit")).click();
				  
				  //Clear Description
				 driver.findElement(By.id("updateLeadForm_description")).clear();
				  
				  //Fill important note
				  driver.findElement(By.id("updateLeadForm_importantNote")).sendKeys("Testing this");
				  
				  //Click on update
				  driver.findElement(By.xpath("//input[@value='Update']")).click();
				  
				//Get the title and print
				  String Str = driver.findElement(By.id("viewLead_generalProfTitle_sp")).getText();
				  
				  System.out.println("The title is "+Str);
				  
				  //Close the driver
				  driver.quit();
			      
				  
				  
				  
				  
				  
				  
				  
				  
				  
				  
	}

}

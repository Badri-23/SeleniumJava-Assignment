package week2.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookReg {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//Pre Requirements
		ChromeDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://en-gb.facebook.com/");
		driver.manage().window().maximize();
		
		
		//Clicking on Create new account
		driver.findElement(By.linkText("Create new account")).click();
		
		//Enter the First name
		driver.findElement(By.name("firstname")).sendKeys("Samplefirstname");
		
		//Enter the Surname
		driver.findElement(By.name("lastname")).sendKeys("Samplelastname");
		
		
		//Select Day
		WebElement dobDate=driver.findElement(By.id("day"));
		Select day=new Select(dobDate);
		day.selectByIndex(10);
		
		//Select Month
		WebElement dobMonth=driver.findElement(By.id("month"));
		Select month=new Select(dobMonth);
		month.selectByValue("10");
		
		//Select Year
		WebElement dobYear=driver.findElement(By.id("year"));
		Select year=new Select(dobYear);
		year.selectByVisibleText("1999");
		
		//Gender
		driver.findElement(By.xpath("//label[text()='Male']")).click();
		
		//Enter mail 
		driver.findElement(By.name("reg_email__")).sendKeys("sampleuser@gmail.com");
		
		//Enter Password
		driver.findElement(By.id("password_step_input")).sendKeys("mypassword");
		
		//Submit
		driver.findElement(By.name("websubmit")).click();
		
		//Close the driver
		driver.quit();
	

	}

}

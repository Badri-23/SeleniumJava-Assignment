package week3.day2;

public class LoginTestData extends TestData
{
    
	public String enterUsername(String uname)
	{
		return uname;
		
	}
	public String enterPassword(String pwd)
	{
		return pwd;
	}
	
	public static void main(String[] args) {
		
		//Object creation for child class
		LoginTestData childObj=new LoginTestData();
		
		System.out.println("Using child object");
		System.out.println("------");
		
		//Accessing the child and parent methods ,variables using child object
		
		childObj.enterCredentials();
		
		System.out.println(childObj.enterUsername("sampleuser"));
		System.out.println(childObj.enterPassword("samplepwd"));
		
		childObj.navigateToHomePage();
		
		
		//Accessing parent variable using child object
		
		System.out.println("Reference number is "+childObj.refkey);
		
		System.out.println("------");
		
		//Object creation for parent class
		
		TestData parentObj=new TestData();
		
		System.out.println("Using parent object");
		System.out.println("------");
		
		//Accessing the parent methods and variables using parent object
		
		parentObj.enterCredentials();
		parentObj.navigateToHomePage();
		System.out.println(parentObj.refkey);
	}

}

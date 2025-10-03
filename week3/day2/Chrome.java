package week3.day2;

public class Chrome extends Browser{
	public void OpenIncognito()
	{
		System.out.println("Chrome opened in incognito");
	}
	public void clearCache()
	{
		System.out.println("Caches are cleared");
	}
	public static void main(String[] args) {
		Browser b=new Chrome();
		Chrome c=new Chrome();
		System.out.println("Calling using child object");
		System.out.println("-------------");
		c.openURL();
		c.closeBrowser();
		c.navigateBack();
		c.OpenIncognito();
		c.clearCache();
		
		System.out.println("-------------");
		
		System.out.println("Calling using parent object");
		System.out.println("-------------");
		b.openURL();
		b.closeBrowser();
		b.navigateBack();
		
		
	}

}

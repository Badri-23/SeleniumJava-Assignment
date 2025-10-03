package week3.day2;

public class WebElement {
	
	protected String inputText;
	
	public void click()
	{
		System.out.println("The Button is clicked successfully from webelement class");
	}
   public void setText(String text)
   {
	  inputText=text;
   }
}

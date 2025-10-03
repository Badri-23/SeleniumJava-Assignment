package week3.day2;

public class checkBoxButton extends Button{
       public void clickCheckButton()
       {
    	   System.out.println("Checbox succesfully selected");
		
	}
       
       public static void main(String[] args) {
		     checkBoxButton checkBoxObj=new checkBoxButton();
		   checkBoxObj.click();
		   checkBoxObj.submit();
		   checkBoxObj.clickCheckButton();
		     
		     
	}
}

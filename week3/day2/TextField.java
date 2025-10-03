package week3.day2;

public class TextField extends WebElement{
	
      public void getText()
      {
    	  System.out.println("Text value gathered in TextField Class is"+" "+inputText);
      }
      
      public static void main(String[] args) {
		TextField textobj=new TextField();
		textobj.setText("Google");
		textobj.getText();
	}

}

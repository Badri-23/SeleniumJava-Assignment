package week3.day2;

public class RadioButton extends Button{
	public void SelectRadioButton() {
		System.out.println("Radio Button selected successfully");
		
	}
	public static void main(String[] args) {
		RadioButton radioObj=new RadioButton();
		radioObj.click();
		radioObj.submit();
		radioObj.SelectRadioButton();
	}

}

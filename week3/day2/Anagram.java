package week3.day2;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text1 = "stops";
		String text2 = "potss";
		int l1=text1.length();
		int l2=text2.length();
		char text1arr[]=text1.toCharArray();
		char text2arr[]=text2.toCharArray();
		if(l1!=l2)
		{
			System.out.println("The given strings are not Anagram");
			System.exit(0);
		}
		Arrays.sort(text2arr);
		Arrays.sort(text1arr);
		Boolean flag=Arrays.equals(text1arr, text2arr);
		
	if(flag==true)
	{
		
	System.out.println("The given strings are Anagram");
	}
	else 
	{

	System.out.println("The given strings are not Anagram");
	}
	
	}
}
		
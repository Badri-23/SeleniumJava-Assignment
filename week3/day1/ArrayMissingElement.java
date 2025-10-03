package week3.day1;

import java.util.Arrays;

public class ArrayMissingElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int str[]= {1,4,3,2,8,6,7};
		Arrays.sort(str);
		for (int i=0;i<str.length-1;i++)
		{
			if(i+1!=str[i])
			{
				System.out.println("The missing element is "+(i+1));
				break;
			}
		}
		

	}

}

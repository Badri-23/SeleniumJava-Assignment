package week1.day2;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=232,ReversedNum = 0;
	    for(int i=num;i>0;)
		{
		 int rem=i%10;
		 ReversedNum =ReversedNum*10+rem;
		 i=i/10;
		 
		}
	    if(ReversedNum==num)
	    {
	    	System.out.println("The number is a palindrome");
	    }
	    else
	    {
	    	System.out.println("The number is not a palindrome");
	    }
	    
		

	}

}

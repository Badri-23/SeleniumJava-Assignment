package week1.day2;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int range=8,prev=0,current=1,sum;
		for (int i=0;i<range;i++)
		{
			System.out.println(prev);
			sum=prev+current;
			prev=current;
			current=sum;
		}
	}

}

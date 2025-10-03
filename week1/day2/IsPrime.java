package week1.day2;

public class IsPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=73,flag=0;
		for (int i=2;i<73;i++)
		{
			if (num%i==0)
			{
				flag=1;
				break;
			}
		}
		if (flag==0)
		{
			System.out.println("Number is Prime");
		}
		else
		{
			System.out.println("Number is not Prime");
		}

	}

}

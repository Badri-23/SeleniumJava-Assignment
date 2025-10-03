package week3.day2;

public class OddIndexToUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String test="changeme";
		char testarr[]=test.toCharArray();
		for(int i=1;i<testarr.length;i++)
		{
			if(i%2==1)
			{
				testarr[i]=Character.toUpperCase(testarr[i]);
			}
		}
		
		String result=new String(testarr);
		System.out.println(result);
		

	}

}

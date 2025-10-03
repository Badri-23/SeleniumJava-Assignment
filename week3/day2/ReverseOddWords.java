package week3.day2;

public class ReverseOddWords {
	
	public String reverseWordsFunctionality(String str)
	{
		
		char[] originalChars=str.toCharArray();
		char[] reversedChars = new char[originalChars.length];
		 
		for(int i = 0; i < originalChars.length; i++)
		{
			reversedChars[i]=originalChars[originalChars.length-1-i];
		}
		
		String result=new String(reversedChars);
		return result;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String test = "I am a software tester";
		String words[]=test.split(" ");
		ReverseOddWords objR =new ReverseOddWords();
		int l=words.length;
		String reversedWords[]=new String[l];
		for(int i=0;i<words.length;i++)
		{
			if(i%2==1)
			{
				reversedWords[i]=objR.reverseWordsFunctionality(words[i]);
			}
			else 
			{
				reversedWords[i]=words[i];
			}
		}
		
		for (int i=0;i<reversedWords.length;i++)
		{
	       System.out.print(reversedWords[i]+" ");
		}

	}

}

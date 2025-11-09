package String;

public class VowelCharAndConsonantChar {
	


		public static void main(String[] args)
		{
		String str="welcome";
		String consonant="";
		String vowel="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch >='a' && ch<='z') 
			{
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				vowel+= ch + " ";
				else
				{
					consonant+= ch + " ";
				}
			
			
		}
			
		}
		System.out.println(vowel);
		System.out.println(consonant);
		}
		      
		
		



}

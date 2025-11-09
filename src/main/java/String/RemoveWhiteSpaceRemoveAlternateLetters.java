package String;

public class RemoveWhiteSpaceRemoveAlternateLetters {

	public static void main(String[] args) {
		String str="I am learning Java";
		String removeWhiteSpace="";
		String alternate="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch!= ' ')
			{
				removeWhiteSpace=removeWhiteSpace+ch;
			}
		}
			for(int i=0;i<removeWhiteSpace.length();i++)
			{
				if(i%2==0)
				{
					alternate=alternate+removeWhiteSpace.charAt(i);
				}
			}
			System.out.println(removeWhiteSpace);
			System.out.println(alternate);
		

	}

}

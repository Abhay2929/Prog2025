package String;

public class RemoveAlternateLetters {

	public static void main(String[] args) {
		String str="welcome";
		String alternate = "";  // will store alternate letters
        String removed = "";    // will store removed letters
		for(int i=0;i<str.length();i++)
		{
			if(i%2==0)
			{
				alternate=alternate+str.charAt(i)	;
			}
			else
			{
				removed=removed+str.charAt(i);
			}
		}
		System.out.println(alternate);
		System.out.println(removed);
	}

}

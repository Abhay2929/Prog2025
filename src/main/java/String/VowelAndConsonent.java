package String;

public class VowelAndConsonent {

	public static void main(String[] args) {
		String str="programming";
		
		str=str.toLowerCase();
		
		int vowelCount = 0;
        int consonantCount = 0;
        
        for(int i=0;i<str.length();i++)
        {
        	char ch = str.charAt(i);
        	
        	if(ch>='a' && ch<='z')
        	{
        		if(ch=='a'|| ch=='e' || ch=='i' || ch=='o'|| ch=='u')
        			 vowelCount++;
        	
        	else
        	 {
                consonantCount++;
            }
        }
        }
        System.out.println("Vowels: " + vowelCount);
        System.out.println("Consonants: " + consonantCount);
    

	}

}

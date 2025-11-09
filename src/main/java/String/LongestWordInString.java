package String;

public class LongestWordInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		   String str = "Today madam will teach English";
		   String longest="";
		   for(String word: str.split(" "))
		   {
			   if(word.length()>longest.length())
			   {
				   longest = word;
			   }
		   }
		   System.out.println("Longest word: " + longest);
	        System.out.println("Length: " + longest.length());
	}

}

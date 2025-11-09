package String;

public class LetterCountInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "Java 123 Programming!";

	        int letterCount = 0;

	        for (char ch : str.toCharArray()) {
	            if (Character.isLetter(ch)) {
	                letterCount++;
	            }
	        }

	        System.out.println("Total letters: " + letterCount);

	}

}
/*this is a built-in Java method that checks whether a character is a letter (a–z, A–Z, and even letters from other alphabets like é, ü, ß, Ω, etc.).
 * without using inbuilt method
 *  if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                letter++;
 */

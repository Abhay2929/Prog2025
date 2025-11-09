package String;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "madam".toLowerCase();
		boolean isPalindrome = true;

		for (int i = 0; i < str.length() / 2; i++) {
		    if (str.charAt(i) != str.charAt(str.length() - i - 1)) {
		        isPalindrome = false;
		        break;
		    }
		}
		System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");

		/*
		 * Example:

When i = 0 in "madam", index is 5 - 0 - 1 = 4 → last char 'm'.

When i = 1, index is 5 - 1 - 1 = 3 → 'a'.


		 */

	}

}

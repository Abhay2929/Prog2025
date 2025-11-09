package String;

public class StringPalindromeStringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "madam".toLowerCase();
		String reversed = new StringBuilder(str).reverse().toString();
		System.out.println(str.equals(reversed) ? "Palindrome" : "Not Palindrome");

	}

}

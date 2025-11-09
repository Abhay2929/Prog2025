package AllBasicProg;

public class NumberIsPalindrome {


		public static void main(String[] args)
		{
		int a=121;
		 int original = a;    // store the original number
	     int reversed = 0;
	     while (a != 0) {
	         int digit = a % 10;           // get last digit
	         reversed = reversed * 10 + digit; // build reversed number
	         a = a / 10;                   // remove last digit
	     }

	     if (original == reversed) {
	         System.out.println(original + " is a palindrome.");
	     } else {
	         System.out.println(original + " is not a palindrome.");
	     }
		}
		      
		}
		





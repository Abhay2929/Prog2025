package Array;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int num = 12345;
	        int rev = 0;

	        while (num != 0) {
	           // int digit = num % 10;    // get last digit
	            rev = rev * 10 + num%10;  // add it to reverse
	            num = num / 10;          // remove last digit
	        }

	        System.out.println("Reversed Number: " + rev);

	}

}

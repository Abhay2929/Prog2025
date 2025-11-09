package Array;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int num = 12345;
	        int sum = 0;

	        while (num != 0) {
	            int digit = num % 10;   // get last digit
	            sum += digit;           // add digit to sum
	            num = num / 10;         // remove last digit
	        }

	        System.out.println("Sum of digits: " + sum);

	}

}

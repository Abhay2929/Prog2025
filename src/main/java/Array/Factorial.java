package Array;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int num = 5;
	        long fact = 1;
	        int i = 1;

	        while (i <= num) {
	            fact *= i;
	            i++;
	        }

	        System.out.println("Factorial of " + num + " = " + fact);

	}

}

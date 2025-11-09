package Array;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 10;  // print first 10 terms
        int a = 0, b = 1;

        System.out.print("Fibonacci Series: " + a + " " + b);

        for (int i = 2; i < n; i++) {
            int c = a + b;   // next number
            System.out.print(" " + c);
            a = b;   // move forward
            b = c;
        }
	}

}

package AllBasicProg;

public class FibonacciSeries {

	public static void main(String[] args) {
		int num=12;
		 int first = 0, second = 1;
		 System.out.print("Fibonacci Series: " + first + " " + second);
		 
		 for(int i=2;i<num;i++)
		 {
			 int next=first+second;
			 first = second;   // shift
	         second = next;
	         System.out.print(" " + next);
		 }
		
	}

}

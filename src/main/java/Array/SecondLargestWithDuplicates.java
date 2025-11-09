package Array;

public class SecondLargestWithDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   int[] arr = {10, 20, 30, 40, 50, 50};

	        int first = Integer.MIN_VALUE;
	        int second = Integer.MIN_VALUE;

	        for (int num : arr) {
	            if (num > first) {
	                second = first;
	                first = num;
	            } else if (num > second) {
	                second = num;
	            }
	        }

	        System.out.println("Largest: " + first);
	        System.out.println("Second largest (with duplicates): " + second);

	}

}

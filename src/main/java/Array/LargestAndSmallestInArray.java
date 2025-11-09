package Array;

public class LargestAndSmallestInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int[] arr = {25, 10, 5, 99, 45, 3, 88};

	        int largest = arr[0];
	        int smallest = arr[0];

	        for (int i = 1; i < arr.length; i++) {
	        	//We already assumed the first element (arr[0]) is both the largest and smallest
	            if (arr[i] > largest) {
	                largest = arr[i];
	            }
	            if (arr[i] < smallest) {
	                smallest = arr[i];
	            }
	        }

	        System.out.println("Largest: " + largest);
	        System.out.println("Smallest: " + smallest);

	}

}

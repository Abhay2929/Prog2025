package Array;
import java.util.*;


public class DescendingOrderArrayUsingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   int[] arr = {11, 12, 13, 14, 10, 11, 12, 18, 17, 18, 10};

	        // Convert int[] to ArrayList<Integer>
	        ArrayList<Integer> list = new ArrayList<>();
	        for (int num : arr) {
	            list.add(num);
	        }

	        // Sort in descending order
	        Collections.sort(list, Collections.reverseOrder());

	        // Print
	        System.out.println("Descending order: " + list);

	}

}

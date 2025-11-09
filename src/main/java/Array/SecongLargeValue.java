package Array;
import java.util.*;

public class SecongLargeValue {

	public static void main(String[] args) {
		
		 int[] arr = {10, 20, 30, 40, 50, 50};
		 
		 TreeSet<Integer> set=new TreeSet<Integer>();
		/* This creates a TreeSet of integers.

		 A TreeSet:

		 Automatically sorts elements in ascending order.

		 Does not allow duplicates — so repeated values are filtered out.
		 */
		 for(int ar:arr)
		 {
			 set.add(ar);
		 }
		 set.pollLast();  // removes highest
		 if (!set.isEmpty()) {
	            System.out.println("Second highest: " + set.last());
	        } else {
	            System.out.println("Not enough elements.");
	        }
		 


	}

}

package Array;

import java.util.Arrays;
import java.util.Collections;

public class ShortArrayInDecendingOrder {

	public static void main(String[] args) {
		Integer[] arr= {11,12,13,14,10,11,12,18,17,18,10};
		Arrays.sort(arr,Collections.reverseOrder());
		System.out.println(arr.toString());
		
	}

}

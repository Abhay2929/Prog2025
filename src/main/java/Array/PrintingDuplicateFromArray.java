package Array;

import java.util.HashSet;

public class PrintingDuplicateFromArray {

	public static void main(String[] args) {
		
		int[] arr= {1,2,2,4,9,0,0,8};
		HashSet hs=new HashSet();
		for(int ar:arr)
		{

			if(!hs.add(ar))
			{
				System.out.println(ar);
			}
		}
				

	}

}

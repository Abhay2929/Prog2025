package Array;

import java.util.ArrayList;
import java.util.List;

public class EvenOddInArray {

	public static void main(String[] args) 
	{
	

		int[] arr= {11,12,13,14,10,11,12,18,17,18,10};
		
		List Evenno=new ArrayList();
        List<Integer> oddNumbers = new ArrayList<>();

		for(int newno:arr)
		{
			if(newno%2==0)
			{
				 Evenno.add(newno);
			}
			else
			{
				oddNumbers.add(newno);
			}
		}
		 System.out.println("Even Numbers: " + Evenno);
	     System.out.println("Odd Numbers: " + oddNumbers);
	}

}

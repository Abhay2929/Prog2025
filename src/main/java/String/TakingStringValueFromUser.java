package String;

import java.util.Scanner;

public class TakingStringValueFromUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.nextLine();
		
		String result="";
		for(char c: str.toCharArray())
		{
			if(result.indexOf(c)==-1)
			{
				result+=c;
			}
		}
		System.out.println(result);



	}

}

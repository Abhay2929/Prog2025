package String;
import java.util.Scanner;

public class RemovingDuplicateLetter {

	public static void main(String[] args) {
		String str="programming";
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

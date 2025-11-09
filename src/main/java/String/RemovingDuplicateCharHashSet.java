package String;

import java.util.HashSet;

public class RemovingDuplicateCharHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="programming";
		HashSet<Character> ch=new HashSet<>();
		String result="";
		for(char c: str.toCharArray())
		{
			if(ch.add(c))
			{
				result+=c;
			}
		}
		System.out.println(result);

	}

}

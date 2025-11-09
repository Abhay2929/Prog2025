package String;
import java.util.*;
import java.util.Arrays;
import java.util.HashSet;


public class CountStringLetters {

	public static void main(String[] args) {
		String str="programming";

		List<Character> list=new ArrayList();
		for (char ch : str.toCharArray()) 
		{
            list.add(ch);
		}
		 // Check frequency using Collections.frequency
        for (char ch : new HashSet<>(list))
        {  // unique characters only
            System.out.println(ch + " → " + Collections.frequency(list, ch));
        }
	}

}

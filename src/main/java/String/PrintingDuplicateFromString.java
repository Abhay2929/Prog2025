package String;
import java.util.*;
import java.util.Arrays;
import java.util.HashSet;

public class PrintingDuplicateFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		   String str = "programming";
			HashSet hs=new HashSet();
			HashSet res=new HashSet();
			for(char s:str.toCharArray())
			{
				if(!hs.add(s))
				{
					res.add(s);
				}
			}
			System.out.println(res);
		}
		

	}
	/*p → not in seen → add → seen = {p}

	r → not in seen → add → seen = {p, r}

	o → add → seen = {p, r, o}

	g → add → seen = {p, r, o, g}

	r → already in seen → add to duplicates = {r}

	a → add → seen = {p, r, o, g, a}

	m → add → seen = {p, r, o, g, a, m}

	m → already in seen → add to duplicates = {r, m}

	i → add → seen = {p, r, o, g, a, m, i}

	n → add → seen = {p, r, o, g, a, m, i, n}

	g → already in seen → add to duplicates = {r, m, g}
	 * 
	 * 
	 */
	



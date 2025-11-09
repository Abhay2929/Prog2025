package Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MargeTwoListAndSort {

	public static void main(String[] args) {
	
		ArrayList<String> names=new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Abhi");
		names.add("Adm");
		names.add("Runu");
		
		 //print names which are ending with a  and in upper case
   	 Stream.of("Abhijeeta","Abhi","Rahul","Adom","Dupa").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
   	 .forEach(s->System.out.println(s));
   	
   	 List<String> names1=Arrays.asList("Abhijeeta","AZbhi","Rahul","Adom","Dupa");
   	 names1.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEachOrdered(s->System.out.println(s));
   	 
   	Stream<String> newStream= Stream.concat(names.stream(), names1.stream());
   	 
   	 

	}

}

package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class PrintNamesShoetedWay {
	
	  @Test
	     public void streamMap()
	     {
	    	 //print names which are ending with a  and in upper case
	    	 Stream.of("Abhijeeta","Abhi","Rahul","Adom","Dupa").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
	    	 .forEach(s->System.out.println(s));
	    	
	    	 List<String> names=Arrays.asList("Abhijeeta","AZbhi","Rahul","Adom","Dupa");
	    	 names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEachOrdered(s->System.out.println(s));
	     }

}

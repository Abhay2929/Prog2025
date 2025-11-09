package Streams;
import java.util.ArrayList;
import java.util.stream.*;

import org.testng.annotations.Test;


public class Test1 {
	
	//count the number of names starting with alphabet A in list
	@Test
	
	public void regular()
	{
	ArrayList<String> names=new ArrayList<String>();
	names.add("Abhijeet");
	names.add("Don");
	names.add("Abhi");
	names.add("Adam");
	names.add("Run");
	int count=0;
	for(int i=0;i<names.size();i++)
	{
		String actual=names.get(i);
		if(actual.startsWith("A"))
		{
			count++;
		}
	}
	System.out.println(count);
	
	}
	@Test
	public void streaFilter()
	{
		ArrayList<String> names=new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Abhi");
		names.add("Adam");
		names.add("Run");
		
		long count=names.stream().filter(s->s.startsWith("A")).count();
		System.out.println("Names starting with A: " + count);
		long d=Stream.of("Abhijeet","Abhi","Rahul","Adom","Dupa").filter(s->
		{
			s.startsWith("A");
			return true;
		}).count();
		System.out.println(d);
		//print all the names with array list
		names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));

	}
	
     @Test
     public void streamMap()
     {
    	 //print names which are ending with a  and in upper case
    	 Stream.of("Abhijeeta","Abhi","Rahul","Adom","Dupa").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
    	 .forEach(s->System.out.println(s));
    	 
     }
}

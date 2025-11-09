package Streams;

import java.util.ArrayList;

public class FindingStartWithA {

	public static void main(String[] args) {
		
		ArrayList<String> names=new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Abhi");
		names.add("Adam");
		names.add("Run");
		
		long count=names.stream().filter(s->s.startsWith("A")).count();
		System.out.println("Names starting with A: " + count);
	
	}

}

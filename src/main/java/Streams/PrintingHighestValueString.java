package Streams;

import java.util.stream.Stream;

public class PrintingHighestValueString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Stream<String> nameStream = Stream.of("Abhijeet", "Abhi", "Rahul", "Adom", "Dupa");

	        // Apply filter and count names with length > 4
	        long count = nameStream.filter(s -> s.length() > 4).count();

	        System.out.println("Names with length > 4: " + count);
	        
	        // Print names with length > 4
	        Stream.of("Abhijeet", "Abhi", "Rahul", "Adom", "Dupa")
	              .filter(s -> s.length() > 4)
	              .forEach(s -> System.out.println("Filtered name: " + s));
	}

}

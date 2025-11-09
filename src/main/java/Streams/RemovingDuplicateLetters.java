package Streams;

import java.util.stream.Collectors;

public class RemovingDuplicateLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub  
		String str = "programming";

        String result = str.chars()
                .distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());

        System.out.println("Without duplicates: " + result);

	}

}

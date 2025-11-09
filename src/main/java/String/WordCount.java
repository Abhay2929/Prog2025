package String;

public class WordCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "Java is fun to learn";

	        // Trim removes extra spaces at start/end
	        String[] words = str.trim().split("\\s+");
	        /*
	         * Splits the string into parts using one or more whitespace characters as the delimiter.

\\s in regex = any whitespace (space, tab, newline).

+ means one or more occurrences.

This ensures multiple spaces are treated as one separator.


	         */

	        System.out.println("Word count: " + words.length);

	}

}

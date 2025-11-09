package String;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class NamesStartWithA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		String[] Names = {"Alice", "Bob", "Andrew", "Michael", "Anita", "Alex","Alex"};
		List<String> name=new ArrayList<String>();
		//HashSet name=new HashSet(); //if we have commn names this will not work
		for(String str:Names )
		{
			name.add(str);
			if(str.startsWith("A"))
			{
				System.out.println(str);
			}

		}

		
		

	}

}

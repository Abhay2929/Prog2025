package ArraysList;
import java.util.ArrayList;
public class MyArrayList {

	public static void main(String[] args) {
		ArrayList ar=new ArrayList();
		ar.add(1);
		ar.add("abc");
		ar.add(2);
		ar.add(2);
		ar.add(0);
		ar.add("cab");
		System.out.println("ArratList"+ar.size());
		System.out.println("Printing ArrayList"+ ar);
		ar.remove(0);
		System.out.println(ar);
		ArrayList ar1=new ArrayList();
		ar1.add("abc");
		ar1.add(0);
		ar.removeAll(ar1);
		System.out.println(ar);
	}

}

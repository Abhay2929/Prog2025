package Super;

public class AccessUsingSuper extends SuperExample {

	
		String colour="black";
		void printcolor()
		{
		System.out.println(super.colour);
		}
		void eat()
		{
			System.out.println("eating bread");
		}
		void work()
		{
			super.eat();
		}
		public static void main(String[] args) 
		{
			
			AccessUsingSuper ad=new AccessUsingSuper();
			ad.work();
			ad.printcolor();

	}

}

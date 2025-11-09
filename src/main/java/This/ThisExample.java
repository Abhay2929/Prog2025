package This;

public class ThisExample {
	
	int a,b;
	
	void add(int a, int b)
	//in java, methods must be declared inside a class, not inside another method.
	//(The main method is itself a method, so you can’t put another method inside it.)
	{
	this.a=a;
	this.b=b;
	}

	void display()
	{
		System.out.println(a);
		System.out.println(b);
	}
	public static void main(String[] args) 
	
	{
		ThisExample th=new ThisExample();
		th.add(10, 9);
		th.display();

	}

}

package Encapsulation;

public class MainMyEncapsulation {

	public static void main(String[] args) {
		
		
		MyEncapsulation mn=new MyEncapsulation();
		
		mn.setAccno(10101010);
		mn.setName("Abhay");
	    mn.setAge(19);
	    System.out.println(mn.getAccno());
	    System.out.println(mn.getName());
	    System.out.println(mn.getAge());

	}

}
//for assigning the data and seperating the data we haave to create three methods
	//in encapsulation we will not do like this that we will create only one method
	//setters and getters for each variable we have to create this
	
	//creating one method
	/*void setAccono(int accno)
	{
		//now this accono we will assign to the class variable we will assign using this keyword
		this.accno=accno; // this is setter method : this will take the parameter and assign to the class variable
	}
	int getaccno()
	{
		return this.accno; // if we are return accno then on the place of void method that should be int
	*///}// this will get data from the method
	//there should be 2 method will we created for each variable in the class
	
	//if we don't want to write multiple time getter and setter for each variable
	//there is one shortct for this in eclipse
	
	//go to the source menu here we will see one option called as generate getter and setter
	
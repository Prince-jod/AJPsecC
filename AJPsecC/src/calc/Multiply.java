package calc;

public class Multiply {
	void getMultiply(int a , int b)
	{
		System.out.println(a*b);
	}
}
class Main{
	public static void main(String[]args)
	{
		Multiply m1=new Multiply();
		m1.getMultiply(12, 13);
	}
}
//encapsulation- declaring private variable in a class and accessing those
//variable in which the access method is 
//called getter method and the value get changed that method is called setter method

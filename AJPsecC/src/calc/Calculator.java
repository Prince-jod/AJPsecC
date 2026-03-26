package calc;
class Sum{
	int num1,num2;
	Sum() // its a user defined default constructor
	{
		this(10,10);
	}
	Sum(int num1,int num2) //its a parameterized constructor
	{
		this.num1=num1;//reffering to the instance variable;
		this.num2=num2;
	}
	void getSum(){// num1 and num2 are identifier it shows what memory it is 
		System.out.println("sum: "+(num1+num2));
	}
}

class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Sum s1; //object declaration 
//		s1=new Sum();//object instantiation
//		new Sum().getSum();//this is anonymous object 
//		s1.getSum();
		Sum s1= new Sum();
		s1.getSum();

	}

}

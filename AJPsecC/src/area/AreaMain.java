package area;
abstract class Area {//when we make the class abstract then some new 
	                 //properties is going to add;
	                 // abstract class is incomplete class it can not have any reference
	                 //and interface also they are there because their sub class is going to give the implementation
	                 //
	int r,l,b;
	Area(String s)
	{
		System.out.println("this is area constructor: "+s);
	}
//	void getArea()
//	{
//		System.out.println("this is the area class");
//	}
	abstract void getArea();
	
}
class Circle extends Area{
	final double pi=3.14;
	Circle(int r)
	{
		super("name");
//		super.r=r;
		this.r=r;
		
	}
	void getCircleArea()
	{
//		double result=pi*r*r;
		double result=pi*super.r*this.r;
		System.out.println("Area of a circle: "+result);
	}
	// the abstract class method override;
	public void getArea()
	{
		System.out.println("this is the abstract class: ");
	}
}

class AreaMain {
public static void main(String[]args)
{
// Circle c1=new Circle(12);
// c1.getArea();
// c1.getCircleArea();
	Area a = new Circle(12);
	a.getArea();
//	Circle c=(Circle) new Area("abc");
//	c.getArea();
//	c.getCircleArea();
}
}

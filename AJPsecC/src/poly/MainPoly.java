package poly;
class Animal {
	String name ;
	String sound;
	static void makeSound()
	{
		System.out.println("this is the animal class");	
	}
void  makeSound(String name , String sound)//method overloading
{
	String result=String.format("Name=%s and Sound=%s and legs=%s", name,sound);
	System.out.println(result);
	
}

void display()
{
	String result=String.format("Name=%s and Sound=%s", name,sound);
	System.out.println(result);
}
class Cat extends Animal {
	
int legs;
Cat(String name,String sound,int legs)
{
	super.name=name;
	super.sound=sound;
	this.legs=legs;
}
void makeSound(String name)
{
	String result1=String.format("name=%s and sound=%s and legs=%d",name,sound,legs);
	System.out.println(result1);
}
	
}
}

class MainPoly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal c1=new Animal();
		c1.makeSound();
		c1.makeSound("dog","bark");
		c1.display();
		Animal c2=new Cat("cat","meow",4);
		c2.make

	}

}

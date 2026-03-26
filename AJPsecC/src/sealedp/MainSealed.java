package sealedp;
sealed class Shape permits Circle,Rectangle{  //condition that should be followed sub class should be final 
	                                          // 
	
}
final  class Circle extends Shape{
	
}
non-sealed class  Rectangle extends Shape{
	
}
//class Square extends Shape{
//	
//}

public class MainSealed {
public static void main(String[]args)
{
	
}
}

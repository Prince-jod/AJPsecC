package switchex;

public class MainSwitchEx {
 public static void main(String []args)
 {
	 int day=1;
	 String res=switch(day) {
	 case 1,7->{
		System.out.println("this is 1,& 7 case");
		yield "monday";
		}
	 case  2,3,4->"Tuesday";
	 default->"no day";
	 };
	 System.out.println(res);
 }
}

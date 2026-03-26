package streamreduce;
import java.util.Arrays;
import java.util.List;
public class ReduceEx {
public static void main(String[]args)
{
	List<Integer> list=Arrays.asList(12,14,67,14,178,96);
	long result=list.stream().reduce(0, (a,b)-> a+(b%2==0 ?b:0));
	System.out.println(result);
	List<String> list1=Arrays.asList("name"," is"," Prince");
	String result1=list1.stream().reduce("", (x,y)->x+y);
	System.out.println(result1);
	List <Integer> list2=Arrays.asList(1,2,3,4,5);
	int result2=list2.stream().reduce(0, (z,n)->z+n*n);
	System.out.println(result2);
	List<Integer> list3=Arrays.asList(1,12,3,0,1,9);
	int max=list3.stream().reduce(Integer.MIN_VALUE, (a,b)->a>b?a:b);
	System.out.println(max);
	int scndmax=list3.stream().reduce(1,(a,b)->a>b &&a<max?a:b);
	System.out.println(scndmax);
	String longest=list1.stream().reduce("", (a,b)->a.length()>b.length()?a:b);
	System.out.println(longest);
	int fact=list2.stream().reduce(1, (a,b)->a*b);
	System.out.println(fact);
	
}
}

package foreach;
import java.util.*;

public class MainForeach {
public static void main(String []args)
{
	int data[]=new int[] {12,34,5,66,78,45};
	List<Integer> listData=Arrays.stream(data).boxed().toList(); // converting int into integer primitive into object tha is called boxing 
}
}

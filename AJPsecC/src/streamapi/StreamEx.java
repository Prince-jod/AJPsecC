package streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.

public class StreamEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     List data=Arrays.asList(23,45,12,56,78,90);
      
     //List data =Arrays.of(12,23,45,22,78,90);
     ArrayList<Integer> list=new ArrayList<Integer>();
     list.addAll(data);
     System.out.println(list);
     Stream listStream=data.stream();
     listStream.filter(null).toList();
     list.stream().filter(null);
     list.stream();
     
     
	}

}

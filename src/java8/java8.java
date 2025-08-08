package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
 
public class java8 {
 
	public static void main(String[] args) {
		
		List<Integer> nums=Arrays.asList(4,5,6,1,0,7,15);
		//creating stream
		Stream<Integer> data=nums.stream();
		
		//count fucntion
		 //Long countElements=  data.count();
		// System.out.println(countElements);
		
		 Stream<Integer> sortedStream = data.sorted();
		 sortedStream.forEach(n->System.out.println(n));
		
		 System.out.println(sortedStream);
		//consuming
	   //data.forEach(n->System.out.println(n));
		
	  //data.forEach(n->System.out.println(n));
	   
	
	}
 
}
package java8features2pkg;

import java.util.Arrays;
import java.util.List;

public class Example3 {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(78, 66, 91, 98, 81, 85, 95, 89, 90, 92);

		System.out.println("Original List : " + list); //10
		//Reduce  to a single value like sum
		
				//int sum = list.stream().reduce(0,(a,b) -> a + b);
				//System.out.println("Sum : " + sum);
				
				int sum = list.stream().reduce(0,(m1,m2) -> m1 + m2); //0 is threshold not index for example old sum 2000 // it is like base
				//print the sum of marks
				System.out.println("Sum : " + sum);
				
				int psum = 1000; //previous sum
				int sum2 = list.stream().reduce(psum,(m1,m2) -> m1 + m2); //0 is threshold not index for example old sum 2000 // it is like base
				//print the sum of marks
				System.out.println("Sum2 : " + sum2);

	}

}

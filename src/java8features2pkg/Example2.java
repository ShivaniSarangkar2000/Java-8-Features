package java8features2pkg;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example2 {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(78, 66, 91, 98, 81, 85, 95, 89, 90, 92);

		System.out.println("Original List : " + list); //10

		// Filter the marks greater that 90

		List<Integer> topper = list.stream()
				.filter(m -> m > 90)
				.collect(Collectors.toList());

		System.out.println("Marks after ading 5 : " + topper); //4
		
		
		
	}

}

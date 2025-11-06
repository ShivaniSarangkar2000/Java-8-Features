package java8features2pkg;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(78, 66, 91, 98, 81, 85, 95, 89, 90, 92);

		System.out.println("Original List : " + list);
		// Map method

		List<Integer> newmarks = list.stream().map(m -> m + 5).collect(Collectors.toList());

		System.out.println("Marks after ading 5 : " + newmarks);

		// Square of marks
		List<Integer> squaremarks = list.stream().map(m -> m * m).collect(Collectors.toList());

		System.out.println("Square of marks : " + squaremarks);
		
		//Using condition

		List<Integer> nmarks = list.stream().map(m -> {
			if (m < 90) {
				return m + 5;
			} else {
				return m;
			}
		}).collect(Collectors.toList());

		System.out.println("Marks after ading 5 : " + nmarks);

	}

}

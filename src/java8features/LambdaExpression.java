package java8features;

import java.util.Arrays;
import java.util.List;

public class LambdaExpression {

	public static void main(String[] args) {

		List<Integer> marks = Arrays.asList(11, 22, 33, 44);

		System.out.println("// Normal for loop");
		for (int i = 0; i < marks.size(); i++) {
			System.out.println(marks.get(i) *marks.get(i));
		}

		System.out.println("// Using  enhanced //for-each loop");
		for (Integer mark : marks) {
			System.out.println(mark * mark);
		}
		
		System.out.println("// Using forEach method");
		marks.forEach(m-> System.out.println(m * m));
		
		System.out.println("// Using method reference");
		marks.forEach(System.out::println); //square not possible
	}

}

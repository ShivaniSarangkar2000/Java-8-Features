package java8features2pkg;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate; //functional interface - 0nly one test abstract method
import java.util.stream.Collectors;

public class Example4 {

	public static void main(String[] args) {
		
		//Predicate in java 8
		//to write some condition
		//boolean method
		//1
		
		int num = 45;
		
		Predicate<Integer> checkeven = i -> i % 2 == 0;
		
		System.out.println(checkeven.test(num));
		
		//2
		//predicate for check number is greater than 10
		Predicate<Integer> checkgreaterthan10 = i -> i > 10;
		
		System.out.println(checkgreaterthan10.test(num));
		
		
		//3
		//and operator in predicate
		Predicate<Integer> p1 = checkgreaterthan10.and(checkeven); //true and false = false  //true and true = true
		System.out.println(p1.test(num));
				
		//ArrayList of names of student
		
		List<String> names = Arrays.asList("John","Doe","Jane","Smith");
		
		//Predicate to check if name startsWith J
		Predicate<String> startsWithJ = name -> name.startsWith("J");
		
		names.stream().filter(startsWithJ).forEach(System.out::println);
		
		
		List<String> Jwalenames = names.stream().filter(startsWithJ).collect(Collectors.toList()); //alt + shift + L to assign a variable
		
		System.out.println("Jwalenames : " + Jwalenames);
		
		//Predicate to check if length is greater than 3
		Predicate<String> lenfthgreaterthan3 = name -> name.length() > 3;
		names.stream().filter(lenfthgreaterthan3).forEach(System.out::println);
		
	}

}

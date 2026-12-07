package Santosh.TestNG;

import java.util.Arrays;
import java.util.List;

public class StreamExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<String> names = Arrays.asList("Santosh", "", "Rahul", "", "Amit");
		names.stream()
		     .filter(name -> !name.isEmpty())
		     .map(String::toUpperCase)
		     .forEach(System.out::println);
		
		
		List<String> name2= Arrays.asList("Santosh", "", "Rahul", "", "Amit");
		names.stream()
		     .filter(String ::isEmpty)
		     .map(String::toUpperCase)
		     .forEach(System.out::println);


	}

}

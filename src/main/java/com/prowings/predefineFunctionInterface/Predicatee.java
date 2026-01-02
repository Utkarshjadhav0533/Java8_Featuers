package com.prowings.predefineFunctionInterface;

import java.util.function.Predicate;

public class Predicatee {

	
	// Used for conditional checks.
	//boolean test(T t);
	//method Takes one argument (T t).
	//Returns true or false.(Boolean value)
	
	public static void main(String[] args) {
		
		Predicate<Integer> isEven= (e)-> e %2==0;
		
		boolean result = isEven.test(17);
		System.out.println("Result is : "+result);
		
		Predicate<String> graterThan= (e)-> e.length()>=7;
		boolean result1=graterThan.test("utkarsh");
		System.out.println("Result is : "+result1);
		
	}
}

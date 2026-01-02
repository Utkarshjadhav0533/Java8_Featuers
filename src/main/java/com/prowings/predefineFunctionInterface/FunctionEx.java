package com.prowings.predefineFunctionInterface;

import java.util.function.Function;

public class FunctionEx {

	// Used for transforming data (takes one input and produces an output).
	// used to i have one parameter & return it
	// R apply(T t);
	// Takes one argument (T t).
	// Returns a result of type R.
	
	public static void main(String[] args) {
		
		Function<Integer, Integer> f= e -> e * e;
		Integer squre = f.apply(7);
		System.out.println("Squre is : "+squre);
		
		
		Function<String, Integer> f1= str -> str.length();
		Integer length = f1.apply("Java8");
		System.out.println("Length is : "+length);
		
	}
	
}

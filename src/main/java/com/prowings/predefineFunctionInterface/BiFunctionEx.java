package com.prowings.predefineFunctionInterface;

import java.util.function.BiFunction;

public class BiFunctionEx {
	
	//It takes two arguments (T, U) and returns a result (R).
	// R apply(T t, U u)
	
	public static void main(String[] args) {
		
		
		        BiFunction<String, String, String> concatenate = (s1, s2) -> s1 + " " + s2;

		        System.out.println(concatenate.apply("Hello", "World")); 
		        System.out.println(concatenate.apply("Java", "8"));       
		    }
		

		
	}


